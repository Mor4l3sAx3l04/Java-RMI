package javarmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Cliente {
    public static void main(String[] args){
        try {
            Registry registro = LocateRegistry.getRegistry("192.168.176.199",1099);
            HolaMundo stub = (HolaMundo) registro.lookup("Hola Mundo");
            String respuesta = stub.saludar("Palacios Fernandez");
            System.out.println("Respuesta del servidor: " + respuesta + " desde 192.168.176.190");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    
}
