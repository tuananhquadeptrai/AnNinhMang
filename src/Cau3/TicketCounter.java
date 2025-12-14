package Cau3;

public class TicketCounter {
    
    private int tickets;
    
    public TicketCounter(int tickets) {
        this.tickets = tickets;
    }
    
    public synchronized boolean sellOneSync() {
        if (tickets > 0) {
            tickets--;
            return true;
        }
        return false;
    }
    
    public boolean sellOneUnsync() {
        if (tickets > 0) {
            tickets--;
            return true;
        }
        return false;
    }
    
    public synchronized int getRemaining() {
        return tickets;
    }
    
    public synchronized void reset(int tickets) {
        this.tickets = tickets;
    }
}
