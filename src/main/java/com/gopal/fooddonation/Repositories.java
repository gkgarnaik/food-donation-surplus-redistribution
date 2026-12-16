package com.gopal.fooddonation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
interface Accounts extends JpaRepository<Account,Long>{Optional<Account> findByEmail(String email);}
interface Donations extends JpaRepository<Donation,Long>{}
