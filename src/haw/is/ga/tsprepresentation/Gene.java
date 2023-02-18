package haw.is.ga.tsprepresentation;

/**
 * Represents a gene in the genotype of a {@link Chromosome}.
 */
public record Gene(int name, double x, double y) {

    /**
     * Calculates the euclidean distance to another city.
     *
     * @param node the other city
     * @return distance to other city
     */
    public long eucDistance(Gene node) {
        //solution paths in TSPLIB have integer lengths
        return Math.round(Math.sqrt((Math.pow((this.x - node.x), 2) + Math.pow((this.y - node.y), 2))));
    }

    @Override
    public String toString() {
        return String.format("{Node #%s, x=%s y=%s}", name, x, y);
    }
}
