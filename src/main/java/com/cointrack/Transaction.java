package com.cointrack;

import java.time.LocalDate;

public record Transaction(TransactionType type, double quantity, double priceAtTime, LocalDate date) {
}


