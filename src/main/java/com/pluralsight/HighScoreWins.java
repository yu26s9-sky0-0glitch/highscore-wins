package com.pluralsight;
import java.util.*;
public class HighScoreWins {
    static void main(){
     Scanner myScanner = new Scanner(System.in);
        System.out.println("Please enter a game score: ");
        String result = myScanner.nextLine();
        String[] homeToScore = result.split("\\|");
        String[] homes = homeToScore[0].split(":");
        String[] scores = homeToScore[1].split((":"));

        if (Integer.parseInt(scores[0]) > Integer.parseInt(scores[1])){
            System.out.println("Winner: "+ homes[0] );

        }
        else{
            System.out.println("winner: " + homes[1]);
        }


    }
}
