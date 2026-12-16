package com.example.stationerystore.exception;

public class InvalidDataException extends RuntimeException {

    private final String fieldName;
    private final String reason;

    public InvalidDataException(String fieldName, String reason) {
        super(String.format("Некорректное значение поля '%s': %s", fieldName, reason));
        this.fieldName = fieldName;
        this.reason = reason;
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getReason() {
        return reason;
    }
}