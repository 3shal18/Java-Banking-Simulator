/*
Name: Eshal Subhani
Course: CNT 4714 Fall 2025
Assignment title:
Project 2 – Synchronized/Cooperating Threads – A Banking Simulation
Due Date: September 28, 2025 */

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankingSimulator{
    public static final int MAX_AGENTS = 20; // max number of banking agents
    public static final int MAX_ACCOUNTS = 2; // max number of shared bank accts


    public static void main(String[]args){
        ExecutorService application = Executors.newFixedThreadPool( MAX_AGENTS); 
        ABankAccount jointAccount1 = new ABankAccount("JA-1", 500);
        ABankAccount jointAccount2 = new ABankAccount("JA-2",500);
        application.execute(new Depositor(jointAccount1,jointAccount2,"Agent DT1"));
        application.execute(new Depositor(jointAccount1,jointAccount2,"Agent DT2"));
        application.execute(new Depositor(jointAccount1, jointAccount2,"Agent DT3"));
        application.execute(new Depositor(jointAccount1, jointAccount2,"Agent DT4"));
        application.execute(new Depositor(jointAccount1,jointAccount2,"Agent DT5"));

        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT1"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT2"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT3"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT4"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT5"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT6"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT7"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT8"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT9"));
        application.execute(new Withdrawal(jointAccount1,jointAccount2,"Agent WT10"));

        application.execute(new Transfer(jointAccount1,jointAccount2,"Agent TR1"));
        application.execute(new Transfer(jointAccount1,jointAccount2,"Agent TR2"));

       application.execute(new InternalAudit(jointAccount1,jointAccount2,""));
       application.execute(new Treasury(jointAccount1,jointAccount2, ""));

        try{
            System.out.println("* * *   SIMULATION BEGINS...");
            System.out.println();
            System.out.println("Deposit Agents\t\t\t      Withdrawal Agents\t\t              Balances                  Transaction Number");
            System.out.println("--------------\t\t\t     -----------------\t\t           ---------------\t      -------------------------");
       
        }

        catch (Exception exception){
            exception.printStackTrace(); 
        }
        application.shutdown(); 
    }
}

