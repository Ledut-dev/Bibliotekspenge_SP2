public abstract class Title {

     String title;
     String literatureType;
     static final double RATE = 0.067574;

     Title(String title, String literatureType){
         this.title = title;
         this.literatureType = literatureType;
     }

     public double calculateRoyalty(){
         return calculatePoints()*RATE;
     }

     protected abstract double calculatePoints();

     protected double convertLiteratureType(){
         double literatureTypeValue = 0;
         switch(literatureType.toLowerCase()){
             case "bl", "te": literatureTypeValue = 3; break;
             case "lyrik": literatureTypeValue = 6; break;
             case "skøn": literatureTypeValue = 1.7; break;
             case "fag": literatureTypeValue = 1; break;
             default:
                 System.out.println("LiteratureType is set to unknown type");

         }
         return literatureTypeValue;
     }


}
