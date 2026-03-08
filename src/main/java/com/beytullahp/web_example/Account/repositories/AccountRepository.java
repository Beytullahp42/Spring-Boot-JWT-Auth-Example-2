package com.beytullahp.web_example.Account.repositories;

import com.beytullahp.web_example.Account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    @Query("SELECT a FROM Account a WHERE a.username = :identifier OR a.email = :identifier OR a.phone = :identifier")
    Optional<Account> findByIdentifier(@Param("identifier") String identifier);
}