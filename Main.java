import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aluno [] a1 = new Aluno[4];
        for (int i = 0; i < a1.length; i++) {
            a1[i] = new Aluno();
        }
       /*  a1.nome = "Felipe Dias";
        a1.curso= "Ciência da computação";
        a1.notas = new double[4];
        a1.sala = "205";
        a1.semestre = "8º semestre";
        a1.notas[0]=9.8;
        a1.notas[1]=10;
        a1.notas[2]=8;
        a1.notas[3]=9.5;
        a1.endereco = new Endereco();
        a1.endereco.rua = "Rua Cel. Joaquim Cavalcante";
        a1.endereco.cep = "53025010";
        a1.endereco.cidade="Olinda";
        a1.endereco.estado = "Pernambuco";
        a1.endereco.bairro="Varadouro";
        a1.apresentar();
            */

        
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < a1.length; i++) {
            System.out.println("Qual o nome do "+(i+1)+" aluno?");
            a1[i].nome = sc.nextLine();
            System.out.println("Qual o curso ?");
            a1[i].curso = sc.nextLine();
            System.out.println("Qual a sala?");
            a1[i].sala = sc.nextLine();
            System.out.println("Qual o semestre?");
            a1[i].semestre= sc.nextLine();
            a1[i].notas = new double [4];
            for (int j = 0; j < a1[i].notas.length; j++) {
                System.out.println("Qual a "+ (j+1)+"º nota?");
                a1[i].notas[j]=sc.nextInt();
            }
            sc.nextLine();
            a1[i].endereco =  new Endereco();
            System.out.println("Qual a rua?");
            a1[i].endereco.rua = sc.nextLine();
            System.out.println("Qual o cep?");
            a1[i].endereco.cep = sc.nextLine();
            System.out.println("Qual o bairro?");
            a1[i].endereco.bairro = sc.nextLine();
            System.out.println("Qual a cidade?");
            a1[i].endereco.cidade = sc.nextLine();
            System.out.println("Qual o estado?");
            a1[i].endereco.estado = sc.nextLine();

            System.out.println((i+1)+"º estudante cadastrado!");
        }
        
        for (int i = 0; i < a1.length; i++) {
            a1[i].apresentar();
        }
    }
}
