package haw.is.ga.crossover;

import haw.is.data.Operator;
import haw.is.ga.tsprepresentation.Chromosome;

/**
 * Represents the crossover operator in a genetic algorithm.
 */
public interface CrossOver extends Operator {

    Chromosome cross(Chromosome parent1, Chromosome parent2);


}
