import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nota = 0;
        int nota2 = 0;
        int opcao = 0;
        int media = 0;
        boolean cadastrarNota = true;


        while (cadastrarNota) {
            System.out.println("1. Adicionar nota | 2. Ver média | 3. Ver notas | 4. Sair");
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("Adicione a nota 1: ");
                    nota = sc.nextInt();
                    System.out.println("Adicione a nota 2: ");
                    nota2 = sc.nextInt();
                    if (nota >10 && nota <0){
                        System.out.println("Cadastro invalido, adicone notas validas! ");
                    } else if (nota2 >10 && nota2 <0) {
                        System.out.println("Cadastro invalido, adicone notas validas! ");
                    } else {
                        System.out.println("Notas cadastradas! ");
                    }
                    break;
                    //Caso opção for 2
                case 2:
                   media = (nota + nota2) / 2;
                    System.out.println("A média do aluno foi: " + media);
                    break;
                    //Caso opção for 3
                case 3:
                    System.out.println("Foram cadastradas as notas: " + nota +" e também á " + nota2);
                    break;
                case 4:
                    System.out.println("Até mais!");
                    cadastrarNota = false;
            }


        }
        sc.close();
    }

}