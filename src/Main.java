import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Deck deck = new Deck();
        deck.shuffle();


        System.out.println("Your Hand (These are placeholder cards, they do nothing)");

        for (int i = 0; i < 7; i++) {
            Cards card = deck.dealCard();
            if (card != null) {
                System.out.println(card);
            }
        }

        System.out.println("");// these are just to put a space in the text

        System.out.println("Items");//item methods go hear

        System.out.println("+ 10 health");
        System.out.println("+ 40 health");
        System.out.println("+ 100 health");

        System.out.println("+ Slows Health Drain");

        System.out.println("- 10 health");
        System.out.println("- 40 health");
        System.out.println("- 100 health");

        System.out.println("- Quickens Health Drain");
        //items go here
        //I'll add a way for you to buy items. thet are just in your inventory for now
        //just for now you will have all items
        //I'll make it so that you cannot use items that are in your inventory later


        System.out.println("");//health methods go here

        //your health
        Player player;
        player = new Player(250);
        System.out.println("Your Starting Health " + Player.getPlayerMaxHealth());

        Player.PlayerTakeDamage(10); //HealthDrain

        //dealer Health
        Dealer dealer;
        dealer = new Dealer(250);
        System.out.println("Dealer Starting Health " + Dealer.getDealerMaxHealth());

        Dealer.DealerTakeDamage(10); //HealthDrain

        System.out.println("");

        Scanner PlayerTurn = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Whats your turn");

        while (true) {

            //negative effects

            if (Objects.equals(PlayerTurn.nextLine(), "- 10 health")) {
                Dealer.DealerTakeDamage(10);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);


            } else if (Objects.equals(PlayerTurn.nextLine(), "- 40 health")) {
                Dealer.DealerTakeDamage(40);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);



            } else if (Objects.equals(PlayerTurn.nextLine(), "- 100 health")) {
                Dealer.DealerTakeDamage(100);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);


            } else if (Objects.equals(PlayerTurn.nextLine(), "Quickens Health Drain")) {
                Dealer.DealerTakeDamage(5);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);


                //this will be for every round instead of an instant, I'll put it in its own loop later. Only works for whoever used it, might make it both, haven't decided

                //positive effects

            } else if (Objects.equals(PlayerTurn.nextLine(), "+ 10 health")) {
                Player.PlayerHeal(10);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);

            } else if (Objects.equals(PlayerTurn.nextLine(), "+ 40 health")) {
                Player.PlayerHeal(40);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);


            } else if (Objects.equals(PlayerTurn.nextLine(), "+ 100 health")) {
                Player.PlayerHeal(100);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);


            } else if (Objects.equals(PlayerTurn.nextLine(), "+ Slows Health Drain")) {
                Player.PlayerHeal(5);

                System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

                System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);

                //same as the other Health Drain item

                break;

            } else {

                System.out.println("Not a proper command");

                System.out.println("");

            }

            System.out.println("Your CurrentHealth " + Player.PlayerCurrentHealth);

            System.out.println("Dealer Current Health " + Dealer.DealerCurrentHealth);

            //health here
            //dealer health is shown just so you know code works, won't be in final game
        }
    }
}