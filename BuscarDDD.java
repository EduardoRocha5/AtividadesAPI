
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class BuscarDDD {
    public void buscarDDD(String ddd) {
        try {

            String sUrlTexto = "https://brasilapi.com.br/api/ddd/v1/" + ddd;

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
            ;

        } catch (Exception erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

    }

    private void extrairCampoJson(String json) {

        System.out.println("\nDados DDD");

        if (json.contains("\"state\":")) {
            String estado = extrairCampo(json, "state");
            System.out.println("Estado: " + estado);

            // nesse if pego todas as cidades do DDD (inicio e fim todas as cidades dentro
            // dos colchetes [])
            if (json.contains("\"cities\":[")) {
                int inicio = json.indexOf("\"cities\":[") + "\"cities\":[".length();
                int fim = json.indexOf("]", inicio);

                // bloco para pegar todas as cidades dentros dos colchetes
                String bloco = json.substring(inicio, fim);
                String cidadesJson = "[" + bloco + "]";

                System.out.println("Cidades: ");
                System.out.println(cidadesJson);

            }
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
