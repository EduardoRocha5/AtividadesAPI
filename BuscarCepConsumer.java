
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class BuscarCepConsumer {

    public void buscarCep(String cep) {
        try {

            String sUrlTexto = "https://brasilapi.com.br/api/cep/v2/" + cep;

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

        System.out.println("\nDados Endereço");

        if (json.contains("\"cep\":")) {
            String cep = extrairCampo(json, "cep");
            System.out.println("CEP: " + cep);
        }
        if (json.contains("\"state\":")) {
            String estado = extrairCampo(json, "state");
            System.out.println("Estado: " + estado);
        }
        if (json.contains("\"city\":")) {
            String cidade = extrairCampo(json, "city");
            System.out.println("Cidade: " + cidade);
        }
        if (json.contains("\"street\":")) {
            String rua = extrairCampo(json, "street");
            System.out.println("Rua: " + rua);
        }
        if (json.contains("\"neighborhood\":")) {
            String bairro = extrairCampo(json, "neighborhood");
            System.out.println("Bairro: " + bairro);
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
