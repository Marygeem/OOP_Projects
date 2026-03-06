public class LibrarySystem {
    public static void main (String[] args){
        Librarian librarian=new Librarian("Ali",1,40);
        librarian.displayInfo();
        librarian.addBook();

        Member member = new Member("Sara", 2, 21);
        member.borrowBook();

        Guest guest = new Guest("Tom", 3, 18);
        guest.viewCatalog();
    }
}
