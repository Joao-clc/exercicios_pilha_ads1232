/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package exercicio01;

public interface IEstruturaDeDados<T> {
    void adicionar(T valor);
    T remover();
    int tamanho();
    boolean estaVazia();
    T peek();
}
