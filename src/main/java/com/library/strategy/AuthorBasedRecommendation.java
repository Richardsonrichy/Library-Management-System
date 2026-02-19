package com.library.strategy;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Patron;

import java.util.*;

public class AuthorBasedRecommendation implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Patron patron,
                                Collection<Book> allBooks,
                                Collection<Loan> allLoans) {

        Map<String, Integer> authorFrequency = new HashMap<>();

        // Count how many times each author was borrowed by this patron
        for (Loan loan : patron.getLoanHistory()) {

            String author = loan.getBookCopy()
                    .getBook()
                    .getAuthor();

            authorFrequency.put(author,
                    authorFrequency.getOrDefault(author, 0) + 1);
        }

        if (authorFrequency.isEmpty()) {
            return Collections.emptyList();
        }

        // Find most borrowed author
        String favoriteAuthor = null;
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : authorFrequency.entrySet()) {

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                favoriteAuthor = entry.getKey();
            }
        }

        // Recommend books from favorite author
        List<Book> recommendations = new ArrayList<>();

        for (Book book : allBooks) {

            if (book.getAuthor().equals(favoriteAuthor)) {
                recommendations.add(book);
            }
        }

        return recommendations;
    }
}
