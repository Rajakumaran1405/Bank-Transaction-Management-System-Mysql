package Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import Entity.Account;
import service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Account create(@RequestBody Account account) {
        return service.createAccount(account);
    }

    @PostMapping("/{id}/deposit")
    public Map<String, Object> deposit(
            @PathVariable Long id,
            @RequestParam double amount) {

        Account acc = service.deposit(id, amount);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Deposit successful");
        response.put("accountId", acc.getId());
        response.put("balance", acc.getBalance());
        response.put("lastTransactionType", acc.getLastTransactionType());
        response.put("lastTransactionAmount", acc.getLastTransactionAmount());

        return response;
    }

    @PostMapping("/{id}/withdraw")
    public Map<String, Object> withdraw(
            @PathVariable Long id,
            @RequestParam double amount) {

        Account acc = service.withdraw(id, amount);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Withdrawal successful");
        response.put("accountId", acc.getId());
        response.put("balance", acc.getBalance());
        response.put("lastTransactionType", acc.getLastTransactionType());
        response.put("lastTransactionAmount", acc.getLastTransactionAmount());

        return response;
    }

    @GetMapping("/{id}/balance")
    public Map<String, Object> balance(@PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();
        response.put("accountId", id);
        response.put("balance", service.getBalance(id));

        return response;
    }
}
