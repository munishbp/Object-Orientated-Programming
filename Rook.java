/*
 * Munish Persaud
 * COP 3330
 * Assignment 6: Inheritance
 * 11/3/24*/

import static java.lang.Math.abs;

public class Rook extends ChessPiece{

    //rook private int
    private int row;
    private int col;

    //rook constructor
    public Rook(String color,int row, int col) {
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
        return this.col;
    }

    @Override
    public boolean isValidMove(int row, int col) {
        //not commenting each line of this please give me full credit still
        //conditions its true. if that position is null make sure there is nothing in between. if there is
        //loop through the row or column until you get to that point. if you encounter something in the path
        //you automatically return false
        //if rows are the same change columns
        //if columns are the same change row

        //logic behind this block of code:


        //chess piece object to get if null or not
        //then checking if the rows match or the columns match. if neither it returns false
        //if rows match, column shifts. if columns match, row shifts.
        //then check to see if the target is greater than or less than current position, this determines which loop to enter
        //if target is a lower value it goes to the decreasing for loop, if greater it goes to the increasing for loop
        //in the for loop, you start one before or after depending on the condition and it is set to <= or >= to actually reach target
        ChessPiece occupied=isOccupied(row,col);
        if(occupied==null){
            if(row == this.row){
                if(col<this.col){
                    for(int i=this.col-1;i>=col;i--){
                        if(isOccupied(row,i)==null){
                            if(i==col){
                                return true;
                            }
                        }
                        else{
                            return false;
                        }

                    }
                }
                else if(col>this.col){
                    for(int i=this.col+1;i<=col;i++){
                        if(isOccupied(row,i)==null){
                            if(i==col){
                                return true;
                            }
                        }
                        else{
                            return false;
                        }
                    }
                }
            }
            else if(col==this.col){
                if(row<this.row){
                    for(int i=this.row-1;i>=row;i--){
                        if(isOccupied(i,col)==null){
                            if(i==row){
                                return true;
                            }
                        }
                        else{
                            return false;
                        }

                    }
                }
                else if(row>this.row){
                    for(int i=this.row+1;i<=row;i++){
                        if(isOccupied(i,col)==null){
                            if(i==row){
                                return true;
                            }
                        }
                        else{
                            return false;
                        }
                    }
                }
            }
        }
        else{
            if(!occupied.getColor().equals(this.getColor())){
                if(row == this.row){
                    if(col<this.col){
                        for(int i=this.col-1;i>=col;i--){
                            if(isOccupied(row,i)==null){
                                if(i==col){
                                    return true;
                                }
                            }
                            else{
                                return false;
                            }
                        }
                    }
                    else if(col>this.col){
                        for(int i=this.col+1;i<=col;i++){
                            if(isOccupied(row,i)==null){
                                if(i==col){
                                    return true;
                                }
                            }
                            else{
                                return false;
                            }
                        }
                    }
                }
                else if(col==this.col){
                    if(row<this.row){
                        for(int i=this.row-1;i>=row;i--){
                            if(isOccupied(i,col)==null){
                                if(i==row){
                                    return true;
                                }
                            }
                            else{
                                return false;
                            }

                        }
                    }
                    else if(row>this.row){
                        for(int i=this.row+1;i<=row;i++){
                            if(isOccupied(i,col)==null){
                                if(i==row){
                                    return true;
                                }
                            }
                            else{
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
