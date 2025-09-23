import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ConsultorApi {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        // fazendo contador de apis
        int contadorApi = 0;
        int contadorCep = 0;
        int contadorDdd = 0;
        int contadorFato = 0;

        // arrayList para consulta de historico das 5 ultimas

        List<String> historico = new ArrayList();

        while (opcao != 0) {
            System.out.println("===== MENU ESCOLHA =====");
            System.out.println(" 1- API Buscar CEP ");
            System.out.println(" 2- API Buscar DDD ");
            System.out.println(" 3- API Fatos Gatinhos");
            System.out.println(" 4- Consultar Todas");
            System.out.println(" 5- Contador de APIs");
            System.out.println(" 6- Histórico");
            System.out.println(" 7- Consulta Surpresa!");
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
                    contadorApi++;
                    contadorCep++;

                    historico.add("Consulta CEP: " + cep);

                    break;

                case 2:
                    scan.nextLine();

                    System.out.println("Digite o DDD");
                    String ddd = scan.nextLine();

                    BuscarDDD buscarDdd = new BuscarDDD();
                    buscarDdd.buscarDDD(ddd);
                    contadorApi++;
                    contadorDdd++;

                    historico.add("Consulta DDD: " + ddd);

                    break;

                case 3:

                    scan.nextLine();
                    FatoGato gatinhos = new FatoGato();
                    gatinhos.buscarFato();
                    contadorApi++;
                    contadorFato++;
                    historico.add("Fatos Gatinhos: " + gatinhos);

                    break;

                case 4:

                    scan.nextLine();

                    consultarTodas();

                    contadorCep++;
                    contadorDdd++;
                    contadorFato++;
                    contadorApi += 3;

                    System.out.println("=======================");

                    break;

                case 5:
                    System.out.println("==================================");
                    System.out.println("API CEP foi consultada: " + contadorCep + " vez");
                    System.out.println("API DDD foi consultada: " + contadorDdd + " Vez");
                    System.out.println("API Gatinhos foi consultada: " + contadorFato + " vez");
                    System.out.println("Total Consultas: " + contadorApi);

                    break;
                case 6:

                    System.out.println("==========================================");
                    System.out.println("====== Histórico de Consultas (Ultimas 5) =======");
                    System.out.println(" ");

                    if (historico.isEmpty()) {
                        System.out.println("Historico Vazio!");
                    }

                    int inicio = Math.max(0, historico.size() - 5);
                    for (int i = inicio; i < historico.size(); i++) {
                        System.out.println(" Consultas: " + historico.get(i));
                    }
                    System.out.println(" ");
                    System.out.println("===========================");

                    break;

                case 7:

                    System.out.println("==== Api Surpresa ======");

                    int escolha = random.nextInt(3);
                    Scanner scanR = new Scanner(System.in);

                    switch (escolha) {
                        case 1:

                        BuscarCepConsumer cepRandom = new BuscarCepConsumer();
                        cepRandom.buscarCep(cep);

                            break;
                        case 2:

                            break;
                        case 3:

                            break;
                        default:
                            throw new AssertionError();
                    }

                    break;

                case 0:

                    System.out.println("Programa Encerrado...");
                    break;

                default:

                    System.out.println("Opção Invalida!!");
            }

        }

        scan.close();

    }

    public static void consultarTodas() {

        BuscarCepConsumer buscar1 = new BuscarCepConsumer();
        buscar1.buscarCep("89136000");

        BuscarDDD buscarDdd1 = new BuscarDDD();
        buscarDdd1.buscarDDD("47");

        FatoGato gatinhos1 = new FatoGato();
        gatinhos1.buscarFato();

    }
}