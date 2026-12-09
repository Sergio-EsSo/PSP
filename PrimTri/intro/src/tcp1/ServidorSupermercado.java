package tcp1;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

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

            oos.close();
            ois.close();
            cli.close();
            server.close();
        }
        catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
}