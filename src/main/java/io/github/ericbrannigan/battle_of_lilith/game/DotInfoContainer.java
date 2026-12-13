package io.github.ericbrannigan.battle_of_lilith.game;

import java.util.HashMap;
import java.util.Map;

public class DotInfoContainer {
    private Map<String, Double> map = new HashMap<>();
    private Double damage;
    private Double turns;

    public DotInfoContainer(Double damage, Double turns){
        this.damage = damage;
        this.turns = turns;
        this.addToMap(this.damage, this.turns);
    };


    private void addToMap(Double damage, Double turns) {
        map.put("damage", damage);
        map.put("turns", turns);
    }

    public Double getDamage(){
        return this.damage;
    }

    public int getTurns(){
        return this.turns.intValue();
    }

    public void setTurns(double turns){
        this.turns = turns;
    }

    public void decreaseTurns(){
        this.turns -= 1;
    }

    public void printAll(){
        for(String i : map.keySet()){
            System.out.println(i + " : " + map.get(i));
        }
    }
}
