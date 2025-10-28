// Mini project

// library management project

import java.util.*;

class Book {

    private String bookId;
    private String title;
    private String author;
    private String publisher;
    private String publicationYear;
    private boolean isIssued;
    private int borrowLimitDays;

    Book(String bookId, String title, String author, String publisher, String publicationYear){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return !isIssued;
    }

    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }


    public void displayInfo(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (isIssued ? "Issued" : "Available"));
        System.out.println("-----------------------------------");
    }
}

class Member {

    private String memberId;
    private String name;
    private String email;
    private String phoneNo;
    private List<String> borrowedBooks;
    private int maxBooksAllowed;

    Member(String memberId, String name, String email, String phoneNo){
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.maxBooksAllowed = 3;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }


    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }


    public boolean canBorrow() {
        return borrowedBooks.size() < maxBooksAllowed;
    }

    public void displayInfo() {
        System.out.println("Member Id: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("-----------------------------------");
    }
}

class Library {

    private HashMap<String, Member> members = new HashMap<>();
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId().equals(book.getBookId())) {
                System.out.println("Book with this ID already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public void removeBook(String bookId) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getBookId().equals(bookId)) {
                iterator.remove();
                System.out.println("Book removed successfully: " + book.getTitle());
                return;
            }
        }
        System.out.println("Book with ID " + bookId + " not found!");
    }

    public void registerMember(Member member) {
        if (members.containsKey(member.getMemberId())) {
            System.out.println("Member with this ID already exists!");
            return;
        }
        members.put(member.getMemberId(), member);
        System.out.println("Member registered successfully: " + member.getName());
    }

    public void issueBook(String bookId, String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        Book bookToIssue = null;
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                bookToIssue = book;
                break;
            }
        }

        if (bookToIssue == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!bookToIssue.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        if (!member.canBorrow()) {
            System.out.println("Member has reached the borrow limit!");
            return;
        }

        bookToIssue.setIssued(true);
        member.getBorrowedBooks().add(bookId);

        System.out.println("Book '" + bookToIssue.getTitle() + "' issued to " + member.getName() + " successfully!");
    }

    public void returnBook(String bookId, String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (!member.getBorrowedBooks().contains(bookId)) {
            System.out.println("This member did not borrow this book!");
            return;
        }

        Book bookToReturn = null;
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                bookToReturn = book;
                break;
            }
        }

        if (bookToReturn == null) {
            System.out.println("Book not found in library records!");
            return;
        }

        member.getBorrowedBooks().remove(bookId);
        bookToReturn.setIssued(false);

        System.out.println("Book '" + bookToReturn.getTitle() + "' returned successfully by " + member.getName() + "!");
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No book found with title: " + title);
    }

    public void displayAvailable() {
        System.out.println("Available Books:");
        books.stream().filter(Book::isAvailable).forEach(Book::displayInfo);
    }

    public void memberInfo(String id) {
        Member m = members.get(id);
        if (m != null) m.displayInfo();
        else System.out.println("Member not found!");
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("B1", "Java Basics", "James Gosling", "TechPress", "2015"));
        library.addBook(new Book("B2", "Python Guide", "Guido van Rossum", "CodeWorld", "2018"));

        library.registerMember(new Member("M1", "Aditi", "aditi@mail.com", "9999999999"));
        library.registerMember(new Member("M2", "Rohan", "rohan@mail.com", "8888888888"));

        // Issue and return
        library.issueBook("B1", "M1");
        library.displayAvailable();
        library.returnBook("B1", "M1");
        library.displayAvailable();
    }
}



