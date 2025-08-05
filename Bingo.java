package bingogenericos;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

public class Bingo <T> {
    private List<T> bolillas = new ArrayList<>();
    private Random aleatorio = new Random (); 

    public void agregarBolilla(T bolilla) {
        bolillas.add(bolilla);
    }

    public T getBolillaRepo() {
        checkBolillas();
        return bolillas.get(nextRandomIndex());
    }

    public T getBolillaSinRepo() {
        if (!quedanBolillas()) {
            throw new NoSuchElementException("No quedan mas bolillas");
        }
        return bolillas.remove(nextRandomIndex());
    }
    
    private void checkBolillas() {
    if (!quedanBolillas()) {
        throw new NoSuchElementException("No quedan mas bolillas");
        }
    }
    
    private int nextRandomIndex() {
        return aleatorio.nextInt(bolillas.size());
    }

    public boolean quedanBolillas() {
        return !bolillas.isEmpty();
    }
    
    //VERSION INSTANCIA 
    public void cargarBolillero(T[] carga) {
    for (int i = 0; i < carga.length; i++) {
        agregarBolilla(carga[i]);
    }
}
    
    //VERSINO CLASES
    
    public static <T> void cargarBolillero(Bingo <T> bolillero, T[] carga) {
    for (int i = 0; i < carga.length; i++) {
        bolillero.agregarBolilla(carga[i]);
    }
}
}

