package com.akanksh.banking_api.model;

public enum TransactionType {
    DEPOSIT,       // money coming IN to account
    WITHDRAW,      // money going OUT from account
    TRANSFER_IN,   // received from another account
    TRANSFER_OUT   // sent to another account
}
