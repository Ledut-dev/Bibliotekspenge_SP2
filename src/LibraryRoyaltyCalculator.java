public class LibraryRoyaltyCalculator {

    public static void main(String[] args){

        Author author1 = new Author("Christie Golden");
        author1.addTitle(new PrintedBook("Blood Ties", "SKØN", 220000, 352));
        author1.addTitle(new PrintedBook("Ties of War", "SKØN", 500000, 400));
        author1.addTitle(new AudioBook("Blood ties", "SKØN", 100000, 771));

        System.out.format(author1.getName() + ": " + String.format("%.2f" ,author1.calculateRoyalties()) + " kr");

    }
}
