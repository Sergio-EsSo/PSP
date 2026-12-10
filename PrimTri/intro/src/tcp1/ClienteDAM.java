package tcp1;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteDAM {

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

            ois.close();
            oos.close();
            cli.close();
        }
        catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
}