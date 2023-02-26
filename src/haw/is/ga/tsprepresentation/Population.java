package haw.is.ga.tsprepresentation;

import java.util.*;

/**
 * Represents a group of chromosomes.
 */
public class Population {

    private final int populationSize;
    private List<Chromosome> chromosomes;
    private double averageCost;
    private final Random random;

    public Population(List<Chromosome> chromosomes){
        this.chromosomes = chromosomes;
        this.populationSize = chromosomes.size();
        this.random = new Random();
        calculateAverageCost();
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

    public List<Chromosome> getChromosomes(){
        return this.chromosomes;
    }

    public double getAverageCost(){
        return averageCost;
    }

    public void setNewGeneration(List<Chromosome> nextGeneration){
        this.chromosomes = nextGeneration;
        calculateAverageCost();
    }

    private void calculateAverageCost(){
        long totalCost = chromosomes.stream().mapToLong(Chromosome::getCost).sum();
        this.averageCost = totalCost / (double) populationSize;
    }

    public Chromosome getRandomChromosome() {
        return chromosomes.get(random.nextInt(populationSize));
    }
}
