public class Librarian extends Person {
    Librarian(String name, int id,int age){
        super(name,id,age);
    }
    void addBook(){
        System.out.println("Book added.");
    }
    void removeBook(){
        System.out.println("Book is removed");
    }
    void issueBook(){
        System.out.println("The book is issued");
    }

}
