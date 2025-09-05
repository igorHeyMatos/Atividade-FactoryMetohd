public class LibraryManagementSystem {
    public static void main(String[] args) {

        Book livro = new Book("Harry Potter", "JK Rowling", 2000, "Fantasia");
        Magazine revista = new Magazine("Veja", "Editora Abril", 2015, 1649);
        DigitalMedia midia = new DigitalMedia("Harry Potter", "JK Rowling", 2012, "MP4");

        LibraryItem[] itens = { livro, revista, midia };

        for (LibraryItem item : itens) {
            System.out.println("--- " + item.getTitle() + " ---");
            item.returnInformacoes();
            item.borrow();
            item.returnItem();
            System.out.println();
        }

        livro.readSample();
        System.out.println();

        revista.flipPages();
        System.out.println();

        midia.play();
        System.out.println();

        testarEmprestimo(livro);
        testarEmprestimo(revista);
        testarEmprestimo(midia);
    }

    public static void testarEmprestimo(LibraryItem item) {
        System.out.println("Processando: " + item.getTitle());
        item.borrow();
        System.out.println("Item em uso...");
        item.returnItem();
        System.out.println("----------------------");
    }
}