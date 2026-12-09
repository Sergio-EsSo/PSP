package tcp1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClienteSupermercado {

    public static void main(String[] args) {
        
        String host = "localhost";
        int port = 6000;
        List<Producto> productos = new ArrayList<>();
        
        System.out.println("Esperando servidor...");

        try(
            Socket cli = new Socket(host, port);
            ObjectOutputStream oos = new ObjectOutputStream(cli.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(cli.getInputStream());
        ){
            oos.flush();


            ois.close();
            oos.close();
            cli.close();
        }
        catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
}