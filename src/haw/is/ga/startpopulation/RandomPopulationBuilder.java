package haw.is.ga.startpopulation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;
import haw.is.data.TSPData;

import java.util.ArrayList;
import java.util.List;

/**
 * Creates a population of random chromosomes.
 */
public class RandomPopulationBuilder implements PopulationBuilder{


    @Override
    public Population build(TSPData data, int populationSize) {
        return createRandom(data, populationSize);
    }

    @Override
    public String getType() {
        return "RANDOM";
    }

    /**
     * Creates a Population of random Chromosomes from an instance {@link TSPData}.
     * @param data the data of the tsp problem
     * @param populationSize the number of chromosomes in a population
     * @return a population with random chromosomes
     */
    private Population createRandom(TSPData data, int populationSize){
        List<Chromosome> populationChromosomes = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            populationChromosomes.add(new Chromosome(data.getRandomTour()));
        }
        return new Population(populationChromosomes);
    }

}
