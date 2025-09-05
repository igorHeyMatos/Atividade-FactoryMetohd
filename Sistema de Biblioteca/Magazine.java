public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, String author, int publicationYear, int issueNumber) {
        super(title, author, publicationYear);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public void returnInformacoes() {
        super.returnInformacoes();
        System.out.println("Edição: " + issueNumber);
    }

    public void flipPages() {
        System.out.println("Folheando a edição " + issueNumber + " da revista '" + getTitle() + "'");
    }

    @Override
    public void borrow() {
        System.out.println("Revista edição " + issueNumber + " emprestada: " + getTitle());
    }

    @Override
    public void returnItem() {
        System.out.println("Revista edição " + issueNumber + " devolvida: " + getTitle());
    }
}