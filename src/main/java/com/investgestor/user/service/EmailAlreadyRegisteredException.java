package com.investgestor.user.service;

public class EmailAlreadyRegisteredException extends RuntimeException {
    public EmailAlreadyRegisteredException() {
        super("Unable to create an account with the supplied information.");
    }
}
