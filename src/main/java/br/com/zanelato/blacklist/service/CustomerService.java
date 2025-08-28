package br.com.zanelato.blacklist.service;

import br.com.zanelato.blacklist.model.Customer;
import br.com.zanelato.blacklist.repository.CustomerRepository;
import br.com.zanelato.blacklist.strategy.BlacklistChecker;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(final CustomerRepository customerRepository) {
        this.customerRepository = Objects.requireNonNull(customerRepository);
    }

    public Optional<Customer> loadCustomer(final String cpf) {
        return customerRepository.findById(cpf);
    }

    public String saveCustomer(
            final Customer customer,
            final BlacklistChecker blacklistChecker)
    {
        if (blacklistChecker.isBlocked(customer.getCpf())) {
            return "CPF está na blacklist!";
        }

        if (loadCustomer(customer.getCpf()).isEmpty()) {
            customerRepository.save(customer);
        }
        return "Cliente cadastrado";
    }

}
