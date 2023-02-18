package haw.is.ga;

import haw.is.tsp.TSPData;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Population {

    public static Population createRandom(TSPData data, int populationSize){
        return null;
    }

    public static Population createFromMMoreIndividuals(TSPData data, int populationSize, int m){
        return null;
    }

    public static Population createLocallyOptimized(TSPData data, int populationSize){
        return null;
    }

    public static Population createFromChromosomes(List<Chromosome> chromosomes){
        return new Population(chromosomes);
    }

    private int populationSize;
    private List<Chromosome> chromosomes;
    private double totalFitness;
    private Random random;

    private Population() {
        this.chromosomes = new ArrayList<>();
    }

    private Population(List<Chromosome> chromosomes){
        this.chromosomes = chromosomes;
        this.populationSize = chromosomes.size();
        this.random = new Random();
    }

    public List<Chromosome> getNBest(int n){
        return new ArrayList<>();
    }

    public double getAverageFitness(){
        return 0.0;
    }

    public void setNewGeneration(List<Chromosome> nextGeneration){
        this.chromosomes = nextGeneration;
    }


    public Chromosome getRandomChromosome() {
        return chromosomes.get(random.nextInt(populationSize));
    }
}
