package menu;

class ItemNotFoundException extends RuntimeException {
    ItemNotFoundException(String item) {
        super("'" + item + "' is not on the menu");
    }
}
