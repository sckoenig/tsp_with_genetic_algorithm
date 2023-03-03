package haw.is.data;

import haw.is.ga.tsprepresentation.Chromosome;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Logger for writing generational und path data to file.
 */
public class DataLogger implements Logger {

    private final String builder;
    private final String selection;
    private final String crossOver;
    private final String mutation;
    private final String localSearch;
    private final TSPData data;
    private final TSPDataParser parser;

    public DataLogger(String builder, String selection, String crossOver, String mutation, String localSearch, TSPData data, TSPDataParser parser) {
        this.builder = builder;
        this.selection = selection;
        this.crossOver = crossOver;
        this.mutation = mutation;
        this.localSearch = localSearch;
        this.data = data;
        this.parser = parser;
    }

    @Override
    public void logGeneration(int currentIteration, double averageFitness, double bestFitness, int populationSize){
        String path = String.format("results\\generations\\%s.%s.%s.%s.%s.%s.%s.txt", data.name(),
                builder, selection, crossOver, mutation, localSearch, populationSize);
        String log = String.format("%s %s %s %n", currentIteration, averageFitness, bestFitness);

        try (BufferedWriter file = new BufferedWriter(new FileWriter(path, true))) {
            file.append(log);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void logChromosome(Chromosome chromosome, String description, int populationSize){
        String path = String.format("results\\routes\\%s.%s.%s.%s.%s.%s.%s.%stxt", data.name(), builder, selection, crossOver, mutation, localSearch, populationSize, description);
        parser.writeTSPPathToFile(data, chromosome, path);
    }




}
