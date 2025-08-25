package com.example.bank.backend.controller;

import com.example.bank.backend.dto.TransactionDto;
import com.example.bank.backend.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private TransactionService transactionService;



    @PostMapping
    public ResponseEntity<TransactionDto> createTransaction(@Valid @RequestBody TransactionDto transactionDto){
        TransactionDto cratedTransaction = transactionService.createTransaction(transactionDto);
        return new ResponseEntity<>(cratedTransaction, HttpStatus.CREATED);
    }

}
