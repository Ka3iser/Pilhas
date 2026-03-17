package com.ebac.pilhas;

public class Pilhas {

    private Object[] pilhas;
    public Pilhas(Object[] pilhas) {}

    private int topoDaPilha = 0;

    public Pilhas(int capacidadeMaxima){

        pilhas = new Object[capacidadeMaxima];
    }

    public void empilhar(Object object){

        if(!isPilhaCheia()){
            pilhas[topoDaPilha] = object;
            topoDaPilha++;

            System.out.println(String.format("Elemento %s empilhado", object));
        }
        else{
            System.out.println("A pilha está cheia, você precisa desempilhar um elemento antes de empilhar um novo");
        }

    }

    public void Desempilhar(){
        if(!pilhaVazia()){
            topoDaPilha--;
            System.out.println(String.format("Elemento %s desempilhado", pilhas[topoDaPilha]));
            pilhas[topoDaPilha] = null;
        } else {
            System.out.println("Pilha vazia");
        }

    }

    public void MostrarPilha(){
        System.out.println("\n|");
        for(int i = 0; i < topoDaPilha; i++){
            if(pilhas[i] != null){
                System.out.print(String.format("Elemento %s, ", pilhas[i]));
            }
        }

        System.out.println();
    }

    private boolean pilhaVazia() {
        return topoDaPilha == 0;
    }

    public boolean isPilhaCheia(){
        return topoDaPilha == pilhas.length;
    }

    public int QuantidadePilha(){
        System.out.println(String.format("\n\nA pilha tem %d elemento(s)", topoDaPilha));
        return topoDaPilha;
    }
}
