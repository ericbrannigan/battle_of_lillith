package io.github.ericbrannigan.battle_of_lilith.game;
import io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments;


public class StatusEffect {
    private Ailments ailment;
    private int turns;
    private int damage;

    public StatusEffect(Ailments ailment, int turns, int damage){
        this.ailment = ailment;
        this.turns = turns;
        this.damage = damage;
    }

    public void setAilment(Ailments ailment){
        this.ailment = ailment;
    }

    public io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments getAilment(){
        return this.ailment;
    }

    public void setTurns(int turns){
        this.turns = turns;
    }

    public int getTurns(){
        return this.turns;
    }

    public void setDamage(int damage){
        this.damage = damage;
    }

    public int getDamage(){
        return this.damage;
    }
}
