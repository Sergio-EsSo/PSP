package tcp0;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Casa implements Serializable {

    private static final long serialVersionUID = 1L; 

    private int numHabitaciones;
    private int numBanos;
    private boolean trastero;
    private boolean garaje;

    public Casa(int nH, int nB, boolean trast, boolean garj){
        this.numHabitaciones = nH;
        this.numBanos = nB;
        this.trastero = trast;
        this.garaje = garj;
    }

    public int getNumHabitaciones() {
        return numHabitaciones;
    }
    public void setNumHabitaciones(int numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }
    public int getNumBanos() {
        return numBanos;
    }
    public void setNumBanos(int numBanos) {
        this.numBanos = numBanos;
    }
    public boolean isTrastero() {
        return trastero;
    }
    public void setTrastero(boolean trastero) {
        this.trastero = trastero;
    }
    public boolean isGaraje() {
        return garaje;
    }
    public void setGaraje(boolean garaje) {
        this.garaje = garaje;
    }

    @Override
    public String toString(){
        return "Habitaciones: "+numHabitaciones+
            "\nBaños: "+numBanos+
            "\nTrastero? "+trastero+
            "\nGaraje? "+garaje+
            "\n-----";
    }
}