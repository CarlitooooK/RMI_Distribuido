// Claves:
//
//Este es el objeto real
//
//Vive en el servidor
//
//No sabe nada del cliente


import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CocineroImpl extends UnicastRemoteObject implements Cocinero {
    protected CocineroImpl() throws RemoteException{
        super();
    }


    @Override
    public String prepararPlatillo(String platillo) throws RemoteException {
        return "El cocinero preparó: "+platillo;
    }
}
