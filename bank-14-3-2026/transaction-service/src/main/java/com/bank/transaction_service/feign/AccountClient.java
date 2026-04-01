package com.bank.transaction_service.feign;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {

    @PutMapping("/account/updateBalance/{id}/{amount}")
    String updateBalance(@PathVariable Long id,
                         @PathVariable double amount);
}
