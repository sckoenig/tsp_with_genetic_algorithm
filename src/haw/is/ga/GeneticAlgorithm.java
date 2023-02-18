package haw.is.ga;

import haw.is.ga.crossover.CrossOver;
import haw.is.ga.mutation.Mutation;
import haw.is.ga.selection.Selection;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Implements a generic algorithm with iteration number as stopping condition.
 */
public class GeneticAlgorithm {

    private final boolean logging;
    private final Random random;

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

    public GeneticAlgorithm(boolean logging, Selection selection, CrossOver crossOver, Mutation mutation, double crossOverRate,
                            double mutationRate, Population startPopulation, int iterationCount, int populationSize, int elitistCount) {
        this.logging = logging;
        this.selection = selection;
        this.crossOver = crossOver;
        this.mutation = mutation;
        this.crossOverRate = crossOverRate;
        this.mutationRate = mutationRate;
        this.population = startPopulation;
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

        for (int i = 0; i < iterations; i++) {
            currentIteration = i;
            elites = population.getNBest(elitistCount);

            if (logging) log();

            population.setNewGeneration(breedNextGeneration());
        }

        return elites.get(0);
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

    private void log() {
        double averageFitness = population.getAverageFitness();
        double bestFitness = elites.get(0).getFitness();
        System.out.printf("%s %s %s %n", currentIteration, averageFitness, bestFitness);
    }


}
