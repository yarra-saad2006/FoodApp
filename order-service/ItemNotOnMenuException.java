package orders;

class ItemNotOnMenuException extends RuntimeException {
    ItemNotOnMenuException(String item) {
        super("Error: '" + item + "' is not on the menu");
    }
}
