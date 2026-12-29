package com.miguelpires.wallet.repository;

import com.miguelpires.wallet.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {

}
