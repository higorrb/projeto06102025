package org.example;


public class Main {
    public static void main(String[] args) {

        double porcentagem;

        BolsaEstudo bs = new BolsaEstudo(3500,8,"Curso técnico");
        OportunidadeEstudo op = new OportunidadeEstudo();
        porcentagem = op.calcularBolsa(bs);

        System.out.println("porcentagem de desconto: " + porcentagem + "%");

    }
}
