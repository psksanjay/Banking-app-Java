package net.javaguides.banking.repositary;

import net.javaguides.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepositary extends JpaRepository<Account, Long> {

}
