package haw.is.ga.tsprepresentation;

import java.util.Objects;

/**
 * Represents a gene in the genotype of a {@link Chromosome}.
 * Represents a city in a tsp#
 */
public record Gene(int name, double x, double y) {

    /**
     * Calculates the euclidean distance to another gene.
     *
     * @param gene the other city
     * @return distance to other city
     */
    public long eucDistance(Gene gene) {
        //solution paths in TSPLIB have integer lengths
        return Math.round(Math.sqrt((Math.pow((this.x - gene.x), 2) + Math.pow((this.y - gene.y), 2))));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Gene gene = (Gene) o;
        return name == gene.name && Double.compare(gene.x, x) == 0 && Double.compare(gene.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, x, y);
    }

    @Override
    public String toString() {
        return String.format("{Node #%s, x=%s y=%s}", name, x, y);
    }
}
