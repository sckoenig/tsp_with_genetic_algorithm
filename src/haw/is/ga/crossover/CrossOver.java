package haw.is.ga.crossover;

import haw.is.ga.tsprepresentation.Chromosome;

public interface
CrossOver {

    Chromosome cross(Chromosome parent1, Chromosome parent2);

    String getType();

}
