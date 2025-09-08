/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio04_pilhas_encadeadas;

import java.util.Scanner;


public class Main {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma frase: ");
        String fraseOriginal = sc.nextLine();
        
        PilhaEncadeada<Character> pilha = new PilhaEncadeada<>();
        
        for(int i =0; i< fraseOriginal.length(); i++){
            pilha.adicionar(fraseOriginal.charAt(i));
        }
        
        StringBuilder fraseInvertida = new StringBuilder();
        while (!pilha.estaVazia()){
            fraseInvertida.append(pilha.remover());
        }
        
        System.out.println("Frase original: " + fraseOriginal);
        System.out.println("Frase invertida: " + fraseInvertida);
    }
    
}
