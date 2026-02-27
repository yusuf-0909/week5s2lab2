public class Library {
    public static class Book {
        private String title, author;
        Book(String name, String person) {
            this.author = person;
            this.title = name;
        }
        public String toString() {
            return title + " by " + author;
        }

    }
    public static class Professor {
        private String name;
        Professor(String name) {
            this.name = name;
        }
        public String toString() {
            return name;
        }
    }
    public static class LibrarySystem {
        private Professor prof;
        private Book book;
        void checkout(Professor prof, Book book) {
            System.out.printf("Professor %s has checked out %s for research", prof.toString(), book.toString());
        }
    }
}
