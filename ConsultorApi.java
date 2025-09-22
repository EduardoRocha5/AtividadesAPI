import java.util.Scanner;

public class ConsultorApi {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        // fazendo array para historico de consultas

    

        while (opcao != 0) {

            
            System.out.println("===== MENU ESCOLHA =====");
            System.out.println(" 1- API Buscar CEP ");
            System.out.println(" 2- API Buscar DDD ");
            System.out.println(" 3- API Fatos Gatinhos");
            System.out.println(" 4- Consultar Todas");
            System.out.println(" 0- Sair");

            System.out.println("========================");
            System.out.println("Digite uma opção: ");

            opcao = scan.nextInt();

            switch (opcao) {
                case 1:

                    scan.nextLine();

                    System.out.print("Digite um CEP: ");
                    String cep = scan.nextLine();

                    BuscarCepConsumer buscar = new BuscarCepConsumer();
                    buscar.buscarCep(cep);
                    break;

                case 2:
                    scan.nextLine();

                    System.out.println("Digite o DDD");
                    String ddd = scan.nextLine();

                    BuscarDDD buscarDdd = new BuscarDDD();
                    buscarDdd.buscarDDD(ddd);

                    break;

                case 3:
                    scan.nextLine();
                    FatoGato gatinhos = new FatoGato();
                    gatinhos.buscarFato();

                    break;

                case 4:

                    scan.nextLine();

                    System.out.println("============================= ");
                    System.out.print("Digite um CEP: ");
                    String cep1 = scan.nextLine();
                    BuscarCepConsumer buscar1 = new BuscarCepConsumer();
                    buscar1.buscarCep(cep1);

                    System.out.println("============================");
                    System.out.println("Digite o DDD");
                    String ddd1 = scan.nextLine();
                    BuscarDDD buscarDdd1 = new BuscarDDD();
                    buscarDdd1.buscarDDD(ddd1);

                    System.out.println("============================== ");
                    System.out.println("Clique ENTER para aparecer um fato de gatos!");
                    scan.nextLine();
                    FatoGato gatinhos1 = new FatoGato();
                    gatinhos1.buscarFato();
                    System.out.println(" ==============================");

                    break ;

                case 0:
                    System.out.println("Programa Encerrado...");
                    break;
                default:

                    System.out.println("Opção Invalida!!");
            }

        }

        scan.close();

    }
}