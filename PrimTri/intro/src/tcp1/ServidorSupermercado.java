package tcp1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ServidorSupermercado {

    public static void main(String[] args) {
        
        int puerto = 6000;
        System.out.print("Esperando... ");

        try(
            ServerSocket server = new ServerSocket(puerto);
            Socket cli = server.accept();
            ObjectOutputStream oos = new ObjectOutputStream(cli.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(cli.getInputStream());
        ){
            oos.flush();
            System.out.println("Conectado a un cliente!");

            //se recibe la lista
            ArrayList<Producto> listaServer = (ArrayList<Producto>) ois.readObject();

            double totalCesta = 0d;

            for(Producto p : listaServer){
                double totalProducto = (p.getPrecio()*p.getUnidades())*1.04; //con IVA superreducido (alimentos)
                double totalRedondeado = Math.round(totalProducto*100d)/100d; //limpieza
                oos.writeDouble(totalRedondeado); //se envia uno a uno 
                totalCesta += totalRedondeado;
            }

            //se manda el recibo de la compra (con IVA)
            oos.writeDouble(totalCesta);

            oos.close();
            ois.close();
            cli.close();
            server.close();
        }
        catch(IOException e){
            System.err.println(e.getMessage());
        }
        catch(ClassNotFoundException e){
            System.err.println(e.getMessage());
        }
    }
}