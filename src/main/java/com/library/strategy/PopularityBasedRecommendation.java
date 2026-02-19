package com.library.strategy;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Patron;

import java.util.*;

public class PopularityBasedRecommendation implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Patron patron,
                                Collection<Book> allBooks,
                                Collection<Loan> allLoans) {

        Map<Book, Integer> bookFrequency = new HashMap<>();

        // Count how many times each book was borrowed
        for (Loan loan : allLoans) {

            Book book = loan.getBookCopy().getBook();

            bookFrequency.put(book,
                    bookFrequency.getOrDefault(book, 0) + 1);
        }

        // Sort books by frequency (descending)
        List<Map.Entry<Book, Integer>> sorted =
                new ArrayList<>(bookFrequency.entrySet());

        sorted.sort((a, b) -> b.getValue() - a.getValue());

        // Collect top books
        List<Book> recommendations = new ArrayList<>();

        for (Map.Entry<Book, Integer> entry : sorted) {
            recommendations.add(entry.getKey());
        }

        return recommendations;
    }
}

