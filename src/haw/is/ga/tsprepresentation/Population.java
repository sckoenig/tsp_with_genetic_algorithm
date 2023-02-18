package haw.is.ga.tsprepresentation;

import java.util.*;

/**
 * Represents a group of chromosomes.
 */
public class Population {

    private final int populationSize;
    private List<Chromosome> chromosomes;
    private double totalFitness;
    private Random random;

    public Population(List<Chromosome> chromosomes){
        this.chromosomes = chromosomes;
        this.populationSize = chromosomes.size();
        this.random = new Random();
    }

    /**
     * Returns the n best chromosomes of this population.
     * @param n number of chromosomes to return
     * @return n best chromosomes
     */
    public List<Chromosome> getNBest(int n){
        chromosomes.sort(Comparator.comparingLong(Chromosome::getCost));
        return chromosomes.subList(0, n);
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
