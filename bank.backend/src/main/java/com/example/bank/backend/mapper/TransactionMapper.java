package com.example.bank.backend.mapper;

import com.example.bank.backend.dto.TransactionDto;
import com.example.bank.backend.entity.Transaction;
import com.example.bank.backend.entity.User;

public class TransactionMapper {

    public static Transaction mapToTransaction(TransactionDto transactionDto, User user){
        return new Transaction(
                null,
                user,
                transactionDto.getTransactionType(),
                transactionDto.getAmount()
        );
    }

    public static TransactionDto mapToTransactionDto(Transaction transaction){
        return new TransactionDto(
                transaction.getUser().getId(),
                transaction.getTransactionType(),
                transaction.getAmount()
        );
    }

}
