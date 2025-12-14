package Cau6;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RmiServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            HelloService service = new HelloServiceImpl();
            Naming.rebind("rmi://localhost:1099/HelloService", service);
            System.out.println("Server RMI da san sang...");
        } catch (Exception e) {
            System.err.println("Loi Server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
