package io.github.ericbrannigan.battle_of_lilith.game;

import io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments;

public class DotEffect {
    private Ailments ailment;
    private int baseDamage;

    public Ailments getAilment() {
        return ailment;
    }

    public void setAilment(Ailments ailment) {
        this.ailment = ailment;
    }

    public int getBaseDamage(){
        return this.baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }
}
