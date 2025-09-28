class LibraryUser {
    String name;
    String userId;

    LibraryUser(String name, String userId) {
        this.name = name;
        this.userId = userId;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", ID: " + userId);
    }

    void enterLibrary() {
        System.out.println(name + " entered the library.");
    }
}

class Student extends LibraryUser {
    Student(String name, String userId) {
        super(name, userId);
    }

    void borrowBook() {
        System.out.println(name + " borrowed a book.");
    }

    void accessComputer() {
        System.out.println(name + " is using a library computer.");
    }
}

class Faculty extends LibraryUser {
    Faculty(String name, String userId) {
        super(name, userId);
    }

    void reserveBook() {
        System.out.println(name + " reserved a book.");
    }

    void accessResearchDatabase() {
        System.out.println(name + " is accessing research databases.");
    }
}

class Guest extends LibraryUser {
    Guest(String name, String userId) {
        super(name, userId);
    }

    void browseBooks() {
        System.out.println(name + " is browsing books.");
    }
}

public class UniversityLibrarySystem {
    public static void main(String[] args) {
        LibraryUser[] users = {
            new Student("Alice", "S101"),
            new Faculty("Bob", "F202"),
            new Guest("Charlie", "G303")
        };

        for (LibraryUser user : users) {
            user.displayInfo();
            user.enterLibrary();
        }
    }
}
