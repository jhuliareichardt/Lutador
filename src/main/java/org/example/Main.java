package org.example;
public class Main{

    public static void main(String[] args) {
       Lutador l[] = new Lutador[6];
        l[0] = new Lutador("Jhulia", 0, 17, "Brasil", 1.55,
                55, 99999999,0);
        l[1] = new Lutador("Julia a troxa", 7, 18, "India comendo rato", 1.70, 65,100000000, 0);
        l[2] = new Lutador("Julia a troxa ", 7, 18, "India comendo rato", 1.65, 530, 0, 15654412);
        l[3] = new Lutador("Lais a loira burra ", 9, 17, "Ucrania, tomando sopa de barata com bituca ", 1.65, 53, 6, 22);
        l[4] = new Lutador("Ana", 50, 17, "Brasil", 1.70, 55, 10, 30);
        l[5] = new Lutador("Bia", 7, 18, "Cracolandia", 1.60, 56,20,15);
    /*
        l[0].ganharLuta();
        l[0].apresentar();

        l[1].ganharLuta();
        l[1].apresentar();

        l[2].perderLuta();
        l[2].apresentar();

        l[3].perderLuta();
        l[3].apresentar();

        l[4].perderLuta();
        l[4].apresentar();

        l[5].perderLuta();
        l[5].apresentar();

        Lutador l2 = new Lutador("Lais loira azeda", 13,17, "Ucrania, Comida Favorita: Sopa de barata quentinha com pelo de rato", 1.65,60,13,13);
        Lutador l1 = new Lutador("Julia a troxa insuportavel", 0, 18,"Haiti descendente indiana  Comida Favorita: Rato empanado frito", 1.65, 8,0,99999999);
 */
        Luta ufc = new Luta();
        ufc.marcarLuta(l[1], l[3]);
        ufc.lutar();
        l[1].status();
        l[2].status();

    }
}