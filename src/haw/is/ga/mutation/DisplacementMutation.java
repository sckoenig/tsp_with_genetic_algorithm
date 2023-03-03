package haw.is.ga.mutation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Implements a displacement mutation, that removes a random range of genes and inserts it
 * at a random index.
 */
public class DisplacementMutation implements Mutation {

    private final Random random;

    public DisplacementMutation() {
        this.random = new Random();
    }

    @Override
    public void mutate(Chromosome chromosome) {
        int geneCount = chromosome.getGenes().size();
        int firstIndex = random.nextInt(geneCount - 1);
        int secondIndex = random.nextInt(firstIndex + 1, geneCount);
        int placementIndex = random.nextInt(0, geneCount - (secondIndex - firstIndex));

        List<Gene> displ = new ArrayList<>(chromosome.getGenes().subList(firstIndex, secondIndex));
        chromosome.getGenes().removeAll(displ);
        chromosome.getGenes().addAll(placementIndex, displ);

        chromosome.calculatePathCost();
    }

    @Override
    public String getType() {
        return "DISPLACEMENT";
    }
}
