package haw.is.ga.selection;

import haw.is.ga.Chromosome;
import haw.is.ga.Population;

public class TournamentSelection implements Selection {

    @Override
    public Chromosome selectParent(Population population) {

        Chromosome first = population.getRandomChromosome();
        Chromosome second = population.getRandomChromosome();

        return first.getFitness() < second.getFitness() ? second : first;
    }
}
