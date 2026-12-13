package io.github.ericbrannigan.battle_of_lilith.game;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;


public class ItemLoader {
    private final ObjectMapper mapper = new ObjectMapper();

    public Map<String, ConsumableItem> loadConsumeables() throws IOException {
        String ailmentJSON = "/consumableItems.json";
        return loadItems(ailmentJSON, ConsumableItem.class, ConsumableItem::getId);
    }

//    public Map<String, Weapon> loadWeapons() throws IOException {
//        String weaponsJSON = "/weapons.json";
//        return loadGearAndWeapons(weaponsJSON, Weapon.class, Weapon::getId);
//    }

    public Map<String, Map<String, GearItem>> loadGearItems() throws IOException {
        String gearJSON = "/gear.json";
        return loadGearAndWeapons(gearJSON, GearItem.class, GearItem::getName);
    }

    private <T> Map<String, T> loadItems(String jsonFilePath, Class<T> type, Function<T, String> idOf) throws IOException {
        try (InputStream in = ItemLoader.class.getResourceAsStream(jsonFilePath)) {
            if (in == null) {
                throw new FileNotFoundException("Path not found: " + jsonFilePath);
            }
            JavaType listType = mapper.getTypeFactory().constructCollectionType(List.class, type);
            List<T> data = mapper.readValue(in, listType);

            Map<String, T> map = new HashMap<>();
            for (T item : data) {
                map.put(idOf.apply(item), item);
            }
            return map;
        }
    }

    private <T extends Item> Map <String, Map<String, T>> loadGearAndWeapons(String jsonFilePath, Class<T> type, Function<T, String> getName) throws IOException {
        try (InputStream in = ItemLoader.class.getResourceAsStream(jsonFilePath)) {
            if (in == null){
                throw new FileNotFoundException("Path not found: " + jsonFilePath);
            }

            TypeFactory tf = mapper.getTypeFactory();

            JavaType innerType = tf.constructMapType(Map.class, String.class, type);
            JavaType outerType = tf.constructMapType(Map.class, tf.constructType(String.class), innerType);

            Map<String, Map<String, T>> data = mapper.readValue(in, outerType);

            for(Map<String, T> category : data.values()){
                for(Map.Entry<String, T> entry : category.entrySet()){
                    entry.getValue().setId(entry.getKey());
                }
            }

            T ring = data.get("ring").get("ruby_ring");
            System.out.println(ring.getId());

            return data;
        }
    }
}
