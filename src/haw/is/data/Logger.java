package haw.is.data;

import haw.is.ga.tsprepresentation.Chromosome;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public interface Logger {

        void logGeneration(int currentIteration, double averageFitness, double bestFitness, int populationSize);

        void logChromosome(Chromosome chromosome, String description, int populationSize);

}
