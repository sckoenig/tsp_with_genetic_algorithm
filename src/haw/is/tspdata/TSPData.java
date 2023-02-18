package haw.is.tspdata;

import haw.is.ga.tsprepresentation.Gene;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Represents a set of TSP data from a TSPLIB file.
 */
public record TSPData(String name, int dimension, Gene[] cities) {

    public TSPData {
        if (dimension != cities.length) throw new IllegalArgumentException();
    }

    /**
     * Creates a shuffled List of CityNodes to get a randomized tour.
     *
     * @return a random tour that visits all cities once.
     */
    public List<Gene> getRandomTour() {
        List<Gene> copy = new ArrayList<>(List.of(cities));
        Collections.shuffle(copy);

        return copy;
    }

    public Gene getNodeById(int id) {
        return cities[id - 1]; //ids start at 1 in TSPLIB
    }

    @Override
    public String toString() {
        return "TSPDataSet{" + "name='" + name + '\'' + ", dimension=" + dimension + ", nodes=" + Arrays.toString(cities) + '}';
    }

}
