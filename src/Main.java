import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;


public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        boolean rodando = true;
        int resposta = 0;
        int respostal = 0;

        while (rodando){
            try {
                FileWriter gravar = new FileWriter("Contas.txt", true);

                System.out.println("\n" + "Gerenciador de treinos: ");

                System.out.println("\n" + "Login");

                System.out.println("\n" + "1- Login");
                System.out.println("2- Cadastrar");
                System.out.println("3- Sair");

                System.out.print("\n" + "Selecione uma opção: ");
                respostal = scanner.nextInt();

                if (respostal == 3){
                    rodando = false;
                    continue;
                }

                System.out.print("\n" + "Selecione uma opção: ");
                resposta = scanner.nextInt();

                if (resposta == 1) {

                }

                else if (resposta == 2) {

                } else{
                    System.out.println("\n" + "Insira uma opção valida!");

                    rodando = false;
                }
                gravar.close();

            }catch (IOException e){
                System.out.println("ERRO");
            }



        }
        scanner.close();
    }
}