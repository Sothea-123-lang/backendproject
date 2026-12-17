package com.example.demo.dto;
import com.example.demo.entity.Account;
import java.math.BigDecimal;

public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {
    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
