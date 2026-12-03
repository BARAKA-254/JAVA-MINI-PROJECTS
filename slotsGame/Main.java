import java.util.Scanner;
import java.util.Random;

class Main {
  public static void main(String[] args) {

    double balance = 100;
    double payout = 0;
    double betAmount = 0;
    String playAgain = "";
    String[] symbols = {"🍒", "🍉", "🍋", "🔔", "⭐"};
    String[] row = new String[3];

    Scanner scanner = new Scanner(System.in);
    // prompt user for a  bet Amount
    // subtract bet from balance
    // spinRow
    // print row 
    // get payout 
    // return balance
    // ask user if they wish to play Again 
    // exit message

    while (balance > 0) {
      System.out.println("**********************");
      System.out.println("******JAVA SLOTS******");
      System.out.println("  🍒  🍉  🍋  🔔  ⭐  ");
      System.out.println("**********************");
      System.out.println("Current Balance : " + balance);
      System.out.print("Enter bet Amount: ");
      betAmount = scanner.nextDouble();

      if (betAmount < 0) {
        System.out.println("Bet amount can't be less than 0!!");
      }
      else if(betAmount > balance) {
        System.out.println("Insufficient Funds!!");
      }
      else {
        balance -= betAmount;
        System.out.println();
      }

      row = spinRow(symbols);

      printRow(row);
      payout = getPayout(betAmount, row);

      if (payout == 0) {
        System.out.println("You loose!!");
      }
      else {
        System.out.println("You win!!");
        balance += payout;
        System.out.println("New Balance: " + balance);
      }
      
    }

    scanner.close();
  }

  static String[] spinRow(String[] symbols) {
    String[] row = new String[3];
    Random random = new Random();

    for (int i = 0; i < row.length; i++) {
      row[i] = symbols[random.nextInt(symbols.length)];
    }
    
    return row;
  }

  static void printRow(String[] row) {
    System.out.println(String.join(" | ", row));
    System.out.println();
  }

  static double getPayout(double betAmount , String[] row) {
    if (row[0] == row[1] && row[1] == row[2]) {
      return switch (row[1]) {
        case "🍒" ->  betAmount * 2;
        case "🍉" ->  betAmount * 3;
        case "🍋" ->  betAmount * 4;
        case "🔔" ->  betAmount * 5;
        case "⭐" ->  betAmount * 6;
        default ->  0;
      };
    }
    else if (row[0] == row[1] || row[1] == row[2]) {
      return  switch (row[1]) {
        case "🍒" ->  betAmount * 1;
        case "🍉" ->  betAmount * 2;
        case "🍋" ->  betAmount * 3;
        case "🔔" ->  betAmount * 4;
        case "⭐" ->  betAmount * 5;
        default ->  0;
      };
    }
    return 0;
  }


}
