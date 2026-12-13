package io.github.ericbrannigan.battle_of_lilith.game;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;


public class Arena {
    private Player p1;
    private Player p2;
    private boolean activeGame;
    private Scanner scanner;
    private final UseConsumableItem consumableItemUser = new UseConsumableItem();

    public Arena(Player p1, Player p2){
        this.p1 = p1;
        this.p2 = p2;
        this.activeGame = true;
        this.scanner = new Scanner(System.in);
    }

    //

    public int userArenaChoice(String userInput, Player current, Player opponent){
        int userInputParsedToInt = Integer.parseInt(userInput);
        switch (userInputParsedToInt){
            case 1 -> current.attack(opponent);
            case 2 -> {
                current.getInventory().printInventory();
                String usersConsumableItemChoice = UseConsumableItem.promptUserForConsumableItemInput(scanner, current);
                if(usersConsumableItemChoice.equals("exit")){
                    return 0;
                } else {
                    UseConsumableItem.useConsumableItem(current, opponent, current.getInventory().getInventoryContents().get(Integer.parseInt(usersConsumableItemChoice) - 1), this.scanner);
                    current.getInventory().removeItemFromInventory(Integer.parseInt(usersConsumableItemChoice) - 1);
                }
            }
            case 3 -> System.out.println("Run not yet enabled.");
        }
        return 1;
    }

    public String promptUserForMainMenuInput(Player current, Player opponent){
        String input;
        do {
            Menus.mainArenaMenu(current, opponent);
            input = scanner.nextLine().trim();
        } while (!CheckUsersInput.checkArenaMenuInputs(input));
        return input;
    }

    public Scanner getScanner(){
        return this.scanner;
    }

    public void startGame(){

        //build Maps that contains ConsumeableItems and Weapons.
        Map<String, ConsumableItem> consumeableItems = null;
        Map<String, Weapon> weapons = null;


        //create fixed 2 player array to store players.
        Player[] players = new Player[2];
        players[0] = this.p1;
        players[1] = this.p2;

        //randomly picks either 0 or 1
        //firstPlayerIndex is derived directly from the random method call.
        //secondPlayerIndex slots itself into whichever is left. Example: 1 - 0 = 1, 1 - 1 = 0
        Random rand = new Random();
        int firstPlayerIndex = rand.nextInt(2);
        int secondPlayerIndex = 1 - firstPlayerIndex;

        //creates current and other player.
        Player current = players[firstPlayerIndex];
        Player other = players[secondPlayerIndex];


        //game will run until while loop is broken
        while(activeGame){
            if(!(current.getStatusEffects().isEmpty())){
                CheckPlayersStatusEffect.checkPlayerStatusEffect(current);
            }

            int continueInquiry = 0;
            while(continueInquiry == 0){
                continueInquiry = this.userArenaChoice(this.promptUserForMainMenuInput(current, other), current, other);
            };


            if(other.getHp() <= 0){
                System.out.println(current.getName() + " wins.");
                break;
            }

            Player temp = current;
            current = other;
            other = temp;
        }
    }
}

