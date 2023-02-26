package haw.is.ga.startpopulation;

import haw.is.data.Operator;
import haw.is.ga.tsprepresentation.Population;
import haw.is.data.TSPData;

/**
 * Represents a Builder for {@link Population} instances.
 */
public interface PopulationBuilder extends Operator {

   /**
    * Builds a {@link Population} for the given data set.
    * @param data TSP data set
    * @param populationSize size of population
    * @return population of size populationSize
    */
   Population build(TSPData data, int populationSize);

}
