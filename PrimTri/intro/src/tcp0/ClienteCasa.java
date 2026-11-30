package tcp0;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClienteCasa {

    public static void main(String[] args) {
        
        //datos
        String host = "localhost";
        int port = 6000;
        List<Casa> lista = new ArrayList<>();

        System.out.println("Esperando al servidor...");

        try(
            Socket cliente = new Socket(host, port);
            ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream());
        ){
            oos.flush();

            //se meten los objetos en una lista
            boolean seguir = true;
            while(seguir == true){
                Casa c = LogicaCasasCli.pedirCasa();
                lista.add(c);
                seguir = LogicaCasasCli.seguir();
            }

            //se envian
            oos.writeObject(lista);
            oos.flush();

            //se recibe
            for(Casa c : lista){
                System.out.print("|| La casa con "+c.getNumHabitaciones()+" habitacion(es), "+
                    +c.getNumBanos()+" baño(s) ");
                if(c.isTrastero()) System.out.print("y trastero ");
                if(c.isGaraje()) System.out.print("y garaje "); 
                System.out.println("tiene un precio total de $"+ois.readInt()+"");
            }

            //cerrar
            ois.close();
            oos.close();
            cliente.close();

        }catch(IOException e){
            System.err.println("Error: "+e.getMessage());
        }
    }
}