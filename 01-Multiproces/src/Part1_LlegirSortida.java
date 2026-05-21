import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Part1_LlegirSortida {
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("=== Contingut del directori ===");

        ProcessBuilder processBuilder = new ProcessBuilder(SO.llistaFitxers());
        processBuilder.redirectErrorStream(true);
        processBuilder.directory(new File("./01-Multiproces/src"));
        Process process = processBuilder.start();

        InputStream inputStream = process.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        String line;
        while ((line = bufferedReader.readLine()) != null) {
            System.out.println(line);
        }

        int exitCode = process.waitFor();

        System.out.println();
        System.out.println("El procés ha acabat amb codi:" + exitCode);
    }
}