package haw.is.ga;

import haw.is.ga.crossover.CrossOver;
import haw.is.ga.mutation.Mutation;
import haw.is.ga.startpopulation.PopulationBuilder;
import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;
import haw.is.ga.selection.Selection;
import haw.is.tspdata.TSPData;
import haw.is.tspdata.TSPDataParser;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Implements a generic algorithm with iteration number as stopping condition.
 */
public class GeneticAlgorithm {

    private final Random random;
    private final TSPData data;
    private final PopulationBuilder builder;

    /* parameters */
    private Population population;
    private int currentIteration;
    private final int iterations;
    private final int populationSize;
    private final int elitistCount;
    private List<Chromosome> elites;


    /* genetic operators */
    private final Selection selection;
    private final CrossOver crossOver;
    private final Mutation mutation;
    private final double crossOverRate;
    private final double mutationRate;

    public GeneticAlgorithm(TSPData data, PopulationBuilder builder, Selection selection, CrossOver crossOver, Mutation mutation, double crossOverRate,
                            double mutationRate, int iterationCount, int populationSize, int elitistCount) {
        this.data = data;
        this.builder = builder;
        this.selection = selection;
        this.crossOver = crossOver;
        this.mutation = mutation;
        this.crossOverRate = crossOverRate;
        this.mutationRate = mutationRate;
        this.iterations = iterationCount;
        this.populationSize = populationSize;
        this.elitistCount = elitistCount;
        this.random = new Random();
        this.elites = new ArrayList<>();
    }

    /**
     * Runs the genetic algorithm and calculates the best chromosome.
     * @return best chromosome
     */
    public Chromosome run() {
        this.population = builder.build(data, populationSize);

        for (int i = 0; i < iterations; i++) {
            currentIteration = i;
            elites = population.getNBest(elitistCount);

            population.setNewGeneration(breedNextGeneration());
        }

        return elites.get(0);
    }

    public void runWithLogging(){

        String path = String.format("results\\generations\\%s.%s.%s.%s.%s.%s.%s.txt", data.name(), builder.getType(), selection.getType(), crossOver.getType(), mutation.getType(), populationSize, iterations);
        try (BufferedWriter file = new BufferedWriter(new FileWriter(path, false))) {
            file.append("");
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.population = builder.build(data, populationSize);
        logChromosome(population.getNBest(1).get(0), "START");
        for (int i = 0; i < iterations; i++) {
            currentIteration = i;
            elites = population.getNBest(elitistCount);

            logGeneration();

            population.setNewGeneration(breedNextGeneration());
        }
        logChromosome(population.getNBest(1).get(0), "END");
    }

    /**
     * Breeds the next generation by creating children.
     * @return list of child chromosomes and elites if there are any.
     */
    private List<Chromosome> breedNextGeneration() {

        List<Chromosome> children = new ArrayList<>();

        for (int i = 0; i < populationSize-elitistCount; i++) {
            children.add(breedChild());
        }
        children.addAll(elites);
        return children;
    }

    /**
     * Breeds a new child with selection, recombination and mutation.
     * @return child chromosome
     */
    private Chromosome breedChild(){

        Chromosome child;
        Chromosome parent1 = selection.selectParent(population);
        boolean doCross = Math.random() <= crossOverRate;
        boolean doMutation = Math.random() <= mutationRate;

        if (doCross) {
            Chromosome parent2 = selection.selectParent(population);
            child = crossOver.cross(parent1, parent2);
        } else {
            child = parent1;
        }

        if (doMutation){
            mutation.mutate(child);
        }

        return child;
    }

    private void logGeneration() {
        double averageFitness = population.getAverageFitness();
        double bestFitness = elites.get(0).getCost();
        String path = String.format("results\\generations\\%s.%s.%s.%s.%s.%s.%s.txt", data.name(), builder.getType(), selection.getType(), crossOver.getType(), mutation.getType(), populationSize, iterations);
        String log = String.format("%s %s %s %n", currentIteration, averageFitness, bestFitness);

        try (BufferedWriter file = new BufferedWriter(new FileWriter(path, true))) {
            file.append(log);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void logChromosome(Chromosome chromosome, String description){
        String path = String.format("results\\routes\\%s.%s.%s.%s.%s.%s.%s.%s.txt", data.name(), builder.getType(), selection.getType(), crossOver.getType(), mutation.getType(), populationSize, iterations, description);
        TSPDataParser.writeTSPPathToFile(data, chromosome, path);
    }

}
