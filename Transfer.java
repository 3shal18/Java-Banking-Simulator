import java.util.Random;

public class Transfer implements Runnable {
    private static final int MAXSLEEPTIME = 2500;
    private static final int MAX_TRANSFER= 99;

    private static final Random transferAmount = new Random();
    private static final Random sleepTime = new Random();

    private ABankAccount jointAccount1;
    private ABankAccount jointAccount2;
    private String agentName;

    
    public Transfer(ABankAccount acc1, ABankAccount acc2, String name) {
        jointAccount1 = acc1;
        jointAccount2 = acc2;
        agentName = name;
    } 
    @Override
    public void run() {
        while (true) {
            try {
                int sourceAccount = (Math.random() < 0.5) ? 1 : 2;
                int transfer = (transferAmount.nextInt(MAX_TRANSFER)) + 1;

                if (sourceAccount == 1) {
                    if(jointAccount1.lock()){
                        if(jointAccount2.lock()){
                            jointAccount1.transfer(transfer, jointAccount1, jointAccount2, agentName);
                            jointAccount2.unlock();
                        } 
                        jointAccount1.unlock();
                    }  
                } 
                else {
                    if(jointAccount2.lock()){
                        if(jointAccount1.lock()){
                            jointAccount2.transfer(transfer, jointAccount1,jointAccount2, agentName);
                            jointAccount1.unlock();
                        }
                        jointAccount2.unlock();    
                    }   
                }
                Thread.sleep(sleepTime.nextInt(MAXSLEEPTIME) + 1);
                Thread.yield();
            }
             catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

