public interface Strategy {
    /**
     * Determines the next move.
     *
     * @return a String representing the move (e.g., "R", "P", "S")
     */
    public String getMove(String playerMove);
}