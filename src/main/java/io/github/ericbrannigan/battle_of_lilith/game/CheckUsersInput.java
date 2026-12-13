package io.github.ericbrannigan.battle_of_lilith.game;

import java.util.Set;

public class CheckUsersInput {
    private static final Set<String> ARENA_MENU_CHECKS = Set.of("1", "2", "3", "exit");

    public CheckUsersInput(){};

    public static Integer intOrNullParse(String input){
        try{
            return Integer.parseInt(input);
        } catch (NumberFormatException e){
            return null;
        }
    }

    public static boolean checkArenaMenuInputs(String input){
        return input != null && ARENA_MENU_CHECKS.contains(input.trim().toLowerCase());
    }

    public static boolean checkUsersInventoryItemChoice(Inventory inv, String input) {
        String trimmedInput = input.trim();

        if(trimmedInput.contains("exit")){
            return true;
        }

        try{
            int inputToInt = Integer.parseInt(trimmedInput);
            return inputToInt <= inv.getInventoryContents().size();
        } catch (NumberFormatException e){
            return false;
        }
    }
}
