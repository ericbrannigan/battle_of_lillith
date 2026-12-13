package io.github.ericbrannigan.battle_of_lilith.game;

import io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments;

import java.util.Scanner;

public class UseConsumableItem {
    public UseConsumableItem(){};

    public static String promptUserForConsumableItemInput(Scanner scanner, Player user){
        String usersInput;
        do{
            System.out.println("Choose item or type exit to cancel.");
            usersInput = scanner.nextLine().trim();
        } while (!CheckUsersInput.checkUsersInventoryItemChoice(user.getInventory(), usersInput));
        return usersInput;
    }

    public static void useConsumableItem(Player user, Player opponent, ConsumableItem item, Scanner scanner) {
        if (item instanceof PotionItem potion){
            System.out.println("OLD " + user.getHp());
            Healing.healUser(user, item);
            System.out.println("NEW " + user.getHp());
        }

        if (item instanceof DotItem dotItem){
            System.out.println(dotItem.getEffect().getAilment());
            Ailments ailment = dotItem.getEffect().getAilment();
            int turns = dotItem.getEffectTurnDuration();
            int baseDamage = dotItem.getEffect().getBaseDamage();

            System.out.println("AILMENT TEST " + ailment);

            if(dotItem.getSelfOrOthers().equals("both")){
                System.out.println("Use on self or other?: [1] Self, [2] Other");
                int usersInput = scanner.nextInt();

                if(usersInput == 1){
                    user.addStatusEffect(new StatusEffect(ailment, turns, baseDamage));
                } else if (usersInput == 2){
                    opponent.addStatusEffect(new StatusEffect(ailment, turns, baseDamage));
                }
            } else if (dotItem.getSelfOrOthers().equals("self")){
                user.addStatusEffect(new StatusEffect(ailment, turns, baseDamage));
            } else if (dotItem.getSelfOrOthers().equals("other")){
                opponent.addStatusEffect(new StatusEffect(ailment,turns, baseDamage));
            }
            System.out.println(user.getName() + " USES " + dotItem.getName() + " on " + opponent.getName());
        }
    }
}

