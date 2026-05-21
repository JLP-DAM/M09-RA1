import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Part2_EntradaSortida {
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        ProcessBuilder processBuilder = new ProcessBuilder(SO.ordenar());
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();

        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8), true);

        String[] fruites = {"plàtan", "poma", "albergínia", "cireres", "maduixa"};

        System.out.println("Enviem el procés 'sort':");
        for (String fruita: fruites) {
            System.out.println("  -> " + fruita);
        }

        for (String fruita: fruites) {
            printWriter.println("  <- " + fruita);
        }
        printWriter.close();

        InputStream inputStream = process.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        System.out.println("Resposta del procés 'sort' (ordenat):");
        bufferedReader.lines().forEach(System.out::println);

        int exitCode = process.waitFor();

        System.out.println();
        System.out.println("Codi de retorn: " + exitCode);
    }
}
