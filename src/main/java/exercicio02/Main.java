/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio02;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
            
        Scanner sc = new Scanner(System.in);
        
        Pilha<Integer> comandos = new Pilha<>(10);
        
        System.out.println("Digite o numero de um comando, 'DESFAZER' ou 'SAIR'.");

        while(true){
            exibirComandos(comandos);
            
            System.out.println("Açao: ");
            String entrada = sc.nextLine();
            
            if(entrada.equalsIgnoreCase("SAIR")){
                System.out.println("Finalizado");
                break;
            }
            
            if(entrada.equalsIgnoreCase("DESFAZER")){
                if(comandos.estaVazia()){
                    System.out.println("Nao e possivel desfazer, digite algo primeiro");
                }
                else{
                    Integer comandoDesfeito = comandos.remover();
                    System.out.println("O comando '" + comandoDesfeito + "' foi revertido");
                }
                continue;
            }
              
            try {
                Integer comandoId = Integer.parseInt(entrada);
                comandos.adicionar(comandoId);
                System.out.println("Executando e salvando comando: '" + comandoId + "'");
            }
            catch(NumberFormatException e){
                System.out.println("Erro: Entrada invalida. Digite um numero, 'DESFAZER' ou 'SAIR'.");
            }
            catch (RuntimeException e){
                System.out.println("ERRO: " + e.getMessage());
            }
        }
       
    }
    
    private static void exibirComandos(Pilha<Integer> comandos){
        System.out.println("Comandos executados: ");
        if(comandos.estaVazia()){
            System.out.println("(Vazia)");
            return;
        }
        
        for(int i = 0; i < comandos.tamanho(); i++){
            System.out.println((i + 1) + " - Comando: " + comandos.get(i));
        }
    }
    
    
    
}
