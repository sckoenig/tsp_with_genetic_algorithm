package haw.is.tspdata;

import haw.is.ga.tsprepresentation.Gene;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a set of TSP data from a TSPLIB file.
 */
public record TSPData(String name, int dimension, List<Gene> genes) {

    public TSPData {
        if (dimension != genes.size()) throw new IllegalArgumentException();
    }

    /**
     * Creates a shuffled List of CityNodes to get a randomized tour.
     *
     * @return a random tour that visits all genes once.
     */
    public List<Gene> getRandomTour() {
        List<Gene> copy = new ArrayList<>(genes);
        Collections.shuffle(copy);

        return copy;
    }

    public Gene getNodeById(int id) {
        return genes.get(id - 1); //ids start at 1 in TSPLIB
    }

    public List<Gene> getGenes(){
        return genes;
    }

    @Override
    public String toString() {
        return "TSPDataSet{" + "name='" + name + '\'' + ", dimension=" + dimension + ", nodes=" + genes + '}';
    }

}
