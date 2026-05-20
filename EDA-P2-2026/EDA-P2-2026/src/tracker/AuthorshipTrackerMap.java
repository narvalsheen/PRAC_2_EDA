package tracker;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class AuthorshipTrackerMap implements AuthorshipTracker {

    /* DO NOT MODIFY THIS */
    private Map<Author, Set<Book>> authorBookMap;
    /* DO NOT ADD MORE ATTRIBUTES */

    public AuthorshipTrackerMap() {
        authorBookMap = new HashMap<>();
    }

    @Override
    public int addBooksToAuthor(Author author, Collection<Book> books) {
        Author storedAuthor = findAuthorByName(author.getName());

        if (storedAuthor == null) {
            storedAuthor = author;
            authorBookMap.put(storedAuthor, new HashSet<>());
        }

        Set<Book> authorBooks = authorBookMap.get(storedAuthor);
        int addedBooks = 0;

        for (Book book : books) {
            if (authorBooks.add(book)) {
                addedBooks++;
            }
        }

        return addedBooks;
    }

    @Override
    public int addAuthorsToBook(Collection<Author> authors, Book book) {
        int affectedAuthors = 0;

        for (Author author : authors) {
            Author storedAuthor = findAuthorByName(author.getName());

            if (storedAuthor == null) {
                storedAuthor = author;
                authorBookMap.put(storedAuthor, new HashSet<>());
            }

            Set<Book> authorBooks = authorBookMap.get(storedAuthor);

            if (authorBooks.add(book)) {
                affectedAuthors++;
            }
        }

        return affectedAuthors;
    }

    @Override
    public SortedSet<Author> findAuthors(BookTag tag) {
        SortedSet<Author> authors = new TreeSet<>(new AuthorNameComparator());

        for (Author author : authorBookMap.keySet()) {
            Set<Book> books = authorBookMap.get(author);

            for (Book book : books) {
                if (book.getTag().equals(tag)) {
                    authors.add(author);
                }
            }
        }

        return authors;
    }

    @Override
    public SortedSet<Book> findBooks(String authorName) {
        SortedSet<Book> books = new TreeSet<>(new BookTitleComparator());
        Author author = findAuthorByName(authorName);

        if (author != null) {
            books.addAll(authorBookMap.get(author));
        }

        return books;
    }

    @Override
    public SortedSet<Book> findBooksInCommon(String name1, String name2) {
        SortedSet<Book> booksInCommon = new TreeSet<>();
        Author author1 = findAuthorByName(name1);
        Author author2 = findAuthorByName(name2);

        if (author1 != null && author2 != null) {
            Set<Book> books1 = authorBookMap.get(author1);
            Set<Book> books2 = authorBookMap.get(author2);

            for (Book book : books1) {
                if (books2.contains(book)) {
                    booksInCommon.add(book);
                }
            }
        }

        return booksInCommon;
    }

    /* Complimentary method */
    private Author findAuthorByName(String name) {
        for (Author a : authorBookMap.keySet()) {
            if (name.equalsIgnoreCase(a.getName())) {
                return a;
            }
        }
        return null;
    }

    public static class BookTitleComparator implements Comparator<Book> {

        @Override
        public int compare(Book book1, Book book2) {
            int titleComparison = book1.getTitle().compareTo(book2.getTitle());

            if (titleComparison != 0) {
                return titleComparison;
            }

            return book1.compareTo(book2);
        }

    }

    public static class AuthorNameComparator implements Comparator<Author> {

        @Override
        public int compare(Author author1, Author author2) {
            int nameComparison = author1.getName().compareTo(author2.getName());

            if (nameComparison != 0) {
                return nameComparison;
            }

            return Integer.compare(author1.hashCode(), author2.hashCode());
        }

    }

}
