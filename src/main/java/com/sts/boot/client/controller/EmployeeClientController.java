package com.sts.boot.client.controller;

import com.sts.boot.client.model.employee.EmployeeRequest;
import com.sts.boot.client.model.employee.EmployeeResponse;
import com.sts.boot.client.model.employee.EmployeeUpdateRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequestMapping("/employee-client")
public class EmployeeClientController {

    @Value("${employee.service.url}")
    private String url;

    private final WebClient webClient;

    public EmployeeClientController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping
    public List<EmployeeResponse> getAllEmps() {

        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<EmployeeResponse>>() {
                })
                .block();
    }

    @GetMapping("{empId}")
    public EmployeeResponse getEmpById(@PathVariable("empId") int empId) {
        return webClient.get()
                .uri(url + "/{empId}", empId)
                .retrieve()
                .bodyToMono(EmployeeResponse.class)
                .block();
    }

    @PostMapping
    public EmployeeResponse save(@RequestBody EmployeeRequest employeeRequest) {

        return webClient.post()
                .uri(url)
                .bodyValue(employeeRequest)
                .retrieve()
                .bodyToMono(EmployeeResponse.class)
                .block();
    }

    @PutMapping
    public EmployeeResponse update(@RequestBody EmployeeUpdateRequest request) {
        return webClient.put()
                .uri(url)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(EmployeeResponse.class)
                .block();
    }

    @DeleteMapping("{empId}")
    public EmployeeResponse delete(@PathVariable("empId") int empId) {
        return webClient.delete()
                .uri(url + "/{empId}", empId)
                .retrieve()
                .bodyToMono(EmployeeResponse.class)
                .block();
    }

}
