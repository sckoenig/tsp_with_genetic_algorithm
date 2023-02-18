package haw.is.ga.tsprepresentation;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements a Chromosome in a {@link Population}.
 * Represents a solution through a TSP problem by storing the {@link Gene}s in order of travel.
 * The starting node (= ending node) is stored only once, but the cost from last node to starting node is calculated.
 */
public class Chromosome {

    private final List<Gene> genes;
    private long cost;

    public Chromosome(){
        this.genes = new ArrayList<>();
        this.cost = 0;
    }

    public Chromosome(List<Gene> genes){
        this.genes = genes;
        calculatePathCost();
    }

    /**
     * Fitness for genetic algorithm is higher the smaller the cost of path.
     * @return fitness value
     */
    public double getFitness() {
        return 1.0/cost;
    }

    /**
     * The cost of this chromosome's genes.
     * @return cost value
     */
    public long getCost(){
        return cost;
    }

    /**
     * Returns the genes of this chromosome in path order.
     * @return the genes of this chromosome
     */
    public List<Gene> getGenes(){
        return genes;
    }

    /**
     * Adds a new city node to the haw.is.tsp.Path and calculates the cost of the path with the new city node.
     * @param node which we want to add
     */
    public void addNode(Gene node){
        genes.add(node);
        calculatePathCost();
    }

    /**
     * Calculates the cost of this haw.is.tsp.Path.
     */
    private void calculatePathCost(){
        cost = 0;
        for (int i = 1; i < genes.size(); i++) {
            cost += genes.get(i-1).eucDistance(genes.get(i));
        }
        cost += genes.get(genes.size()-1).eucDistance(genes.get(0)); // starting node = ending node
    }

    @Override
    public String toString() {
        return String.valueOf(cost);
    }




}
