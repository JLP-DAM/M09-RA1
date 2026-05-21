import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Part3_Pipe {
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("=== Fitxers .java trobats ===");

        ProcessBuilder llistarFitxersProcessBuilder = new ProcessBuilder(SO.llistaFitxers());
        llistarFitxersProcessBuilder.redirectErrorStream(true);
        llistarFitxersProcessBuilder.directory(new File("./01-Multiproces/src"));

        ProcessBuilder filtrarProcessBuilder = new ProcessBuilder(SO.filtrar(".java"));
        filtrarProcessBuilder.redirectErrorStream(true);

        Process[] processos = {llistarFitxersProcessBuilder.start(), filtrarProcessBuilder.start()};

        InputStream inputStream = processos[0].getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(processos[1].getOutputStream(), StandardCharsets.UTF_8), true);

        String line;
        while ((line = bufferedReader.readLine()) != null) {
            printWriter.println(line);
        }

        processos[0].waitFor();

        printWriter.close();
        bufferedReader.close();

        inputStream = processos[1].getInputStream();
        inputStreamReader = new InputStreamReader(inputStream);
        bufferedReader = new BufferedReader(inputStreamReader);

        bufferedReader.lines().forEach(System.out::println);

        processos[1].waitFor();

        bufferedReader.close();

        System.out.println();
        System.out.println("Pipeline completat.");
    }
}