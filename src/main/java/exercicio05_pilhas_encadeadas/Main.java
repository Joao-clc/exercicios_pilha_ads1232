/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio05_pilhas_encadeadas;

import java.util.Scanner;


public class Main {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma expressão matematica: ");
        String exp = sc.nextLine();
        
        boolean resultado = verificarBalanceamento(exp);
        
        if(resultado){
            System.out.println("Os parênteses na expressão estão balanceados CORRETAMENTE.");
        }
        else{
            System.out.println("Os parênteses na expressão estão DESBALANCEADOS.");
        }
    }
    
    public static boolean verificarBalanceamento(String exp){
        PilhaEncadeada<Character> pilha = new PilhaEncadeada<>();
        
        for(int i = 0; i < exp.length(); i++){
            char caractere = exp.charAt(i);
            
            if(caractere == '('){
                pilha.adicionar(caractere);
            }
            else if(caractere == ')'){
                if(pilha.estaVazia()){
                    return false;
                }
                pilha.remover();
            }
        }
        
        return pilha.estaVazia();
    }
    
}
