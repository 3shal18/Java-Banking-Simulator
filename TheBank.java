/*
Name: Eshal Subhani
Course: CNT 4714 Fall 2025
Assignment title:
Project 2 – Synchronized/Cooperating Threads – A Banking Simulation
Due Date: September 28, 2025
*/

public interface TheBank {

    public abstract void deposit( int value, String accountName, String name);

    public abstract void withdrawal(int withdrawAmount, String accountName, String name);

    public abstract void transfer(int transferAmount, ABankAccount sourceAccount, ABankAccount destinationAccount,String agentName);

    public abstract void flagged_transaction (int value, String name, String trans_type, int transactionAmt);



}
