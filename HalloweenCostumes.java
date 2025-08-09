/*
 * Munish Persaud
 * 10/1/24
 * COP 3330
 * Assignment 3: Method Overloading, Comparable and File I/O
 * */


//private vars
public class HalloweenCostumes implements Comparable<HalloweenCostumes> {
    private String CostumeName;
    private int CoolnessScore;
    private double Cost;
    private int WantFactor;

    //constructor no var
    public HalloweenCostumes(){
        this.CostumeName="Super_Awesome_Costume";
        this.Cost=39.99;
        this.WantFactor=3;
    }

    //constructor name var
    public HalloweenCostumes(String Costume){
        if (Costume.equals("-1")) {
            this.CostumeName = "Super_Awesome_Costume";
        }
        else { this.CostumeName=Costume;}
    }

    //constructor name and cost
    public HalloweenCostumes(String Costume, double Cost){
        if (Costume.equals("-1")) {
            this.CostumeName = "Super_Awesome_Costume";
        }
        else{ this.CostumeName=Costume;}

        if(Cost==-1){
            this.Cost=39.99;
        }
        else{this.Cost=Cost;}

        this.WantFactor=3;
    }

    //constructor name and want
    public HalloweenCostumes(String Costume, int Want){
        if (Costume.equals("-1")) {
            this.CostumeName = "Super_Awesome_Costume";
        }
        this.CostumeName=Costume;
        if(Want==-1) this.WantFactor = 3;
         else{this.WantFactor=Want;}

         this.Cost=39.99;
    }

    //constuctor name cost want
    public HalloweenCostumes(String Costume,double Cost,int Want){
        if (Costume.equals("-1")) {
            this.CostumeName = "Super_Awesome_Costume";
        }else{ this.CostumeName=Costume;}

        if(Cost==-1){
            this.Cost=39.99;
        }else{this.Cost=Cost;}

        if(Want==-1){
            this.WantFactor=3;
        }else{this.WantFactor=Want;}

    }

    //constructor cost
    public HalloweenCostumes(double Cost){
        if(Cost==-1){
            this.Cost=39.99;
        }else{this.Cost=Cost;}
        this.CostumeName="Super_Awesome_Costume";
        this.WantFactor=3;
    }

    //constructor cost and want
    public HalloweenCostumes(double Cost,int Want){
        if(Cost==-1){
            this.Cost=39.99;
        }else{this.Cost=Cost;}

        if(Want==-1){
            this.WantFactor=3;
        }else{this.WantFactor=Want;}

        this.CostumeName = "Super_Awesome_Costume";

    }

    //constructor want
    public HalloweenCostumes(int Want){
        if(Want==-1){
            this.WantFactor=3;
        }else{this.WantFactor=Want;}
        this.CostumeName="Super_Awesome_Costume";
        this.Cost=39.99;
    }

    //calculates coolness but also sets priv var for it
    public void CalcCoolness(){
        String name=getName();
        double cost=getCost();
        int want=getWant();
        this.CoolnessScore= (int)Math.round(((name.length()*want)/cost));
    }

    //name getter
    public String getName(){
        return this.CostumeName;
    }

    //cost getter
    public double getCost(){
        return this.Cost;
    }

    //want getter
    public int getWant(){
        return this.WantFactor;
    }

    //coolness getter
    public int getCool(){
        return this.CoolnessScore;
    }

    //compareTo function for sort. copied logic from lecture
    @Override
    public int compareTo(HalloweenCostumes o) {
        int coolnessComparison = Integer.compare(o.getCool(), this.getCool());
        if (coolnessComparison != 0) {
            return coolnessComparison;
        } else {
            return this.getName().compareTo(o.getName());

        }
    }

}
