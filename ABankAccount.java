import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ABankAccount implements TheBank {

    private Lock accessLock = new ReentrantLock();

    private int balance = 0;
    private static int transactionNumber = 0;
    private static final int DEPOSIT_ALERT_LEVEL = 450;
    private static final int WITHDRAWAL_ALERT_LEVEL = 90;
    private static final int TRANSFER_ALERT_LEVEL = 500;
    private String name;



    public ABankAccount(String string, int i) {
        this.name = string;
        this.balance = i;
    }

    @Override
    public void withdrawal(int withdrawalAmount, String acctName, String agent) {
        try {
            if (balance >= withdrawalAmount) {
                balance -= withdrawalAmount;
                System.out.println("Withdrawal " + agent + " withdraws $" + withdrawalAmount + " from account " + acctName + "\t\t\tBalance is: $" + balance + "\t\t" + ++transactionNumber);
                int transactionAmt = transactionNumber;

                System.out.println();
                if (withdrawalAmount > WITHDRAWAL_ALERT_LEVEL){
                    flagged_transaction(withdrawalAmount, agent, "Withdrawal", transactionAmt);
                }
            } 
            else {
                System.out.println("Withdrawal " + agent + " BLOCKED: tried to withdraw $" + withdrawalAmount +" from account " + acctName + "\tBalance is: $ " + balance);
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Exception thrown making a withdrawal.");
            System.out.println();
        } 
    }

    @Override
    public void deposit(int depositAmount, String acctName, String agent) {
        try {
            balance += depositAmount;
            System.out.println("Deposit " + agent +" deposits $" + depositAmount + " into account " + acctName + "\t\t\tBalance is: $ " + balance + "\t\t" + ++transactionNumber);
            int transactionAmt = transactionNumber;
            System.out.println();
            if (depositAmount > DEPOSIT_ALERT_LEVEL){
                flagged_transaction(depositAmount, agent, "Deposit",transactionAmt);
            }
        } catch (Exception e) {
            System.out.println("Exception thrown making a deposit.");
        } 
    }

    public int getBalance() {
        return balance;
    }

    @Override
    public void flagged_transaction(int value, String name, String trans_type, int transactionAmt) {
            DateTimeFormatter formatTime = DateTimeFormatter.ofPattern("MM/dd/yyyy H:mm:ss z");
            ZonedDateTime timeZone = ZonedDateTime.now();
            try{
                FileWriter outputFileWriter = new FileWriter (new File("./transactions.csv"),true);
                BufferedWriter outputBufWriter = new BufferedWriter(outputFileWriter);
                outputBufWriter.write(name + " issued " + trans_type + " of $" + value + " at: " + formatTime.format(timeZone) + "  Transaction Number: " + transactionAmt + "\n");
        
                outputBufWriter.write("\n");
                outputBufWriter.close();
             }
            catch(IOException ioexception){
            }     
            System.out.println("* * * Flagged Transaction * * * " + name + " Made A " + trans_type + " In Excess Of $" + value + " USD - See Flagged Transaction Log");
            System.out.println();
    }

    public boolean lock() {
        return accessLock.tryLock();
    }

    public void unlock() {
        accessLock.unlock();
        return;
    }

    @Override
    public void transfer(int transfer, ABankAccount sourceAccount, ABankAccount destinationAccount, String agentName) {
        try{
            if(sourceAccount.getBalance() < transfer){
                System.out.println("TRANSFER --> " + agentName + " attempts to transfer $" + transfer + " from " + sourceAccount.toString() + " to " + destinationAccount.toString() + ", Balance only $" + balance + ". TRANSFER ABORTED - INSUFFICIENT FUNDS!!!");
                System.out.println();
                return;
            }
            
            destinationAccount.balance = destinationAccount.balance + transfer;
            sourceAccount.balance = sourceAccount.balance - transfer;

            System.out.println("TRANSFER--> "+ agentName +" transferring $"+transfer+" from "+ sourceAccount.toString() + " to "+ destinationAccount.toString() + " - - "+ sourceAccount.toString() +" balance is now $" + sourceAccount.balance + "\t\t" + ++transactionNumber);
            int transactionAmt = transactionNumber;

            System.out.printf("TRANSFER COMPLETE--> Account " + destinationAccount.toString() + " balance now: $" + destinationAccount.balance +"\n");
            System.out.println();

            if (transfer >= TRANSFER_ALERT_LEVEL){
                flagged_transaction(transfer, agentName, "Transfer", transactionAmt);
            } 
        }
        catch(Exception e){
            System.out.println("Exception thrown making a transfer.");
        }
        }
        public Lock getLock() {
            return accessLock;
        }

        @Override
        public String toString(){
            return name;
        }

        public static int getTransactionCount() {
            return transactionNumber;
        }

    }
    