package br.com.zanelato.blacklist.repository;

import br.com.zanelato.blacklist.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
