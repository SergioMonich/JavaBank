/*
@AUTHOR: SERGIO FELIPE SANTOS MONICH
@DATE: 17/07/2026
@OBJECTIVE: PROJETO DE BANCO PARA TREINAR LÓGICA DE PROGRAMAÇÃO -- BANK PROJECT TO TRAIN PROGRAMMING LOGIC
*/

/*
@NOTES: A classe Conta não deveria se preocupar em ler entrada do usuário; essa é uma responsabilidade da main (isso também é uma boa prática de design: Conta cuida da lógica da conta bancária, e a main/interface cuida da interação com o usuário). -- The Conta class shouldn't worry about reading user input; that's the responsibility of the main (this is also a good design practice: Conta takes care of the bank account logic, and the main/interface handles the user interaction).
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in);
        int optionMenu;
        
        //INTERFACE DO USUÁRIO
        System.out.println("*************************************************************\n"); //incluir linha em branco com \n
        System.out.println("----------------------->>>JAVA BANK<<<-----------------------");
        System.out.println();
        System.out.println("CLIENTE: SERGIO FELIPE SANTOS MONICH");
        System.out.println("NUMERO DA AGENCIA: 0001               NUMERO DA CONTA: 1234-5");
        System.out.println(); //incluir linha em branco com String vazia
        System.out.println("-------------------------------------------------------------");
        System.out.println();
        System.out.println("*************************************************************");

        Conta conta12345 = new Conta(); //é preciso instanciar a classe conta para acessar todos os métodos

        //LÓGICA DO MENU DE OPÇÕES     
        do{
            
            System.out.println();
            System.out.println("MENU DE OPÇÕES:");
            System.out.println("1 - CONSULTAR SALDO");
            System.out.println("2 - DEPOSITAR");    
            System.out.println("3 - SACAR");
            System.out.println("4 - SAIR");
            System.out.println();
            System.out.print("ESCOLHA UMA OPÇÃO: "); //para o cursor ficar na mesma linha do texto, não usar println

            optionMenu = scanner.nextInt();
            
            switch (optionMenu) {
                
                case 1:
                    
                    conta12345.saldo();
                    break;

                case 2:
                    
                    System.out.print("DIGITE O VALOR DO DEPÓSITO: ");
                    double valorDeposito1 = scanner.nextDouble();
                    conta12345.depositar(valorDeposito1);
                    break;
                
                case 3:
                    
                    System.out.print("DIGITE O VALOR DO SAQUE: ");
                    double valorSaque = scanner.nextDouble();
                    conta12345.sacar(valorSaque);
                    break;
                
                case 4:
                    
                    System.out.println("SAIR");
                    break;
                
                default:
                    
                    System.out.println("OPÇÃO INVÁLIDA! TENTE NOVAMENTE.");

            }

        } while (optionMenu != 4);
    
        scanner.close();

    }
}
