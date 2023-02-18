package haw.is.ga.selection;

import haw.is.ga.tsprepresentation.Chromosome;
import haw.is.ga.tsprepresentation.Population;

public interface Selection {

    Chromosome selectParent(Population population);

    String getType();
}
