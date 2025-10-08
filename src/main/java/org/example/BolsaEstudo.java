package org.example;

public class BolsaEstudo {

    private double rendaMensal;
    private double notaMedia;
    private String Curso;

    public BolsaEstudo(double rendaMensal, double notaMedia, String curso) {
        this.rendaMensal = rendaMensal;
        this.notaMedia = notaMedia;
        Curso = curso;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(double rendaMensal) {
        this.rendaMensal = rendaMensal;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public void setNotaMedia(double notaMedia) {
        this.notaMedia = notaMedia;
    }

    public String getCurso() {
        return Curso;
    }

    public void setCurso(String curso) {
        Curso = curso;
    }
}
