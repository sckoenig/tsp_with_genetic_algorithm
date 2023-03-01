package haw.is;

import haw.is.data.*;
import haw.is.ga.GeneticAlgorithm;
import haw.is.ga.crossover.*;
import haw.is.ga.mutation.*;
import haw.is.ga.refinement.HillClimbing;
import haw.is.ga.refinement.LocalSearch;
import haw.is.ga.refinement.NoLocalSearch;
import haw.is.ga.selection.*;
import haw.is.ga.startpopulation.*;
import haw.is.ga.tsprepresentation.Chromosome;

import java.io.IOException;

public class Simulation {

    public static final String SET_29 = "wi29.tsp";
    public static final int SET_29_OPT = 27603;

    public static final String SET_194 = "qa194.tsp";
    public static final int SET_194_OPT = 9352;

    public static final String SET_734 = "uy734.tsp";
    public static final int SET_734_OPT = 79114;

    public static final int ITERATIONS = 500;
    public static final int POPULATION = 500;
    public static final double MUT_RATE = 0.02;
    public static final double CROSS_RATE = 0.9;
    public static final int ELITIST = 5;
    public static final int HC_STEPS = 20;
    public static final double HC_RATE = 0.2;
    public static final int RUNS = 20;


    public static void main(String[] args) throws IOException {
        //TSPDataParser parser = new TSPDataParser();
        //TSPData data = parser.readTSPDataFromFile(SET_29);
        //new Simulation().start(data, parser, SET_29_OPT);
        //data = parser.readTSPDataFromFile(SET_194);
        //new Simulation().start(data, parser, SET_194_OPT);
        //data = parser.readTSPDataFromFile(                                                                                                                                                                                                                                                                                                          SET_734);
        //new Simulation().start(data, parser, SET_734_OPT);
    }

    public class HelloWorld {

        public static void main(String [] args) {
            System.out.println("Hello World!");
        }

    }

    private void start(TSPData data, TSPDataParser parser, int optimum) {
        run_HC_2Opt(data, parser, optimum);
        run_NN_2OoptM(data, parser, optimum);
        run_standard(data, parser, optimum);
        run_HC(data, parser, optimum);
        run_2OptMut(data, parser, optimum);
        run_NN(data, parser, optimum);
        run_NN_HC_SM(data, parser, optimum);
        run_NN_HC_2Opt(data, parser, optimum);
    }


    private void sim(Logger logger, TSPData data, int optimum, PopulationBuilder populationBuilder,
                     Selection selection, CrossOver crossover, Mutation mutation, LocalSearch localSearch, String description) {

        GeneticAlgorithm ga = new GeneticAlgorithm(logger, data, populationBuilder, selection, crossover, mutation, localSearch,
                CROSS_RATE, MUT_RATE, ITERATIONS, POPULATION, ELITIST);

        /* run once with logging for route and generations */
        ga.run();

        /* run average for stats */
        SilentLogger silentLogger = new SilentLogger();
        ga.setLogger(silentLogger);
        runStats(ga, data.name(), description, optimum);
    }

    private void runStats(GeneticAlgorithm ga, String data, String description, int optimum) {
        StatLogger logger = StatLogger.getLogger();
        logger.init(RUNS, ITERATIONS);

        for (int i = 0; i < RUNS; i++) {
            long start = System.currentTimeMillis();
            Chromosome result = ga.run();
            long end = System.currentTimeMillis();
            long time = end - start;
            if (result.getCost() == optimum) logger.incrOptimum();
            logger.addResult(result.getCost());
            logger.addRunTime(time);
        }

        logger.logStats(data, description);
    }

    private void run_standard(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new RandomPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new NoLocalSearch();
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "GA");
    }

    private void run_HC(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new RandomPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new HillClimbing(HC_STEPS, HC_RATE, new SwapMutation());
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "HC");
    }

    private void run_2OptMut(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new RandomPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new TwoOptMutation();
        LocalSearch localSearch = new NoLocalSearch();
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "2OptMut");
    }

    private void run_HC_2Opt(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new RandomPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new HillClimbing(HC_STEPS, HC_RATE, new TwoOptMutation());
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "HC_2Opt");
    }

    private void run_NN(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new NearestNeighborPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new NoLocalSearch();
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "NN2");
    }

    private void run_NN_HC_2Opt(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new NearestNeighborPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new HillClimbing(HC_STEPS, HC_RATE, new TwoOptMutation());
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "NN_HC_2Opt2");
    }

    private void run_NN_HC_SM(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new NearestNeighborPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new DisplacementMutation();
        LocalSearch localSearch = new HillClimbing(HC_STEPS, HC_RATE, new SwapMutation());
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "NN_HC_SM");
    }

    private void run_NN_2OoptM(TSPData data, TSPDataParser parser, int optimum) {
        PopulationBuilder populationBuilder = new NearestNeighborPopulationBuilder();
        Selection selection = new TournamentSelection();
        CrossOver crossover = new TwoPointOrderCrossOver();
        Mutation mutation = new TwoOptMutation();
        LocalSearch localSearch = new NoLocalSearch();
        DataLogger logger = new DataLogger(populationBuilder.getType(), selection.getType(),
                crossover.getType(), mutation.getType(), localSearch.getType(), data, parser);

        sim(logger, data, optimum, populationBuilder, selection, crossover, mutation, localSearch, "NN_2OptM");
    }



}

