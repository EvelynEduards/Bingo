
package bingogenericos;

public class BingoGenericos {

    public static void main(String[] args) {
    BolilleroNumeros bingo = new BolilleroNumeros();
    BolilleroStrings bingoS = new BolilleroStrings();
    BolilleroF1 carrera = new BolilleroF1();
    Bingo<FormulaUno> f1 = new Bingo<>();

    Integer[] carga = new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    String[] cargaS = new String[]{"Gonzalez", "Lopez", "Suarez", "Messi"};
    FormulaUno[] autos = new FormulaUno[]{
    new FormulaUno("Franco", Escuderia.ALPINE),
    new FormulaUno("Max", Escuderia.RED_BULL),
    new FormulaUno("Russel", Escuderia.MERCEDES),
    new FormulaUno("Alonso", Escuderia.ASTON_MARTIN),
    new FormulaUno("Ayrton", Escuderia.WILLIAMS) // The last part "WI" is cut off, assuming it's part of an enum value
};
    

    bingo.cargarBolillero(carga); 
    BolilleroNumeros.cargarBolillero(bingo, carga); //CARGA X METODLO CLASES
    BolilleroStrings.cargarBolillero(bingoS, cargaS);
    BolilleroF1.cargarBolillero(carrera, autos);
    Bingo.cargarBolillero(f1, autos);

    System.out.println("Iniciando bingo!!");

    while (bingo.quedanBolillas()) {
        esperar(1); 
        System.out.println(bingo.getBolillaSinRepo());
    }
    
     while (bingoS.quedanBolillas()) {
        esperar(1); 
        System.out.println(bingoS.getBolillaSinRepo());
    }
     
     while (carrera.quedanBolillas()) {
        esperar(1); 
        System.out.println(carrera.getBolillaSinRepo());
    }

    System.out.println("Fin del bingo");
    
 
}

private static void esperar(int segundos) {
        try {
            Thread.sleep(segundos * 1000); // 1000 milisegundos = 1 segundo
        } catch (InterruptedException e) {
            // Si el hilo es interrumpido mientras duerme
            Thread.currentThread().interrupt(); // Restablece el estado de interrupción del hilo
            System.err.println("La espera fue interrumpida."); // Mensaje de error si se interrumpe
        }
    }
}
