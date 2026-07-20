package com.sts.boot.client.controller;

import com.sts.boot.client.model.account.AccountRequest;
import com.sts.boot.client.model.account.AccountResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpClient;
import java.util.List;

@RestController
@RequestMapping("/account-client")
public class AccountClientController {

    private final RestTemplate restTemplate;

    public AccountClientController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    @GetMapping
    public List<AccountResponse> getAllAccounts() {
        String url = "http://localhost:8080/account"; // Replace with the actual URL of the AccountController
        return restTemplate.getForObject(url, List.class);
    }

    @PostMapping
    public AccountResponse save(@RequestBody AccountRequest accountRequest) {
        ResponseEntity<AccountResponse> responseEntity = restTemplate.exchange(
                "http://localhost:8080/account",
                HttpMethod.POST,
                new HttpEntity<>(accountRequest),
                AccountResponse.class
        );
        return responseEntity.getBody();
    }

}
