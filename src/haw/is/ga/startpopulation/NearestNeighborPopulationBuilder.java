package haw.is.ga.startpopulation;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Gene;
import haw.is.ga.tsprepresentation.Population;
import haw.is.data.TSPData;

import java.util.*;

/**
 * Creates a Population of chromosomes built by nearest neighbor heuristic.
 */
public class NearestNeighborPopulationBuilder implements PopulationBuilder {

    private final Random random;

    public NearestNeighborPopulationBuilder() {
        this.random = new Random();
    }

    @Override
    public Population build(TSPData data, int populationSize) {
        LinkedList<Gene> genes = new LinkedList<>(data.getGenes());
        List<Chromosome> chromosomes = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {
            chromosomes.add(generateChromosome(new LinkedList<>(genes)));
        }

        return new Population(chromosomes);
    }

    private Chromosome generateChromosome(List<Gene> genes) {
        Chromosome chromosome = new Chromosome();
        int numberOfGenes = genes.size();

        //start
        int startGeneIndex = random.nextInt(numberOfGenes);
        Gene currentGene = genes.get(startGeneIndex);
        long minDistance;
        long distance;
        int minDistanceIndex;

        /*
         * First loop: getting all genes in a chromosome
         * Second loop: find nearest gene for current gene
         */
        for (int i = 0; i < numberOfGenes; i++) { //1: we already have first gene

            chromosome.addGene(currentGene);
            genes.remove(currentGene);
            minDistanceIndex = 0;

            for (int j = 1; j < genes.size(); j++)
            { //start at index 1 and iterate to find nearest gene
                minDistance = currentGene.eucDistance(genes.get(minDistanceIndex));
                distance = currentGene.eucDistance(genes.get(j));
                if (distance < minDistance){
                    minDistanceIndex = j;
                }
            }

            if (!genes.isEmpty()) {
                currentGene = genes.get(minDistanceIndex);
            }

        }

        chromosome.calculatePathCost();
        return chromosome;
    }

    @Override
    public String getType() {
        return "NEAREST_NEIGHBOR";
    }
}
