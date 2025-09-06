package Banco;

import java.util.Scanner;

public class Main {
    public static void main (String[] args) {


        boolean ini = true;
        Scanner sc = new Scanner(System.in);
        Conta jose = new ContaCorrete(400, "José", 8056, 1268157 - 1);
        Conta maria = new ContaPoupanca(750, "Maria", 4381, 63621 - 8);
        Conta doisirmaos = new ContaJuritica(5000, "Doisirmaos", 1986, 48903579 - 2);

        System.out.println("===============================================");
        System.out.println("Olà seja bem vindo ao PrataBANK");

        while (ini){

        System.out.println("Digite a agencia e  o numero da sua conta com digito ou digite Sair");


        String agencinumero = sc.nextLine();



        // para acesar a conta correte a agenca  e a conta e 8056 1268157-1
        if (agencinumero.replace(" ", "").equalsIgnoreCase("80561268157-1")) {
            boolean conta = true;
            System.out.println("\nBem vindo(a) a sua Conta Correte");

            jose.calculartarifamensal();
            while (conta) {

                jose.exibirsaldo();


                System.out.println("\nEscolha a opção que deseja: \n1:Depositar \n2:Sacar \n3:Sair ");
                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {

                    case 1:
                        jose.depositar(0);
                        break;

                    case 2:
                        jose.sacar(0);
                        break;

                    case 3:
                        System.out.println("Saindo da conta...");
                        conta = false;
                        break;

                }
            }


        }

        // para acesar a conta Poupança a agenca  e a conta e 4381 63621-8
        if (agencinumero.replace(" ", "").equalsIgnoreCase("438163621-8")) {
            boolean conta = true;
            System.out.println("\nBem vindo(a) a sua Conta Poupança");

            maria.calculartarifamensal();

            while (conta) {

                maria.exibirsaldo();

                System.out.println("\nEscolha a opção que deseja: \n1:Depositar \n2:Sacar \n3:Sair ");
                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {

                    case 1:
                        maria.depositar(0);
                        break;

                    case 2:
                        maria.sacar(0);
                        break;

                    case 3:
                        System.out.println("Saindo da conta...");
                        conta = false;
                        break;


                }


            }
        }

        //para acesar a conta juritica a agenca  e a conta e 1986 48903579-2
        if (agencinumero.replace(" ", "").equalsIgnoreCase("198648903579-2")) {
            boolean conta = true;
            System.out.println("\nBem vindo(a) a sua Conta Pj");

            doisirmaos.calculartarifamensal();

            while (conta) {

                doisirmaos.exibirsaldo();

                System.out.println("\nEscolha a opção que deseja: \n1:Depositar \n2:Sacar \n3:Sair ");
                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {

                    case 1:
                        doisirmaos.depositar(0);
                        break;

                    case 2:
                        doisirmaos.sacar(0);
                        break;

                    case 3:
                        System.out.println("Saindo da conta...");
                        conta = false;
                        break;


                }


            }
        }

        if (agencinumero.replace(" ","").equalsIgnoreCase("sair")){
            System.out.println("Saindo do Banco...");
            ini = false;

        }


    }
    }
}
