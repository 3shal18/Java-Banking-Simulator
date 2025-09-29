import java.util.Random;

public class InternalAudit implements Runnable{
    private ABankAccount jointAccount1;
    private ABankAccount jointAccount2;
    private String agentName;
    private Random rand;
    private int lastAuditTransactionCount;

    private static final int MAXSLEEPTIME = 4500; 

    public InternalAudit(ABankAccount acc1, ABankAccount acc2, String name){
        this.jointAccount1 = acc1;
        this.jointAccount2 = acc2;
        this.agentName = name;
        this.rand = new Random();
        this.lastAuditTransactionCount = 0;
    }
      
    @Override
    public void run() {
        while(true){
            boolean gotLock1 = false;
            boolean gotLock2 = false;

            try {
                gotLock1 = jointAccount1.lock();
                gotLock2 = jointAccount2.lock();

                if (gotLock1 && gotLock2) {
                    System.out.println("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");

                    System.out.println("Internal Bank Audit Beginning...");
                    System.out.println();
                    int totalTransactions = ABankAccount.getTransactionCount();
                    int sinceLastAudit = totalTransactions - lastAuditTransactionCount;

                    System.out.println("The total number of transactions since the last Internal Audit is: " 
                                       + sinceLastAudit);
                    System.out.println();
                    System.out.println("INTERNAL BANK AUDITOR FINDS CURRENT ACCOUNT BALANCE FOR JA-1 TO BE: $" 
                                       + jointAccount1.getBalance());
                    System.out.println();

                    System.out.println("INTERNAL BANK AUDITOR FINDS CURRENT ACCOUNT BALANCE FOR JA-2 TO BE: $" 
                                       + jointAccount2.getBalance());
                    System.out.println();

                    System.out.println("Internal Bank Audit Complete\n");

                    System.out.println("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *\n");

                    
                    lastAuditTransactionCount = totalTransactions;
                }
                if(gotLock1){
                    jointAccount1.unlock();
                }
                if(gotLock2){
                    jointAccount2.unlock();
                }
                Thread.sleep(rand.nextInt(MAXSLEEPTIME));

            }catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
        
