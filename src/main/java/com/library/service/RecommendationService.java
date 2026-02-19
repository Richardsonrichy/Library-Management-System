package com.library.service;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Patron;
import com.library.strategy.RecommendationStrategy;

import java.util.Collection;
import java.util.List;

public class RecommendationService {

    private RecommendationStrategy strategy;

    public RecommendationService(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    // Allow changing strategy at runtime
    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Book> getRecommendations(Patron patron,
                                         Collection<Book> allBooks,
                                         Collection<Loan> allLoans) {

        if (strategy == null) {
            throw new IllegalStateException("Recommendation strategy not set");
        }

        return strategy.recommend(patron, allBooks, allLoans);
    }
}

