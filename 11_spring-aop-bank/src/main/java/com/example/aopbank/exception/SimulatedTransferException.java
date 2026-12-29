package com.example.aopbank.exception;

public class SimulatedTransferException extends RuntimeException {

    public SimulatedTransferException() {
        super("Simulated failure after debit");
    }
}
