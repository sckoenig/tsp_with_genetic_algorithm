package haw.is.ga.refinement;

import haw.is.ga.mutation.TwoOptMutation;
import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;

import java.util.Collections;
import java.util.List;

public class TwoOptSearch implements LocalSearch {
    @Override
    public String getType() {
        return "TWO_OPT";
    }

    private double propability;

    public TwoOptSearch(double propability){
        this.propability = propability;
    }

    @Override
    public void optimize(Chromosome chromosome) {
        int geneCount = chromosome.getGenes().size();
        for (int i = 0; i < geneCount - 3; i++) {
            for (int j = i + 1; j < geneCount - 1; j++) {
                if (isCrossing(chromosome.getGenes(), i, j)) {
                    twoOptSwap(chromosome, i, j);
                }
            }
            chromosome.calculatePathCost();
        }
    }

    public void optimize(List<Chromosome> chromosomes) {
        for (Chromosome ch : chromosomes) {
            if (Math.random() < propability) optimize(ch);
        }
    }


    private boolean isCrossing(List<Gene> genes, int i, int edge2) {
        /* edge1: A -> B, edge2: C -> D; */
        Gene a = genes.get(i);
        Gene b = genes.get(i + 1);
        Gene c = genes.get(edge2);
        Gene d = genes.get(edge2 + 1);

        long distanceAB = a.eucDistance(b); //old edge1
        long distanceCD = c.eucDistance(d); //old egde2
        long distanceAC = a.eucDistance(c); //possibly new edge1
        long distanceBD = b.eucDistance(d); //possibly new edge2

        return ((distanceAB + distanceCD) > (distanceAC + distanceBD));
    }

    private void twoOptSwap(Chromosome chromosome, int edgeStart1, int edgeStart2) {
        Collections.reverse(chromosome.getGenes().subList(edgeStart1 + 1, edgeStart2 + 1));
    }

}
