
package com.mycompany.coursework;


import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String memberId;
    private final String name;
    private final List<Loan> loans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Loan> getLoans() { return loans; }

    @Override
    public String toString() {
        return "Member[ID=" + memberId + ", Name=" + name + "]";
    }

}

