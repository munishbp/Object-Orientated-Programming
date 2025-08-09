/*
 * Munish Persaud
 * COP 3330
 * Assignment 7: Interfaces
 * 11/7/24
 */

public class Basketball implements Sports{
    private int score;
    private int ID;

    Basketball(int ID){
        this.score=0;
        this.ID=ID;
    }

    @Override
    public void score_large() {
        this.score+=3;
    }

    @Override
    public void score_med() {
        this.score+=2;
    }

    @Override
    public void score_small() {
        this.score+=1;
    }

    @Override
    public int get_score() {
        return this.score;
    }

    @Override
    public int get_id() {
        return this.ID;
    }

    public String toString(){
        return Integer.toString(get_id())+" - "+Integer.toString(get_score());
    }

    @Override
    public int compareTo(Sports o) {
        return o.get_score()-this.score;
    }
}
