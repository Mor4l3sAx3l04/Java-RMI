package javarmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        try {
            HolaMundoImpl obj = new HolaMundoImpl();
            Registry registro = LocateRegistry.createRegistry(1099);
            registro.rebind("Hola Mundo soy Axel", obj);
            System.out.println("Servidor RMI listo....... desde 192.168.176.109");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    
}
