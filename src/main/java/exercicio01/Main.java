/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package exercicio01;

import java.util.Scanner;

/**
 *
 * @author camar
 */
public class Main {

    public static void main(String[] args) {
           
        Scanner sc = new Scanner(System.in);
        
        Pilha<String> historico = new Pilha<>(10);

        
        
        while(true){
            exibirHistorico(historico);
            
            System.out.println("Digite a URL de um site, 'VOLTAR'(para remover o ultimo site) ou 'SAIR'(para encerrar): " );
            String entrada = sc.nextLine();
            
            if(entrada.equalsIgnoreCase("SAIR")){
                System.out.println("Encerrando navegador...");
                break;
            }
            
            if(entrada.equalsIgnoreCase("VOLTAR")){
                if(historico.estaVazia()){
                    System.out.println("Não há sites para remover!");
                }
                else{
                    String siteAnterior = historico.remover();
                    System.out.println("O site " + siteAnterior + " foi removido do historico!");
                }
                continue;
            }
            try{
                historico.adicionar(entrada);
                System.out.println("Adicionando " + entrada + " ao historico!");
            }
            catch(RuntimeException e){
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
    
    private static void exibirHistorico(Pilha<String> historico){
        System.out.println("Historico de navegacao atual: ");
        if(historico.estaVazia()){
            System.out.println("Sem historico atualmente");
            return;
        }
        
        Pilha<String> pilhaAuxiliar = new Pilha<>(historico.tamanho());
        
        while(!historico.estaVazia()){
            pilhaAuxiliar.adicionar(historico.remover());
        }
        
        int contador = 1;
        
        while(!pilhaAuxiliar.estaVazia()){
            String url = pilhaAuxiliar.remover();
            System.out.println(contador + " - " + url);
            historico.adicionar(url);
            contador++;
        }
    }
}
