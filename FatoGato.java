
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class FatoGato {
    public void buscarFato() {

        try {

            

            String sUrlTexto = "https://meowfacts.herokuapp.com/?lang=por-br ";

            URL url = new URL(sUrlTexto);

            HttpURLConnection conexao = (HttpsURLConnection) url.openConnection();

            conexao.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));

            String sLinha;
            StringBuilder resposta = new StringBuilder();

            while ((sLinha = leitor.readLine()) != null) {
                resposta.append(sLinha);
            }

            leitor.close();

            String sJson = resposta.toString();

            extrairCampoJson(sJson);
            

        } catch (Exception erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

    }

    private void extrairCampoJson(String json) {

        System.out.println("\nFatos Gatinhos!");

        if (json.contains("\"data\":[")) {

            int inicio = json.indexOf("\"data\":[") + "\"data\":[".length();
            int fim = json.indexOf("]", inicio);
            String bloco = json.substring(inicio, fim);

            String cidadesJson = bloco;

            System.out.println("Fatos: " + cidadesJson);

        }

    }

    private String extrairCampo(String json, String campo) {
        String buscar = "\"" + campo + "\":\"";

        int iInicio = json.indexOf(buscar);

        if (iInicio == -1) {
            return "Errou! Não Existe!";
        }

        iInicio = iInicio + buscar.length();

        int iFim = json.indexOf("\"", iInicio);

        return json.substring(iInicio, iFim);

    }

}
