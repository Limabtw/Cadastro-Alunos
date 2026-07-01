package com.orientacaoobjetos.entity;

public class Aluno {

    private String nome;
    private int idade;
    private double[] notas;

    public Aluno(String nome, int idade, int quantidadeNotas) {
        this.nome = nome;
        this.idade = idade;
        this.notas = new double[quantidadeNotas];
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int posicao, double nota) {
        notas[posicao] = nota;
    }

    public double calcularMedia() {

        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.length;
    }
}