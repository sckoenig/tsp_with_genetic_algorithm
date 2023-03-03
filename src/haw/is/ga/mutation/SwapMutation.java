package haw.is.ga.mutation;

import haw.is.ga.tsprepresentation.Chromosome;

import java.util.Collections;
import java.util.Random;

/**
 * Implements a simple swap mutation that swaps two genes at random indices.
 */
public class SwapMutation implements Mutation {

    private final Random random;

    public SwapMutation() {
        this.random = new Random();
    }

    @Override
    public void mutate(Chromosome chromosome) {
        int geneCount = chromosome.getGenes().size();
        int firstIndex = random.nextInt(geneCount - 1);
        int secondIndex = random.nextInt(firstIndex + 1, geneCount);
        Collections.swap(chromosome.getGenes(), firstIndex, secondIndex);
        chromosome.calculatePathCost();
    }

    @Override
    public String getType() {
        return "SWAP";
    }
}
