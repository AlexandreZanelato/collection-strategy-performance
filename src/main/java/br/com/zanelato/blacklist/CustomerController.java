package br.com.zanelato.blacklist;

import br.com.zanelato.blacklist.model.Customer;
import br.com.zanelato.blacklist.service.CustomerService;
import br.com.zanelato.blacklist.strategy.BlacklistFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(final CustomerService customerService) {
        this.customerService = Objects.requireNonNull(customerService);
    }

    @GetMapping("{cpf}")
    public ResponseEntity<Customer> getOneCustomer(@PathVariable String cpf) {
        var customer = customerService.loadCustomer(cpf);
        return customer
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{strategy}")
    public ResponseEntity<String> createCustomer(
            @PathVariable String strategy,
            @RequestBody Customer customer) {
        var checker = BlacklistFactory.create(strategy);
        var customerCreated = customerService.saveCustomer(customer, checker);
        return ResponseEntity.ok(customerCreated);
    }

}
