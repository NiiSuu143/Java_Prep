import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Indian_Coins {
  public static void main(String args[]) {
    /********
     * Indian coin -> O(n)
     * We are given an infinite supply of denomination
     * [1, 2, 5, 10, 20 50, 100, 500, 2000]
     * find min no. of cons/notes to make change for a value V.
     * 
     * Sample input -> 
     * V = 121
     * ans = 3 (100+20+1)
     * 
     * Sample input ->
     * V = 590
     * ans = 4 (500+50+20+20)
     * **********/
    System.out.println("Indian Coins problem...");

    // used Integer to call reversedOrder() in Comparator
    Integer[] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};

    Arrays.sort(coins, Comparator.reverseOrder());
    ArrayList<Integer> ans = new ArrayList<>();

    int amount = 590;
    int countOfCoins = 0;
    for(int i=0; i<coins.length; i++) {
      if(coins[i] <= amount) {
        while(coins[i] <= amount) {
          countOfCoins++;
          ans.add(coins[i]);
          amount -= coins[i];
        }
      }
    }

    System.out.println("Counts of coins = "+countOfCoins);

    for(int i=0; i<ans.size(); i++) {
      System.out.print(ans.get(i)+" ");
    }
    System.out.println();
  }
}
