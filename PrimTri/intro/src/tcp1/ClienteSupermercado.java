package tcp1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteSupermercado {

    public static void main(String[] args) {
        
        String host = "localhost";
        int port = 6000;
        ArrayList<Producto> productos = new ArrayList<Producto>();
        
        System.out.println("Esperando servidor...");

        try(
            Socket cli = new Socket(host, port);
            ObjectOutputStream oos = new ObjectOutputStream(cli.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(cli.getInputStream());
        ){
            oos.flush();

            //se inventan productos
            productos = Producto.generarCarritoCompra();
            Producto.mostrarInfo(productos);

            //se mandan al servidor
            oos.writeObject(productos);

            //el servidor devuelve el ticket INCLUYENDO IVA
            System.out.println("\nRECIBO:\n================");
            for (Producto p : productos) {
                System.out.println(p.getNombre()+" x"+p.getUnidades()+": $"+ois.readDouble());
            }
            System.out.println("================");
            System.out.println("TOTAL: $"+ois.readDouble());

            ois.close();
            oos.close();
            cli.close();
        }
        catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
}