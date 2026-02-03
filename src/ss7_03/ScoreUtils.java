package ss7_03;

import java.util.Scanner;

public class ScoreUtils {
    public static boolean checkPass(double score) {
        if (score >= 5) {
            return true;
        } else {
            return false;
        }
    }
    public static float calculateAverage(double[] scores){
        float total = 0;
        for(int i = 0; i < scores.length; i++){
            total += scores[i];
        }
        return total / scores.length;
    }
    public static void main(String[] args) {
        double[] scores = {6.5, 8.0, 4.5};
        for(int i = 0; i < scores.length; i++){
            System.out.println("Check: "+ScoreUtils.checkPass(scores[i]));
        }

        System.out.println("Average score: " + ScoreUtils.calculateAverage(scores));


    }
}
