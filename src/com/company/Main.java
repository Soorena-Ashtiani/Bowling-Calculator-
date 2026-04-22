package com.company;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Frame[] frames = new Frame[3];

        System.out.print("Number of players: ");
        int playerCount = sc.nextInt();
        ArrayList<Player> players = new ArrayList<>();
        for (int i = 0; i < playerCount; i++) {
            Player p = new Player();
            System.out.print("What is the name of the " + (i + 1) + " player? ");
            String name = sc.next();
            p.setName(name);
            players.add(p);
        }

        for (int i = 0; i < frames.length; i++) {
            frames[i] = new Frame();
            System.out.println("\nFrame " +(i+1));
            for (int j = 0; j < playerCount; j++) {
                System.out.print("Enter the First throw for " + (players.get(j).getName()) + ": ");
                frames[i].setPin(sc.nextInt());
                int pinTemp = frames[i].getPin();
                if (frames[i].getPin() < 10) {
                    System.out.print("Enter the Second throw for " + (players.get(j).getName()) + ": ");
                    frames[i].setPin(frames[i].getPin() + (sc.nextInt()));
                    if(frames[i].getPin()>9){
                        frames[i].setCaseFrame(CaseFrame.SPARE);
                    }
                }else{
                    frames[i].setCaseFrame(CaseFrame.STRIKE);
                }
                if(i>1 && frames[i-1].getCaseFrame() == CaseFrame.STRIKE && frames[i-2].getCaseFrame() == CaseFrame.STRIKE){
                    players.get(j).setScore(players.get(j).getScore()+(frames[i].getPin()*2 +pinTemp));
                }
                else if(i>0 && frames[i-1].getCaseFrame() == CaseFrame.STRIKE){
                    players.get(j).setScore(players.get(j).getScore()+(frames[i].getPin()*2));
                }else if(i>0 && frames[i-1].getCaseFrame() == CaseFrame.SPARE){
                    players.get(j).setScore(players.get(j).getScore()+(frames[i].getPin()+pinTemp));
                }
                else {
                    players.get(j).setScore(players.get(j).getScore() + frames[i].getPin());
                }
            }

            for (Player p : players
            ) {
                System.out.println(p.getName()+"`s score is: " + p.getScore());
            }
        }

    }
}
