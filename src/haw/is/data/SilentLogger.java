package haw.is.data;


import haw.is.ga.tsprepresentation.Chromosome;

public class SilentLogger implements Logger {
    @Override
    public void logGeneration(int currentIteration, double averageFitness, double bestFitness, int populationSize) {

    }

    @Override
    public void logChromosome(Chromosome chromosome, String description, int populationSize) {

    }
}
