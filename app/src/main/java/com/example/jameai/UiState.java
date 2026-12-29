package com.example.jameai;

/** State of an online operation, observed by the screens through LiveData. */
public class UiState {

    public static final int LOADING = 0;
    public static final int SUCCESS = 1;
    public static final int ERROR = 2;

    private final int status;
    private final String message;

    private UiState(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public static UiState loading() {
        return new UiState(LOADING, "");
    }

    public static UiState success(String message) {
        return new UiState(SUCCESS, message);
    }

    public static UiState error(String message) {
        return new UiState(ERROR, message);
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}