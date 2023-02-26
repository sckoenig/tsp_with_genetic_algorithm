package haw.is.data;

import haw.is.ga.tsprepresentation.Chromosome;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class StatLogger {

    private static final StatLogger LOGGER = new StatLogger();

    private StatLogger(){}

    private long sumOfEvaluations;
    private long sumOfCosts;
    private long rumOfTime;
    private int runs;
    private int iterations;
    private int reachedOptimum;

    public void incrEval(){
        sumOfEvaluations++;
    }

    public void logStats(String data, String description){

        double averageResult = sumOfCosts/(double)runs;
        double averageRunTime = rumOfTime/(double)runs;
        double averageEvals = sumOfEvaluations/(double)runs;
        double averageEvalsPerIteration = (sumOfEvaluations/(double)runs)/iterations;
        String path = String.format("results\\stats\\%s.%s.txt", data, description);
        String log = String.format("averageEvals: %s, averageEvalPerIt: %s, averageResult: %s, averageRun: %s, reachedOptimum: %s%n", averageEvals, averageEvalsPerIteration, averageResult, averageRunTime, reachedOptimum);
        try (BufferedWriter file = new BufferedWriter(new FileWriter(path, true))) {
            file.append(log);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void init(int runs, int iterations){
        this.iterations = iterations;
        this.runs = runs;
        this.sumOfCosts = 0;
        this.sumOfEvaluations = 0;
        this.rumOfTime = 0;
        this.reachedOptimum = 0;
    }

    public static StatLogger getLogger(){
        return LOGGER;
    }

    public void addResult(long result){
        this.sumOfCosts += result;
    }

    public void addRunTime(long runTime){
        this.rumOfTime += runTime;
    }

    public void incrOptimum(){
        this.reachedOptimum++;
    }

}
