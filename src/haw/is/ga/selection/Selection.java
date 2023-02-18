package haw.is.ga.selection;

import haw.is.ga.Chromosome;
import haw.is.ga.Population;

public interface Selection {

    Chromosome selectParent(Population population);


}
