package haw.is;

import haw.is.ga.GeneticAlgorithm;
import haw.is.ga.crossover.*;
import haw.is.ga.mutation.*;
import haw.is.ga.selection.*;
import haw.is.ga.startpopulation.*;
import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.tspdata.TSPData;
import haw.is.tspdata.TSPDataParser;

import java.io.IOException;

public class Simulation {


    public static void main(String[] args) throws IOException {

        TSPData data = TSPDataParser.readTSPDataFromFile("qa194.tsp");
        Simulation sim1 = new Simulation();
        sim1.run(data);
    }

    private void run(TSPData data){

        PopulationBuilder populationBuilder = new NearestNeighborPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new SwapMutation();

        GeneticAlgorithm ga = new GeneticAlgorithm(data, populationBuilder, selection, crossover, mutation, 0.9, 0.02, 500, 200, 5);

        long total = 0;

        for (int i = 0; i < 10; i++) {
            Chromosome result = ga.run();
            long resultCost = result.getCost();
            total += resultCost;
        }
        System.out.println(total/10.00);
    }


}

