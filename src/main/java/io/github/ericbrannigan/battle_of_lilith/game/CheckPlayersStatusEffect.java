package io.github.ericbrannigan.battle_of_lilith.game;

public class CheckPlayersStatusEffect {
    public static void checkPlayerStatusEffect(Player player){


        // Checks players current active DoT status effects;
        // decreases playersHP
        // decrement turns
        //removes status effect once it hits 0;
        for (StatusEffect statusEffect : player.getStatusEffects().values()){
            System.out.println(statusEffect.getAilment() + " " + statusEffect.getTurns());
            player.decreaseHp(statusEffect.getDamage());
            statusEffect.setTurns(statusEffect.getTurns() - 1);

            if (statusEffect.getTurns() <= 0){
                player.removeStatusEffect(statusEffect.getAilment());
            }
        }
    }
}

