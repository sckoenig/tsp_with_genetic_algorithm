package haw.is.ga.refinement;

import haw.is.ga.tsprepresentation.Chromosome;

import java.util.List;

public class NoLocalSearch implements LocalSearch {
    @Override
    public String getType() {
        return "NO_LOCAL";
    }

    @Override
    public void optimize(Chromosome chromosome) {
        //do nothing
    }

    @Override
    public void optimize(List<Chromosome> chromosomes) {
        //do nothing
    }
}
