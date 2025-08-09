/*
 * Munish Persaud
 * COP 3330
 * Assignment 7: Interfaces
 * 11/7/24
 */

public interface Sports extends Comparable<Sports>{
    public void score_large();
    public void score_med();
    public void score_small();
    public int get_score();
    public int get_id();
}
