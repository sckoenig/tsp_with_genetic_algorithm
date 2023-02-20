package haw.is.tspdata;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes Files in the TSPLIB format, which consists of a specification part and a data part.
 */
public class TSPDataParser {

    /**
     * Reads a file in the TSPLIB format und creates a {@link TSPData}.
     *
     * @param fileName name of the file from resources.
     * @return a data set containing the file's TSP data.
     * @throws IOException on I/O problems.
     */
    public static TSPData readTSPDataFromFile(String fileName) throws IOException {
        InputStream in = getFileFromResources(fileName);

        String name = "";
        int dimension = 0;

        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        String line = reader.readLine();

        /* Read Specification */
        while (line != null) {
            if (line.contains("NAME")) name = line.replace(" ", "").replace("NAME:", "");
            if (line.contains("DIMENSION"))
                dimension = Integer.parseInt(line.replace(" ", "").replace("DIMENSION:", ""));
            if (line.contains("NODE")) break; // data section begins
            line = reader.readLine();
        }
        List<Gene> citiesList = new ArrayList<>();

        /* Read Data */
        line = reader.readLine();
        while (line != null) {
            if (line.equals("EOF")) break;

            String[] splitted = line.split(" "); // data format: "label float float"
            Gene node = new Gene(Integer.parseInt(splitted[0]), Double.parseDouble(splitted[1]), Double.parseDouble(splitted[2]));
            citiesList.add(node);
            line = reader.readLine();
        }

        return new TSPData(name, dimension, citiesList);
    }

    /**
     * Writes solution paths to file in TSPLIB format.
     *
     * @param set  TSP data set loaded from a .haw.is.tsp file.
     * @param route a path of CityNodes.
     */
    public static void writeTSPPathToFile(TSPData set, Chromosome route, String path) {
        try (BufferedWriter file = new BufferedWriter(new FileWriter(path))) {
            file.write("NAME: " + set.name() + ".tour");
            file.newLine();
            file.write("COMMENT: Length = " + route.getCost());
            file.newLine();
            file.write("TYPE: TOUR");
            file.newLine();
            file.write("DIMENSION: " + route.getGenes().size());
            file.newLine();
            file.write("TOUR_SECTION");
            file.newLine();
            for (int i = 0; i < route.getGenes().size(); i++) {
                file.write(String.valueOf(route.getGenes().get(i).name()));
                file.newLine();
            }
            file.write("-1");
            file.newLine();
            //file.write("EOF");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads a file form resource root into InputStream.
     *
     * @param filename file's name
     * @return InputStream of file
     */
    private static InputStream getFileFromResources(String filename) {
        return TSPDataParser.class.getClassLoader().getResourceAsStream(filename);
    }

    /**
     * Creates a {@link Chromosome} from a .tour file.
     *
     * @param fileName file's name
     * @param dataSet  TSP data loaded from a .haw.is.tsp file
     * @return a haw.is.tsp.Path of Nodes
     * @throws IOException on I/O errors
     */
    public static Chromosome getPathFromFile(String fileName, TSPData dataSet) throws IOException {
        InputStream in = getFileFromResources(fileName);
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        String line = reader.readLine();

        /* Read Specification */
        while (line != null) {
            if (line.contains("TOUR_SECTION")) break; // data section begins
            line = reader.readLine();
        }

        /* Read Data */
        line = reader.readLine();
        Chromosome path = new Chromosome();
        while (!line.equals("-1")) {
            int id = Integer.parseInt(line);
            path.addGene(dataSet.getNodeById(id));
            line = reader.readLine();
        }

        return path;
    }


}
