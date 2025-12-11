package org.example;

import java.sql.SQLOutput;
import java.util.Random;

public class Luta {
    //ATRIBUTOS
    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;

    //MÉTODOS
    //PERSONALIZADOS
    public void marcarLuta(Lutador l2,Lutador l3) {
        if (l2.getCategoria().equals(l3.getCategoria()) && l2!= l3){
            this.aprovada=true;
            this.desafiado=l2;
            this.desafiante=l3;
        } else{
            this.aprovada = false;
            this.desafiado= null;
            this.desafiante=null;
        }
    }
    public void lutar(){
        if (this.aprovada){
            System.out.println("==== DESAFIADO ====\n");
            this.getDesafiado().apresentar();
            System.out.println("==== DESAFIANTE ====\n");
            this.getDesafiante().apresentar();

            Random aleatorio = new Random();
            int vencedor = aleatorio.nextInt(4);
            switch (vencedor){
                case 0:
                    System.out.println("JOGO EMPATOU!!! DUAS HORROROSAS TAMBÉM NÉ? NÃO TEM COMO DAR CERTO KKKKKKK");
                    this.desafiante.empatarLuta();
                    this.desafiado.empatarLuta();
                    break;

                case 1:
                    System.out.println("JOGO CANCELADO! AS LUTADORAS SÃO MUITO RUINS PARA JOGAR");
                    this.desafiante.empatarLuta();
                    this.desafiado.empatarLuta();
                    break;

                case 2:
                    System.out.println("VITÓRIA DA " + this.desafiado.getNome() + "NÃO SEI COMO ESSA TROXA  GANHOU, MAS MILAGRES ACONTECEM");
                    this.desafiado.ganharLuta();
                    this.desafiante.perderLuta();
                    break;

                case 3:
                    System.out.println("VITÓRIA DA " + this.desafiante.getNome() + "NÃO SEI COMO ESSA TROXA LOIRA GANHOU, A OUTRA DEVE SER MUITO RUIM MESMO");
                    this.desafiado.perderLuta();
                    this.desafiante.ganharLuta();
                    break;
            }

        } else {
            System.out.println("A LUTA NÃO PODE ACONTECER!!!");
        }

    }
    /*
    //CONSTRUTOR

    public Luta(Lutador desafiado, Lutador desafiante, int rounds, boolean aprovada) {
        this.desafiado = desafiado;
        this.desafiante = desafiante;
        this.rounds = rounds;
        this.aprovada = aprovada;
    }
*/
    //ESPECIAL

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public int getRounds() {
        return rounds;
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }
}
