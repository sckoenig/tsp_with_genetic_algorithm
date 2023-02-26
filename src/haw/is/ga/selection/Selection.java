package haw.is.ga.selection;

import haw.is.data.Operator;
import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;

/**
 * Represents the selection operator in a genetic algorithm.
 */
public interface Selection extends Operator {

    /**
     * Selects a parent from a population.
     * @param population population to select from
     * @return a parent chromosome
     */
    Chromosome selectParent(Population population);

}
