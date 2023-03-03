package haw.is.data;


import haw.is.ga.tsprepresentation.Chromosome;

/**
 * Silent logger, that does not perform logging to file or otherwise.
 */
public class SilentLogger implements Logger {
    @Override
    public void logGeneration(int currentIteration, double averageFitness, double bestFitness, int populationSize) {
        //silent
    }

    @Override
    public void logChromosome(Chromosome chromosome, String description, int populationSize) {
        //silent
    }
}
