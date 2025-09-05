public abstract class LibraryItem implements Borrowable {
    private String title;

    private String author;

    private int publicationYear;

    public LibraryItem(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void returnInformacoes() {
        System.out.println("Título: " + title);
        System.out.println("Autor: " + author);
        System.err.println("Ano de publicação: " + publicationYear);
    }

}
