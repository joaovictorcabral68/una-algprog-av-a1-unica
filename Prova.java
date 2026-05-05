import java.util.Scanner;

public class Prova{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        //Nome do profissional
     System.out.println("-------- Nome do Profissional ------- \n");
        System.out.print("Insira seu nome:");
        String nome = sc.nextLine();
        
        //Cargo ocupado
        System.out.println("\n -------- Cargo ocupado ------- \n");
        System.out.print("\nQual o seu cargo ocupado na empresa?:\nCientista \nEngenheiro \nZelador\nou \nAdministrativo\nInsira o cargo:");
        String cargo = sc.nextLine();

        //Nivel de acesso e mensagem de erro para acesso.

        System.out.println("\n -------- Nivel de acesso ------- \n");
        System.out.print("Nivel de acesso (1 à 10)\nInsira seu número de acesso:");
        int acesso = sc.nextInt();
        if(acesso >=1 && acesso <=10){

        //Nivel de Sigilo

        System.out.println("\n-------- Nivel de Sigilo -------\n");
        System.out.println("Qual àrea você deseja acessar?");
        int sigilo = sc.nextInt();
        
         if(acesso >= sigilo){
         System.out.println( nome + "(" + cargo + ")" + "-" + "Acesso permitido " + "Nível de autoridade:" + acesso);
        }else{
        System.out.println ( nome + "(" + cargo + ")" + "-" + "Acesso Negado \nALERTA: Tentativa de acesso indevida detectada!");
        }
      
        
        
    }else{
            System.out.println("Nível de acesso invalido");
        }



    











        sc.close();


      
    }
}