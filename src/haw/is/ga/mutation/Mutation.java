package haw.is.ga.mutation;

import haw.is.data.Operator;
import haw.is.ga.tsprepresentation.Chromosome;

/**
 * Represents the mutation operator in a genetic algorithm.
 */
public interface Mutation extends Operator {

    /**
     * Mutates a chromosome inplace.
     * @param chromosome the chromosome to mutate
     */
    void mutate(Chromosome chromosome);

}
