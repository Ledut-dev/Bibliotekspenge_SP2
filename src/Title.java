public abstract class Title {

     String title;
     String literatureType;
     static final double RATE = 0.067574;

     Title(String title, String literatureType){
         this.title = title;
         this.literatureType = literatureType;
     }

     public double calculateRoyalty(){
         return 0*RATE;
     }

     protected abstract double calculatePoints();

     protected double convertLiteratureType(){
         return 0;
     }


}
