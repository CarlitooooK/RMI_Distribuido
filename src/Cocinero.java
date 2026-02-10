import java.rmi.Remote;
import java.rmi.RemoteException;


public interface Cocinero extends Remote{
    String prepararPlatillo(String platillo) throws RemoteException;
}
