package tcp0;

public class LogicaCasasServ {

    public static int precioHab(int numHab){
        return 30500*numHab;
    }
    public static int precioBan(int numBan){
        return 16007*numBan;
    }
    public static int precioTrast(boolean hasStor){
        return hasStor ? 8402 : 0;
    }
    public static int precioGar(boolean hasGar){
        return hasGar ? 14033 : 0;
    }
}