package tcp0;

import java.util.Scanner;

public class LogicaCasasCli {

    private static final Scanner sc = new Scanner(System.in);

    public static Casa pedirCasa(){

        boolean valido = false;
        System.out.print("\nIngresa el número de habitaciones: ");
        int hab = 0;
        while(!valido){
            try{
                hab = Integer.parseInt(sc.nextLine().trim());
                if(hab > 0){
                    valido = true;
                } else{
                    System.out.print("Introduce un número de habitaciones válido: ");
                }
            } catch (NumberFormatException e){
                System.out.print("Introduce un número de habitaciones válido: ");
            }
        }
        valido = false;
        System.out.print("\nIngresa el número de baños: ");
        int ban = 0;
        while(!valido){
            try{
                ban = Integer.parseInt(sc.nextLine().trim());
                if(ban > 0){
                    valido = true;
                } else{
                    System.out.print("Introduce un número de baños válido: ");
                }
            } catch (NumberFormatException e){
                System.out.print("Introduce un número de baños válido: ");
            }
        }
        valido = false;
        System.out.print("\nTiene trastero (y/N)? ");
        boolean storage = false;
        while(!valido){
            String retorno = sc.nextLine();

            if(retorno.isBlank() || retorno.trim().equalsIgnoreCase("n")){
                storage = false;
                valido = true;
            }
            else if(retorno.trim().equalsIgnoreCase("y")){
                storage = true;
                valido = true;
            }
            else{
                System.out.print("Entrada no válida. Tiene trastero (y/N)? ");
            }
        }
        valido = false;
        System.out.print("\nTiene garaje (y/N)? ");
        boolean grg = false;
        while(!valido){
            String retorno = sc.nextLine();

            if(retorno.isBlank() || retorno.trim().equalsIgnoreCase("n")){
                grg = false;
                valido = true;
            }
            else if(retorno.trim().equalsIgnoreCase("y")){
                grg = true;
                valido = true;
            }
            else{
                System.out.print("Entrada no válida. Tiene garaje (y/N)? ");
            }
        }

        Casa c = new Casa(hab, ban, storage, grg);
        return c;
    }

    public static boolean seguir(){
        while (true) {
            System.out.print("\n¿Quieres seguir introduciendo datos? (Y/n): ");
            String retorno = sc.nextLine();

            if (retorno.isBlank() || retorno.trim().equalsIgnoreCase("y")) {
                return true;
            }
            if (retorno.trim().equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Entrada no válida...");
        }
    }
}