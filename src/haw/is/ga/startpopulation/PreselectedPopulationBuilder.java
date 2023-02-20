package haw.is.ga.startpopulation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;
import haw.is.tspdata.TSPData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PreselectedPopulationBuilder implements PopulationBuilder {

    private final int factor;

    public PreselectedPopulationBuilder(int factor) {
        this.factor = factor;
    }

    @Override
    public Population build(TSPData data, int populationSize) {
        return createFromMMoreIndividuals(data, populationSize, factor);
    }

    @Override
    public String getType() {
        return "PRESELECTED";
    }

    /**
     * Creates a Population by randomly creating populationSize*m chromosomes and selecting the best chromosomes to build
     * a population of size populationSize.
     * @param data the data of the tsp problem
     * @param populationSize the number of chromosomes in a population
     * @param m factor for preselection
     * @return a population with randomly created but preselected chromosomes
     */
    public Population createFromMMoreIndividuals(TSPData data, int populationSize, int m){
        List<Chromosome> populationChromosomes = new ArrayList<>();
        for (int i = 0; i < populationSize*m; i++) {
            populationChromosomes.add(new Chromosome(data.getRandomTour()));
        }
        populationChromosomes.sort(Comparator.comparingDouble(Chromosome::getCost));

        return new Population(populationChromosomes.subList(0, populationSize));
    }

}
