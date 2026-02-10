import java.rmi.Naming;

public class ClienteRestaurante {
    static void main() {
        try {

            //Buscar al cocinero (obtiene el STUB)
            Cocinero mesero = (Cocinero) Naming.lookup("rmi://localhost/Cocinero");

            //Hacer el pedido
            String respuesta = mesero.prepararPlatillo("Hamburgesa con papas");

            System.out.println(respuesta);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
