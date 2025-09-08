/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio05_pilhas_encadeadas;


public class PilhaEncadeada<T> {
    private No<T> topo;
    private int tamanho;
    
    public PilhaEncadeada(){
        this.topo = null;
        this.tamanho = 0;
    }
    
    public boolean estaVazia(){
        return topo == null;
    }
    
    public void adicionar(T dado){
        No<T> novoNo = new No<>(dado);
        if(!estaVazia()){
            novoNo.setProximo(topo);
        }
        topo = novoNo;
        tamanho++;
    }
    
    public T remover(){
        if(estaVazia()){
            throw new RuntimeException("A pilha está vazia!");
        }
        T dadoRemovido = topo.getDado();
        topo = topo.getProximo();
        tamanho --;
        return dadoRemovido;
    }
}
