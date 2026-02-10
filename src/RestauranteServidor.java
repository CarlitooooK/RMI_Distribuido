import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class RestauranteServidor {
    static void main() throws MalformedURLException {
        try{

            //Hacer el registro
            LocateRegistry.createRegistry(1099);

            //Crear cocinero
            Cocinero cocinero = new CocineroImpl();

            //Registrar el servicio
            Naming.rebind("rmi://localhost/Cocinero",cocinero);

            //Java crea automaticamente el skeleton
            System.out.println("Restaurante Abierto, Cocinero Listo.");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
