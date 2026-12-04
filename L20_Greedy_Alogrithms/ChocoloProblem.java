import java.util.*;
import java.util.Arrays;

public class ChocoloProblem {
    public static void main(String[] args) {
        // int n = 4, m = 6;
        Integer costVer[] = { 2, 1, 3, 1, 4 }; // m-1
        Integer costHor[] = { 4, 1, 2 }; // n-1

        // sorting in descending order
        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());

        int h = 0, v = 0; // pointers to track the hor. and ver. array
        int hp = 1, vp = 1; // horizontal piece & vertical piece
        int cost = 0;

        while (h < costHor.length && v < costVer.length) {
            // comparing ie. vertical cost < horizontal cost
            if (costVer[v] <= costHor[h]) { // horizontal cut
                cost += (costHor[h] * vp);
                hp++;
                h++;
            } else { // vertical cuts
                cost += (costVer[v] * hp);
                vp++;
                v++;
            }
        }

        // for remaining horizontal cut cost
        while(h < costHor.length) {
            cost += (costHor[h] * vp);
            hp++;
            h++;
        }

        // for remaining vertical cut cost
        while(v < costVer.length) {
            cost += (costVer[v] * hp);
            vp++;
            v++;
        }

        System.out.println("Total min. cost = "+cost);
    }
}
