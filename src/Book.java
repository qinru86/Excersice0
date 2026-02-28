class Book {
    String id;
    String title;
    String author;
    int pages;
    String language;
    String genre;
    int publishYear;
    boolean isHardcover;

    public Book(String id, String title, String author, int pages, String language, String genre, int publishYear, boolean isHardcover) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.language = language;
        this.genre = genre;
        this.publishYear = publishYear;
        this.isHardcover = isHardcover;
        System.out.println("Created Book instance: " + id);
    }

    public void readPages(int count) { System.out.println(id + ": Reading " + count + " pages."); }
    public void bookmark(int pageNumber) { System.out.println(id + ": Bookmark set at page " + pageNumber); }
    public void close() { System.out.println(id + ": Book closed."); }
}