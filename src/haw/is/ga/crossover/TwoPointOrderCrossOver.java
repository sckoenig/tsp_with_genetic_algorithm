package haw.is.ga.crossover;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Implements the Order Crossover with two cutting points.
 */
public class TwoPointOrderCrossOver implements CrossOver {

    private final Random random;

    public TwoPointOrderCrossOver() {
        this.random = new Random();
    }

    @Override
    public Chromosome cross(Chromosome parent1, Chromosome parent2) {

        List<Gene> genesParent1 = parent1.getGenes();
        List<Gene> genesParent2 = parent2.getGenes();
        int geneCount = genesParent1.size();

        Gene[] child = new Gene[geneCount];

        /* random cutting points */
        int rGeneStart = random.nextInt(geneCount - 1);
        int rGeneEnd = random.nextInt(rGeneStart + 1, geneCount);

        /* Child gets recombinationGene from parent 2, e.g. child: _ _ _ 7 2 3 _*/
        List<Gene> recombinationGene = genesParent2.subList(rGeneStart, rGeneEnd + 1); // end exclusive
        for (int j = rGeneStart; j <= rGeneEnd; j++) { //child gets recombinationGene
            child[j] = genesParent2.get(j);
        }

        /* Child gets remaining gene from parent 1, starting at the end index, e.g. _ _ _ 7 2 3 1
         * to preserve the parent's order of nodes */
        int indexChild = rGeneEnd == geneCount - 1 ? 0 : rGeneEnd + 1;
        int indexParent = rGeneEnd == geneCount - 1 ? 0 : rGeneEnd + 1;
        while (indexChild < rGeneStart || indexChild > rGeneEnd) {

            Gene nodeFirstParent = genesParent1.get(indexParent);
            if (!recombinationGene.contains(nodeFirstParent)) {
                child[indexChild] = nodeFirstParent;
                indexChild = (indexChild + 1) % geneCount; //if gene count is reached, switch to 0
            }
            indexParent = (indexParent + 1) % geneCount;
        }

        return new Chromosome(new ArrayList<>(Arrays.stream(child).toList()));
    }

    @Override
    public String getType() {
        return "TWO POINT ORDER";
    }
}
