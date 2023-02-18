package haw.is.ga.crossover;

import haw.is.ga.Chromosome;

public interface
CrossOver {

    Chromosome cross(Chromosome parent1, Chromosome parent2);

}
