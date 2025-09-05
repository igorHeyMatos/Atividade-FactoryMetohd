public class DigitalMedia extends LibraryItem {
    private String fileFormat;

    public DigitalMedia(String title, String author, int publicationYear, String fileFormat) {
        super(title, author, publicationYear);
        this.fileFormat = fileFormat;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    @Override
    public void returnInformacoes() {
        super.returnInformacoes();
        System.out.println("Formato: " + fileFormat);
    }

    public void play() {
        System.out.println("Reproduzindo mídia '" + getTitle() + "' no formato " + fileFormat);
    }

    @Override
    public void borrow() {
        System.out.println("Mídia digital " + fileFormat + " emprestada: " + getTitle());
    }

    @Override
    public void returnItem() {
        System.out.println("Mídia digital " + fileFormat + " devolvida: " + getTitle());
    }
}