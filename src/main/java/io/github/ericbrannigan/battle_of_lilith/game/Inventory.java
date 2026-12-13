package io.github.ericbrannigan.battle_of_lilith.game;

import java.util.ArrayList;
import java.util.List;

// Each user should have an Inventory; which is a List of Items.
// AilmentItemLoader creates a Map of all items in the game for quick access of all information pertaining to the item contained in the Inventory list.
//Inventory item name is equal to the key of the HashMap.


public class Inventory {
    private int inventorySize;
    private List<ConsumableItem> inventory;

    public Inventory(){
        this.inventorySize = 5;
        this.inventory = new ArrayList<>();
    }

    public void addToInventory(ConsumableItem... items){
        for (ConsumableItem item : items) {
            if(this.inventory.size() < inventorySize){
                this.inventory.add(item);
            } else {
                System.out.println("Inventory is full, " + item.getName() + " was not added.");
            }
        }
    }


    //fix indexing
    public void removeItemFromInventory(int itemIndex){
        int idx = itemIndex - 1;
        this.inventory.remove(itemIndex);
    }


    public List<ConsumableItem> getInventoryContents(){
        return this.inventory;
    }

    public int getInventoryItemAmount(){
        return this.inventory.size();
    }

    public void printInventory(){
        int i = 1;
        for(Item item : inventory){
            System.out.println(i + ". " + item.getName());
            i++;
        }
    }
}
