package javarmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class HolaMundoImpl extends UnicastRemoteObject implements HolaMundo {
    protected HolaMundoImpl() throws RemoteException{
        super();
    }
    
    @Override
    public String saludar(String nombre) throws RemoteException {
        return "¡Hola "+ nombre + " desde el servidor RMI!";
    }
    
}
