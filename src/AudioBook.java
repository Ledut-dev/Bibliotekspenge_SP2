public class AudioBook extends Title{

    private int durationInMinutes;
    private int copies;


    public AudioBook(String title, String literatureType, int copies, int durationInMinutes){
        super(title, literatureType);
        this.copies = copies;
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    protected double calculatePoints() {
        return (this.durationInMinutes * 0.5) * convertLiteratureType() * this.copies;
    }
}
