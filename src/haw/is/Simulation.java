package haw.is;

import haw.is.ga.GeneticAlgorithm;
import haw.is.ga.crossover.CrossOver;
import haw.is.ga.crossover.TwoPointOrderCrossOver;
import haw.is.ga.mutation.Mutation;
import haw.is.ga.mutation.SwapMutation;
import haw.is.ga.selection.Selection;
import haw.is.ga.selection.TournamentSelection;
import haw.is.ga.startpopulation.PreselectedPopulationBuilder;
import haw.is.ga.startpopulation.RandomPopulationBuilder;
import haw.is.ga.tsprepresentation.Population;
import haw.is.ga.startpopulation.PopulationBuilder;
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

        GeneticAlgorithm ga = new GeneticAlgorithm(data, populationBuilder, selection, crossover, mutation, 0.8, 0.02, 200, 200, 5);
        ga.runWithLogging();

    }




}

