package haw.is.ga.startpopulation;

import haw.is.ga.tsprepresentation.Population;
import haw.is.tspdata.TSPData;

import java.util.ArrayList;
import java.util.List;

/**
 *  Offers different methods for creating instances of {@link Population}.
 */
public interface PopulationBuilder {

   Population build(TSPData data, int populationSize);

   String getType();

}
