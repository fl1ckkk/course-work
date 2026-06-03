package ua.opnu.labwork2.exception;

// Створюємо власний виняток для помилок 404
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
