package haw.is.data;

import haw.is.ga.tsprepresentation.Chromosome;

/**
 * Logger for the genetic algorithm.
 */
public interface Logger {

        /**
         * Logs a generation to file.
         * @param currentIteration current iteration number
         * @param averageFitness average fitness of generation
         * @param bestFitness fitness of best chromosome of generation
         * @param populationSize size of generation
         */
        void logGeneration(int currentIteration, double averageFitness, double bestFitness, int populationSize);

        /**
         * Logs a chromosome's genes to file
         * @param chromosome the chromosome
         * @param description a file description
         * @param populationSize populationsize of chromosome's population
         */
        void logChromosome(Chromosome chromosome, String description, int populationSize);

}
