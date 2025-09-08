/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio01;


public class Pilha<T> implements IEstruturaDeDados<T> {
    private T[] elementos;
    private int topo;
    
    public Pilha(int capacidade){
        this.elementos = (T[]) new Object[capacidade];
        this.topo = -1;
    }
    
    @Override
    public int tamanho(){
        return topo + 1;
    }
    
    @Override
    public boolean estaVazia(){
        return topo == -1;
    }
    
    @Override
    public void adicionar(T valor){
        if(topo == elementos.length - 1){
            throw new RuntimeException("A pilha está cheia!");
        }
        elementos[++topo] = valor;
    }
    
    @Override
    public T remover(){
        if(estaVazia()){
            throw new RuntimeException("A pilha está vazia!");
        }
        return elementos[topo--];
    }
    
    @Override 
    public T peek(){
        if(estaVazia()){
            throw new RuntimeException("Pilha Vazia!");
        }
        return elementos[topo];
    }
}
