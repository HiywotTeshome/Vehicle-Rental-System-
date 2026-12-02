package vehiclerental;

public class InvalidRentalException extends Exception {


        public InvalidRentalException(String message) {
            super(message);
        }

        @Override
        public String getMessage() {
            return "Invalid Rental Operation: " + super.getMessage();
        }

        public void logError() {
            System.out.println("Error logged: " + getMessage());
        }
    }


