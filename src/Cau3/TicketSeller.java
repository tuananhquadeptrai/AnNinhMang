package Cau3;

public class TicketSeller extends Thread {
    private final TicketCounter counter;
    private final boolean synchronizedMode;
    private final String sellerName;
    private final int delayMs;
    private int soldCount;

    public TicketSeller(TicketCounter counter, boolean synchronizedMode, String sellerName, int delayMs) {
        this.counter = counter;
        this.synchronizedMode = synchronizedMode;
        this.sellerName = sellerName;
        this.delayMs = delayMs;
        this.soldCount = 0;
    }

    @Override
    public void run() {
        while (true) {
            boolean sold;
            if (synchronizedMode) {
                sold = counter.sellOneSync();
            } else {
                sold = counter.sellOneUnsync();
            }
            
            if (!sold) {
                break;
            }
            
            soldCount++;
            
            if (delayMs > 0) {
                try {
                    Thread.sleep(delayMs);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
    }

    public int getSoldCount() {
        return soldCount;
    }

    public String getSellerName() {
        return sellerName;
    }
}
