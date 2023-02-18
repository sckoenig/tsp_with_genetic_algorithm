package haw.is.ga.mutation;

import haw.is.ga.Chromosome;

public interface Mutation {

    /**
     * Inplace mutation of a chromosome.
     */
    void mutate(Chromosome chromosome);

}
