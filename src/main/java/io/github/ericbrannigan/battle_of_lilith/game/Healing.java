package io.github.ericbrannigan.battle_of_lilith.game;

public class Healing {
    private double usersHP;
    private double usersNewHP;
    private ConsumableItem item;
    private Player user;

    public static void healUser(Player user, ConsumableItem item){
        double oldHP = user.getHp();

        //I'm not sure if I want to heal a percentage of CURRENT HP or players totalHP
        //For now will just be percentage of current HP, but I think once there is a system that allows for dynamic
        //HP builds I will transition to using the players base HP
        if(item instanceof PotionItem potion){
            double hpToHeal = oldHP * potion.getEffect().getPercentage();
            double newHP = hpToHeal + oldHP;

            if (newHP > 100) {
                user.setHP(100);
                System.out.println(user.getName() + " gains " + hpToHeal + "HP. " + "Max exceeded: User capped at 100HP.");
            } else {
                user.setHP(newHP);
                System.out.println(user.getName() + " gains " + hpToHeal + "HP.");
            }
        }
    }
}
