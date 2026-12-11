package se.synergy.webbshop.service;

// Används för att returnera antingen ett värde eller ett felmeddelande.
public record Result<T>(boolean success, T value, String error) {

    public static <T> Result<T> ok(T value) {
        return new Result<>(true, value, null);
    }

    public static <T> Result<T> fail(String error) {
        return new Result<>(false, null, error);
    }
}
