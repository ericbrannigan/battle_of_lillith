package io.github.ericbrannigan.battle_of_lilith.game;



import io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments;
import io.github.ericbrannigan.battle_of_lilith.game.Enums.Jobs;

import java.util.*;

public class Player {
    private String name;
    private double hp;
    private double attackPower;
    private Inventory inventory;
    private Map<Ailments, StatusEffect> statusEffects;


    public Player(String name, Jobs job) {
        this.name = name;
        this.inventory = new Inventory();
        this.hp = 100;
        this.attackPower = 10.0;
        this.statusEffects = new HashMap<>();
    }

    //return name of the player
    public String getName() {
        return this.name;
    }
    //return HP of the user
    public double getHp() {
        return this.hp;
    }

    public void decreaseHp(double decreaseBy) {
        this.hp = this.hp - decreaseBy;
    }

    public void increaseHp(int increaseBy) {
        this.hp += increaseBy;
    }

    public void setHP(double hp) {
        this.hp = hp;
    }

    //return base attack power of player
    //this is players attack power before modifiers
    private double getAttackLevel() {
        return this.attackPower;
    }

    //players attack logic
    public void attack(Player opponent) {
        double attackDamage = this.getAttackLevel();

        //10% base critical hit rate
        //take int 1-10 and finds a random int inbetween
        //if int equals 1; critical hit modifier added to final attack calculation (inclusive of all modifiers).
        Random random = new Random();
        int isCritical = random.nextInt(1, 11);

        if (isCritical == 1) {
            System.out.println("Attack is critical!");
            attackDamage = attackDamage * 1.25;
        }

        System.out.println(this.name + " attacks " + opponent.getName());
        System.out.println();
        System.out.println(opponent.getName() + " takes " + attackDamage + " damage.");
        opponent.decreaseHp(attackDamage);
        System.out.println();
        System.out.println(opponent.getName() + " " + opponent.getHp());
    }

    public void addToInventory(ConsumableItem item) {
        inventory.addToInventory(item);
    }

    public void addToInventory(ConsumableItem... items) {
        for (ConsumableItem item : items) {
            this.inventory.addToInventory(item);
        }
    }

    public Inventory getInventory() {
        return this.inventory;
    }


    //Ailments
    public void addStatusEffect(StatusEffect statusEffect){
        this.statusEffects.put(statusEffect.getAilment(), statusEffect);
    }

    public void printStatusEffects(){
        for(StatusEffect i : statusEffects.values()){
            System.out.println(i.getAilment() + " " + i.getDamage() + " " + i.getTurns());
        }
    }

    public Map<Ailments, StatusEffect> getStatusEffects(){
        return this.statusEffects;
    }

    public void removeStatusEffect(Ailments ailment){
        statusEffects.remove(ailment);
    }



}
