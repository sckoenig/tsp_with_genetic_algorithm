package haw.is.ga.selection;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;

public class TournamentSelection implements Selection {

    @Override
    public Chromosome selectParent(Population population) {

        boolean success = false;
        Chromosome first = population.getRandomChromosome();
        Chromosome second = null;

        while (!success){
            second = population.getRandomChromosome();
            if (second != first) success = true;
        }

        return first.getFitness() < second.getFitness() ? second : first;
    }

    @Override
    public String getType() {
        return "TOURNAMENT";
    }
}
