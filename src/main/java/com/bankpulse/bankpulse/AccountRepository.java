package com.bankpulse.bankpulse.repository;

import com.bankpulse.bankpulse.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}