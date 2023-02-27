package haw.is.ga;

import haw.is.data.DataLogger;
import haw.is.data.Logger;
import haw.is.ga.crossover.CrossOver;
import haw.is.ga.mutation.Mutation;
import haw.is.ga.refinement.LocalSearch;
import haw.is.ga.startpopulation.PopulationBuilder;
import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;
import haw.is.ga.selection.Selection;
import haw.is.data.TSPData;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Implements a generic algorithm with iteration number as stopping condition.
 */
public class GeneticAlgorithm {

    private Logger logger;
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
    private final LocalSearch localSearch;
    private final double crossOverRate;
    private final double mutationRate;

    public GeneticAlgorithm(Logger logger, TSPData data, PopulationBuilder builder, Selection selection, CrossOver crossOver, Mutation mutation, LocalSearch localSearch, double crossOverRate,
                            double mutationRate, int iterationCount, int populationSize, int elitistCount) {
        this.logger = logger;
        this.data = data;
        this.builder = builder;
        this.selection = selection;
        this.crossOver = crossOver;
        this.mutation = mutation;
        this.localSearch = localSearch;
        this.crossOverRate = crossOverRate;
        this.mutationRate = mutationRate;
        this.iterations = iterationCount;
        this.populationSize = populationSize;
        this.elitistCount = elitistCount;
        this.elites = new ArrayList<>();
    }

    /**
     * Runs the genetic algorithm and calculates the best chromosome.
     * @return best chromosome
     */
    public Chromosome run() {
        this.population = builder.build(data, populationSize);
        logger.logChromosome(population.getNBest(1).get(0), "START", populationSize);

        for (int i = 0; i < iterations; i++) {
            currentIteration = i;
            elites = population.getNBest(elitistCount);

            logger.logGeneration(i, population.getAverageCost(), elites.get(0).getCost(), populationSize);

            localSearch.optimize(population.getChromosomes());
            population.setNewGeneration(breedNextGeneration());
        }
        logger.logChromosome(population.getNBest(1).get(0), "END", populationSize);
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
            child = new Chromosome(new ArrayList<>(parent1.getGenes()));
        }

        if (doMutation){
            mutation.mutate(child);
        }

        return child;
    }

    public void setLogger(Logger logger){
        this.logger = logger;
    }

}
