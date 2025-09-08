/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio04_pilhas_encadeadas;


public class PilhaEncadeada <T>{
    private No<T> topo;
    private int tamanho; 
    
    public PilhaEncadeada(){
    this.topo = null;
    this.tamanho = 0;
    }
    
    public boolean estaVazia(){
        return topo == null;
    }
    
    public int getTamanho(){
        return tamanho;
    }
    
    public void adicionar(T dado){ //(push)
        No<T> novoNo = new No<>(dado);
        if(!estaVazia()){
            novoNo.setProximo(topo);
        }
        topo = novoNo;
        tamanho++;
    }
    
    public T remover(){//(pop)
        if(estaVazia()){
            throw new RuntimeException("A pilha está vazia!");
        }
        T dadoRemovido = topo.getDado();
        topo = topo.getProximo();
        tamanho --;
        return dadoRemovido;
    }
}

