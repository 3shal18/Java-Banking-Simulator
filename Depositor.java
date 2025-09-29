import java.util.Random;

public class Depositor implements Runnable {
    private static final int MAXSLEEPTIME = 1700;
    private static final int MAX_DEPOSIT = 600;
    private ABankAccount jointAccount1;
    private ABankAccount jointAccount2;
    private String name;


    private static final Random sleepTime = new Random();

    public Depositor(ABankAccount acc1, ABankAccount acc2, String tname) {
        jointAccount1 = acc1;
        jointAccount2 = acc2;
        name = tname;
    }
    @Override
    public void run() {
        while (true) {
            try {
                int accountNumber = (Math.random() < 0.5) ? 1 : 2;
                int depositAmount = sleepTime.nextInt(MAX_DEPOSIT) + 1;

                if (accountNumber == 1) {
                    if(jointAccount1.lock()){
                       try {
                        jointAccount1.deposit(depositAmount, "JA-1", name);
                        
                        } finally {
                            jointAccount1.unlock();
                        } 
                    }
                    
                } else {
                    
                    if(jointAccount2.lock()){
                        try {
                            jointAccount2.deposit(depositAmount, "JA-2", name);
                            
                        } finally {
                            jointAccount2.unlock();
                        }
                    }
                }
                Thread.sleep(sleepTime.nextInt(MAXSLEEPTIME) + 1);
                Thread.yield();

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
