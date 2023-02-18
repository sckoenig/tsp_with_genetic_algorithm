package haw.is.tsp;

import haw.is.ga.Chromosome;
import haw.is.ga.Gene;

import java.io.*;

/**
 * Reads and writes Files in the TSPLIB format, which consists of a specification part and a data part.
 */
public class TSPDataParser {

    public static void main(String[] args) throws IOException {
        //test
        TSPDataParser pars = new TSPDataParser();
        TSPData set = pars.readTSPDataFromFile("kz9976.haw.is.tsp");
        Chromosome path = pars.getPathFromFile("kz9976.tour.txt", set);
        pars.writeTSPPathToFile(set, path,0);
        System.out.println(set);

        System.out.println("original path: " + path.getCost());
        Chromosome testPath = new Chromosome(path.getGenes());
        System.out.println("set path: " + testPath.getCost());
    }

    /**
     * Reads a file in the TSPLIB format und creates a {@link TSPData}.
     *
     * @param fileName name of the file from resources.
     * @return a data set containing the file's TSP data.
     * @throws IOException on I/O problems.
     */
    public TSPData readTSPDataFromFile(String fileName) throws IOException {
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
        Gene[] cities = new Gene[dimension];
        int index = 0;

        /* Read Data */
        line = reader.readLine();
        while (line != null) {
            if (line.equals("EOF")) break;

            String[] splitted = line.split(" "); // data format: "label float float"
            Gene node = new Gene(Integer.parseInt(splitted[0]), Double.parseDouble(splitted[1]), Double.parseDouble(splitted[2]));
            cities[index] = node;
            index++;
            line = reader.readLine();
        }

        return new TSPData(name, dimension, cities);
    }

    /**
     * Writes solution paths to file in TSPLIB format.
     *
     * @param set  TSP data set loaded from a .haw.is.tsp file.
     * @param path a path of CityNodes.
     */
    public void writeTSPPathToFile(TSPData set, Chromosome path, int n) throws IOException {
        try (BufferedWriter file = new BufferedWriter(new FileWriter("ISP2\\results\\" + n + set.name() + ".tour"))) {
            file.write("NAME: " + set.name() + ".tour");
            file.newLine();
            file.write("COMMENT: Length = " + path.getCost());
            file.newLine();
            file.write("TYPE: TOUR");
            file.newLine();
            file.write("DIMENSION: " + path.getGenes().size());
            file.newLine();
            file.write("TOUR_SECTION");
            file.newLine();
            for (int i = 0; i < path.getGenes().size(); i++) {
                file.write(String.valueOf(path.getGenes().get(i).name()));
                file.newLine();
            }
            file.write("-1");
            file.newLine();
            //file.write("EOF");
        }
    }

    /**
     * Loads a file form resource root into InputStream.
     *
     * @param filename file's name
     * @return InputStream of file
     */
    private InputStream getFileFromResources(String filename) {
        return getClass().getClassLoader().getResourceAsStream(filename);
    }

    /**
     * Creates a {@link Chromosome} from a .tour file.
     *
     * @param fileName file's name
     * @param dataSet  TSP data loaded from a .haw.is.tsp file
     * @return a haw.is.tsp.Path of Nodes
     * @throws IOException on I/O errors
     */
    public Chromosome getPathFromFile(String fileName, TSPData dataSet) throws IOException {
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
            path.addNode(dataSet.getNodeById(id));
            line = reader.readLine();
        }

        return path;
    }


}
