package haw.is.ga.mutation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;

import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Implements a local search mutation that uses the 2-opt edge replacement.
 */
public class TwoOptMutation implements Mutation {

    private final Random random = new Random();

    @Override
    public String getType() {
        return "2_OPT";
    }

    @Override
    public void mutate(Chromosome chromosome) {

        int geneCount = chromosome.getGenes().size();
        for (int i = 0; i < geneCount-3; i++) {
            int edge2 = random.nextInt(i+2, geneCount-1); //edge1 = i,i+1, edge two at least with one node in between (+1)
            if (isCrossing(chromosome.getGenes(), i, edge2)){
                twoOptSwap(chromosome, i, edge2);
                break;
            }
        }
        chromosome.calculatePathCost();
    }

    /**
     * Checks whether two edges can be replaced by a better one.
     * @param genes list of genes
     * @param edge1 start of first edge
     * @param edge2 start of second edge
     * @return true if the edges should be replaced, false otherwise
     */
    private boolean isCrossing(List<Gene> genes, int edge1, int edge2) {
        /* edge1: A -> B, edge2: C -> D; */
        Gene a = genes.get(edge1);
        Gene b = genes.get(edge1+1);
        Gene c = genes.get(edge2);
        Gene d = genes.get(edge2+1);

        long distanceAB = a.eucDistance(b); //old edge1
        long distanceCD = c.eucDistance(d); //old egde2
        long distanceAC = a.eucDistance(c); //possibly new edge1
        long distanceBD = b.eucDistance(d); //possibly new edge2

        return ((distanceAB + distanceCD) > (distanceAC + distanceBD));
    }

    /**
     * Performs the swap for the edge replacement by reversing the genes between the edges.
     * @param chromosome chromosome to optimize
     * @param edgeStart1 start of first edge
     * @param edgeStart2 start of second edge
     */
    private void twoOptSwap(Chromosome chromosome, int edgeStart1, int edgeStart2){
        Collections.reverse(chromosome.getGenes().subList(edgeStart1+1, edgeStart2+1));
    }
}
