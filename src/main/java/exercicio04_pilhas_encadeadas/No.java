/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio04_pilhas_encadeadas;


public class No<T> {
    private T dado;
    private No<T> proximo;
    
    public No(T dado){
        this.dado = dado;
        this.proximo = null;
    }
    
    public T getDado(){
        return dado;
    }
    
    public void setDado(T dado){
        this.dado = dado;
    }
    
    public No<T> getProximo(){
        return proximo;
    }
    
    public void setProximo(No<T> proximo){
        this.proximo = proximo;
    }
}
