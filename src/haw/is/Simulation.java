package haw.is;

import haw.is.ga.GeneticAlgorithm;
import haw.is.ga.crossover.*;
import haw.is.ga.mutation.*;
import haw.is.ga.selection.*;
import haw.is.ga.startpopulation.*;
import haw.is.tspdata.TSPData;
import haw.is.tspdata.TSPDataParser;

import java.io.IOException;

public class Simulation {


    public static void main(String[] args) throws IOException {

        TSPData data = TSPDataParser.readTSPDataFromFile("wi29.tsp");
        Simulation sim1 = new Simulation();
        sim1.run(data);
    }


    private void run(TSPData data){

        PopulationBuilder populationBuilder = new RandomPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new SwapMutation();

        GeneticAlgorithm ga = new GeneticAlgorithm(data, populationBuilder, selection, crossover, mutation, 0.9, 0.15, 200, 200, 20);
        ga.runWithLogging();

    }

}

