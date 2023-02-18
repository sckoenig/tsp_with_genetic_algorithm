package haw.is.ga.startpopulation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;
import haw.is.tspdata.TSPData;

import java.util.ArrayList;
import java.util.List;

public class LocallyOptimizedPopulationBuilder implements PopulationBuilder {

    @Override
    public Population build(TSPData data, int populationSize) {
        return createLocallyOptimized(data, populationSize);
    }

    @Override
    public String getType() {
        return "LOCALLY OPTIMIZED";
    }

    /**
     * Creates a Population by
     * @param data the data of the tsp problem
     * @param populationSize the number of chromosomes in a population
     * @return a population with randomly created and locally optimized chromosomes
     */
    private Population createLocallyOptimized(TSPData data, int populationSize){

        List<Chromosome> populationChromosomes = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {

            Chromosome child = new Chromosome(data.getRandomTour());
            optimize(child);
            populationChromosomes.add(child);
        }
        return new Population(populationChromosomes);
    }

    private Chromosome optimize(Chromosome chromosome){
        return chromosome;
    }

}
