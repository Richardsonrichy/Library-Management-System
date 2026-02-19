package com.library.service;

import com.library.model.*;

import java.util.*;

public class BranchService {

    private final Map<String, Branch> branches;

    public BranchService() {
        this.branches = new HashMap<>();
    }

    // ====================================================
    // Branch Registration
    // ====================================================

    public void addBranch(Branch branch) {
        branches.put(branch.getBranchId(), branch);
    }

    public Branch getBranch(String branchId) {
        Branch branch = branches.get(branchId);

        if (branch == null) {
            throw new IllegalArgumentException("Branch not found");
        }

        return branch;
    }

    public Collection<Branch> getAllBranches() {
        return branches.values();
    }

    // ====================================================
    // Add Book Copy To Branch
    // ====================================================

    public void addBookCopy(String branchId, BookCopy copy) {
        Branch branch = getBranch(branchId);
        branch.addBookCopy(copy);
    }

    // ====================================================
    // Transfer Book Between Branches
    // ====================================================

    public void transferBook(String sourceBranchId,
                             String targetBranchId,
                             String isbn) {

        Branch source = getBranch(sourceBranchId);
        Branch target = getBranch(targetBranchId);

        BookCopy copy = source.findAvailableCopy(isbn);

        if (copy == null) {
            throw new IllegalStateException(
                    "No available copy to transfer for ISBN: " + isbn);
        }

        // Remove from source
        source.removeBookCopy(copy);

        // Add to target
        target.addBookCopy(copy);

        System.out.println("Transferred book (ISBN: "
                + isbn + ") from "
                + sourceBranchId + " to "
                + targetBranchId);
    }
}
