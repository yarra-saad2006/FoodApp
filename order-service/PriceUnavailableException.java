package orders;

class PriceUnavailableException extends RuntimeException {
    PriceUnavailableException(Throwable cause) {
        super("Menu service is unavailable, please try again later", cause);
    }
}
