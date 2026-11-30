package quickkart.util;

import quickkart.exception.ValidationException;

public class InputValidator {

    // Validates that the input is a positive whole number
    public static int positiveInteger(String value, String field)
            throws ValidationException {

        try {
            int number = Integer.parseInt(value.trim());

            if (number <= 0) {
                throw new ValidationException(field + " must be positive.");
            }

            return number;

        } catch (NumberFormatException e) {
            throw new ValidationException(field + " must be a whole number.");
        }
    }

    // Validates that the price is not negative
    public static double positivePrice(String value)
            throws ValidationException {

        try {
            double price = Double.parseDouble(value.trim());

            if (price < 0) {
                throw new ValidationException("Price cannot be negative.");
            }

            return price;

        } catch (NumberFormatException e) {
            throw new ValidationException("Enter a valid price.");
        }
    }
}