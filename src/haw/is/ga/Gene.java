package haw.is.ga;

/**
 * Stores the information for a City in a TSP problem.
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
