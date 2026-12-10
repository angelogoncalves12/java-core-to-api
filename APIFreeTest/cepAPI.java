package APIFreeTest;

import java.net.URI;
import java.util.Scanner;


public class cepAPI {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Digite seu CEP (8 NÚMEROS, SEM VÍRGULA): ");
        String cep = sc.nextLine();

        try {
            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            Scanner leitor = new Scanner(URI.create(url).toURL().openStream(), "UTF-8");
            String json = leitor.useDelimiter("\\A").next();
            leitor.close();
            System.out.println(json);
        } catch (Exception e) {
            System.out.println("Deu erro: " + e);
        }
        sc.close();
    }
}


