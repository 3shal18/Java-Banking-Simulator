/*
Name: Eshal Subhani
Course: CNT 4714 Fall 2025
Assignment title:
Project 2 – Synchronized/Cooperating Threads – A Banking Simulation
Due Date: September 28, 2025
*/

import java.util.Random;

public class Withdrawal implements Runnable {
    private static final int MAXSLEEPTIME = 200;
    private static final int MAX_WITHDRAWAL= 99;
    private static final Random withdrawAmount = new Random();
    private static final Random sleepTime = new Random();
    private ABankAccount jointAccount1;
    private ABankAccount jointAccount2;
    private String agentName;

    public Withdrawal(ABankAccount shared1, ABankAccount shared2, String name) {
        jointAccount1 = shared1;
        jointAccount2 = shared2;
        agentName = name;
    }

   public void run() {
        while (true) { 
            try { 
                int accountNum = (Math.random() < 0.5) ? 1 : 2;
                int amount = withdrawAmount.nextInt(MAX_WITHDRAWAL) + 1;

                if (accountNum == 1) {
                    if(jointAccount1.lock()){
                        try {
                            jointAccount1.withdrawal(amount, "JA-1", agentName);
                        } finally {
                            jointAccount1.unlock();
                        }
                    }
                } else {
                    if(jointAccount2.lock()){
                        try {
                            jointAccount2.withdrawal(amount, "JA-2", agentName);
                        } finally {
                            jointAccount2.unlock();
                        }
                    }
                }
            
                Thread.sleep(sleepTime.nextInt(MAXSLEEPTIME) + 1);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            Thread.yield();
        }
    }
}
