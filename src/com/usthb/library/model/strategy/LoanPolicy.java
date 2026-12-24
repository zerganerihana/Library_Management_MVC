package com.usthb.library.model.strategy;

import com.usthb.library.model.loan.Member;

public interface LoanPolicy {
	int maxLoanDays(Member member);
    int maxActiveLoans(Member member);

}
