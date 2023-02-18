package haw.is.ga.selection;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;

public class TournamentSelection implements Selection {

    @Override
    public Chromosome selectParent(Population population) {

        Chromosome first = population.getRandomChromosome();
        Chromosome second = population.getRandomChromosome();

        return first.getFitness() < second.getFitness() ? second : first;
    }

    @Override
    public String getType() {
        return "TOURNAMENT";
    }
}
