public class Book extends LibraryItem {
    private String genre;
    
    public Book(String title, String author, int publicationYear, String genre) {
        super(title, author, publicationYear);
        this.genre = genre;
    }
    
    public String getGenre() {
        return genre;
    }
    
    @Override
    public void returnInformacoes() {
        super.returnInformacoes();
        System.out.println("Gênero: " + genre);
    }
    
    public void readSample() {
        System.out.println("Lendo amostra do livro '" + getTitle() + "' do gênero " + genre);
    }
    
    @Override
    public void borrow() {
        System.out.println("Livro de " + genre + " emprestado: " + getTitle());
    }
    
    @Override
    public void returnItem() {
        System.out.println("Livro de " + genre + " devolvido: " + getTitle());
    }
}