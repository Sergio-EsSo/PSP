package tcp0;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class ServidorCasa {

    public static void main(String[] args) {
        
        int puerto = 6000;
        System.out.print("Esperando... ");

        try (
            ServerSocket server = new ServerSocket(puerto);
            Socket cliente = server.accept();
            ObjectOutputStream oos = new ObjectOutputStream(cliente.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(cliente.getInputStream());
        ){
            oos.flush();
            System.out.println("Conectado a un Cliente!");

            //se reciben los objetos desde el cliente
            @SuppressWarnings("unchecked")
            List<Casa> listaServer = (List<Casa>) ois.readObject();

            System.out.println("Recibo: ");
            for(Casa c : listaServer){
                System.out.println("---");
                System.out.println(c.toString());
            }

            //se calculan los precios por casa y se envian uno a uno al cliente
            int precioTotal = 0;
            for(Casa c : listaServer){
                precioTotal = LogicaCasasServ.precioHab(c.getNumHabitaciones())+
                    LogicaCasasServ.precioBan(c.getNumBanos())+
                    LogicaCasasServ.precioTrast(c.isTrastero())+
                    LogicaCasasServ.precioGar(c.isGaraje());
                System.out.println("Precio total casa: "+precioTotal);
                oos.writeInt(precioTotal);
            }
            
            //cerrar
            oos.close();
            ois.close();
            cliente.close();
            server.close();
            
        } catch (IOException e) {
            System.err.println("No se ha podido conectar con el Cliente..."+e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("No se ha encontrado la clase Persona: " + e.getMessage());
        }
    }
}