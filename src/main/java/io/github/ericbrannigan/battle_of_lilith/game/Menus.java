package io.github.ericbrannigan.battle_of_lilith.game;

public class Menus {

    public static void mainArenaMenu(Player main, Player opponent){
            System.out.println(main.getName() + " challenges " + opponent.getName());
            System.out.println();
            System.out.println(main.getName() + " chooses their approach.");
            System.out.println();
            System.out.println("1. " + "Attack!");
            System.out.println("2. " + "Items");
            System.out.println("3. " + "Run");
    }

}