package haw.is.ga.refinement;

import haw.is.data.Operator;
import haw.is.ga.tsprepresentation.Chromosome;

import java.util.List;

public interface LocalSearch extends Operator {

    /**
     * Optimizes the given chromosome by local search.
     * @param chromosome chromosome to optimize
     */
    void optimize(Chromosome chromosome);

    /**
     * Optimizes the given chromosomes by local search.
     * @param chromosome chromosome to optimize
     */
    void optimize(List<Chromosome> chromosomes);


}
