/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio03;

import java.util.Scanner;

/**
 *
 * @author camar
 */
public class Main {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Pilha<Character> texto = new Pilha<>(100);
        
        System.out.println("Digite, use 'BACKSPACE' para apagar, ou 'ENTER' para finalizar.");
        
        while(true){
            System.out.println("Texto atual: " + construirTexto(texto) + " ");
            System.out.println("Digite: ");
            String entrada = sc.nextLine();
            
            if(entrada.equalsIgnoreCase("ENTER")){
                System.out.println("Texto Digitado: ");
                System.out.println(construirTexto(texto));
                break;
            }
            
            if(entrada.equalsIgnoreCase("BACKSPACE")){
                if(!texto.estaVazia()){
                    texto.remover();
                }
                continue;
            }
            
            for(char c : entrada.toCharArray()){
                try{
                    texto.adicionar(c);
                }
                catch (RuntimeException e){
                    System.out.println("Erro: Limite de caracteres atingido!");
                    break;
                }
            }
        }
    }
    
    private static String construirTexto(Pilha<Character> pilha){
        Pilha<Character> pilhaAuxiliar = new Pilha<>(pilha.tamanho());
        
        while(!pilha.estaVazia()){
            pilhaAuxiliar.adicionar(pilha.remover());
        }
        
        StringBuilder sb = new StringBuilder();
        
        while(!pilhaAuxiliar.estaVazia()){
            Character c = pilhaAuxiliar.remover();
            sb.append(c);
            pilha.adicionar(c);
        }
        return sb.toString();
    }
    
}
