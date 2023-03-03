package haw.is.ga.refinement;

import haw.is.ga.mutation.Mutation;
import haw.is.ga.tsprepresentation.Chromosome;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements a stochastic hill climbing local search.
 */
public class HillClimbing implements LocalSearch {

    private final Mutation mutation;
    private final int steps;
    private final double propability;

    public HillClimbing(int steps, double propability, Mutation mutation) {
        this.steps = steps;
        this.mutation = mutation;
        this.propability = propability;
    }

    @Override
    public void optimize(Chromosome chromosome) {
        hillClimbing(chromosome);
    }

    @Override
    public void optimize(List<Chromosome> chromosomes) {
        for (Chromosome ch : chromosomes) {
            if (Math.random() < propability) optimize(ch);
        }
    }

    /**
     * Performs hill climbing.
     * @param chromosome chromosome to optimize by local search
     */
    private void hillClimbing(Chromosome chromosome) {

        Chromosome startChromosome = chromosome;
        Chromosome neighbor;

        for (int i = 0; i < steps; i++) {
            neighbor = getNeighbor(chromosome);
            if (neighbor.getFitness() > chromosome.getFitness()) {
                chromosome = neighbor;
            }
        }
        startChromosome.setGenes(chromosome.getGenes());
        startChromosome.calculatePathCost();
    }

    /**
     * Gets a neighbor for the chromosome by using a {@link Mutation} instance.
     * @param chromosome chromosome to optimize
     * @return a neighbor of the chromosome
     */
    private Chromosome getNeighbor(Chromosome chromosome) {
        Chromosome neighbor = new Chromosome(new ArrayList<>(chromosome.getGenes())); //don't change starting point in case neighbor is worse
        mutation.mutate(neighbor);
        return neighbor;
    }

    @Override
    public String getType() {
        return "HILL_CLIMBING"+mutation.getType();
    }
}
