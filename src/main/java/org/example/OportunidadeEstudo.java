package org.example;

public class OportunidadeEstudo {


    public double calcularBolsa(BolsaEstudo bs){
        double bolsa = 0.0;

        //REGRA 1: NOTA MEDIA
        if (bs.getNotaMedia() >= 9){
            bolsa = 0.7;
        } else if (bs.getNotaMedia() >= 8) {
            bolsa = 0.5;
        } else if (bs.getNotaMedia() >= 7) {
            bolsa = 0.3;
        }

        //REGRA 2: RENDA MENSAL
        if (bs.getRendaMensal() >= 4000){
            bolsa += 0.0;
        } else if (bs.getRendaMensal() >= 2000) {
            bolsa += 0.1;
        } else {
            bolsa += 0.2;
        }

        //REGRA 3: TIPO DE CURSO
        if (bs.getCurso().equals("Pós") || bs.getCurso().equals("Graduação")){
            bolsa -= 0.1;
        } else if (bs.getCurso().equals("Curso técnico")){
            bolsa += 0.05;
        }

        bolsa = bolsa * 100;

        if (bolsa > 100){
            bolsa = 100;
        } else if (bolsa < 0){
            bolsa = 0;
        }

        return bolsa;

    }

}
