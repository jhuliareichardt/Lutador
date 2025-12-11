package org.example;

import java.sql.SQLOutput;

public class Lutador {
    // ATRIBUTOS
    private String nome;
    private String nacionalidade;
    private int idade;
    private double altura;
    private double peso;
    private String categoria;
    private int vitorias, derrotas, empates;

    //MÉTODOS
    //CONSTRUTOR

    public Lutador(String no, int em, int id, String nac, double alt, double pe, int vit, int der) {
        this.nome = no;
        this.empates = em;
        this.idade = id;
        this.nacionalidade = nac;
        this.altura = alt;
        this.setPeso(pe);
        this.vitorias = vit;
        this.derrotas = der;
    }

    // ESPECIAIS
    //GETTER SETTER

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
        this.setCategoria();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria() {
        if ( this.peso < 52.2 ){
            this.categoria = "Está abaixo do peso";

        } else if (this.peso <= 70.3) {
            this.categoria = "Peso leve";

        }else if (this.peso <= 83.9) {
            this.categoria = "Peso Médio";

        } else if (this.peso <= 120.2) {
            this.categoria = "Peso Pesado";

        } else {
            this.categoria = "Está acima do peso";

        }
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }


    //PERSONALIZADOS
        public void apresentar () {
            System.out.println("==========================");
            System.out.println("CHEGOU A HORA!");
            System.out.println("LUTADOR " + this.getNome());
            System.out.println("Diretamente de " + this.getNacionalidade());
            System.out.println("Com "+ this.getIdade() + " anos, altura de "+ this.getAltura() + "m e pesando " + this.getPeso() +"Kg");
            System.out.println("Com " + this.getVitorias() + " Vitórias");
            System.out.println(this.getDerrotas() + " Derrotas");
            System.out.println(this.getEmpates() + " Empates");
        }
        public void status (){
            System.out.println(this.getNome() + " é um peso " + this.getCategoria());
            System.out.println("Ganhou " + this.getVitorias() + " vezes.");
            System.out.println("Perdeu " + this.getDerrotas()+ " vezes.");
            System.out.println("Empatou " + this.getEmpates() + " vezes.");


        }
        public void ganharLuta(){
            this.setVitorias(this.getVitorias() + 1);

        }
        public void perderLuta(){
            this.setDerrotas(this.getDerrotas() + 1);

        }
        public void empatarLuta(){
            this.setEmpates(this.getEmpates() + 1);

        }

 }
