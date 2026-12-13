package io.github.ericbrannigan.battle_of_lilith.game;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GearItem implements Item{

    private String id;
    private String name;
    private String description;
    private Slot slot;
    private int levelRequirement;

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public String getType() {
        return "";
    }

    @Override
    public void setType(String type) {

    }

    public void setSlot(Slot slot){
        this.slot = slot;
    }

    public Slot getSlot(){
        return this.slot;
    }

    public void setLevelRequirement(int levelRequirement){
        this.levelRequirement = levelRequirement;
    }

    public int getLevelRequirement(){
        return this.levelRequirement;
    }
}
