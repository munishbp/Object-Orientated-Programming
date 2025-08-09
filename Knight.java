/*
 * Munish Persaud
 * COP 3330
 * Assignment 6: Inheritance
 * 11/3/24*/

import static java.lang.Math.abs;


public class Knight extends ChessPiece{
    //knight private int
    private int row;
    private int col;


//constructor
    public Knight(String color,int row, int col) {
        super(color);
        this.row=row;
        this.col=col;
    }

//row getter
    @Override
    public int getRow() {
       return this.row;
    }

    //column getter
    @Override
    public int getCol() {
        return this.col ;
    }



    @Override
    public boolean isValidMove(int row, int col) {
        //calcs distance of the xmove and y move
        int xMove=abs(this.row-row);
        int yMove=abs(this.col-col);
        //chesspiece object to get whether it is null or not
        ChessPiece occupied=isOccupied(row,col);

        //case where target is null
        if(occupied==null){
            //if statements make sure that the movement makes the proper L shape in any direction
            if((xMove==2&&yMove==1)||(xMove==1&&yMove==2)){
                return true;
            }
        }
        //if target is occupied
        else{
            //same L shape logic
            if((xMove==2&&yMove==1)||(xMove==1&&yMove==2)){
                //if opposite color, can take it, if the same it won't work
                if(!this.getColor().equals(occupied.getColor())){
                    return true;
                }
            }
        }
        return false;
    }

}