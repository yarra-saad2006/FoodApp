package orders;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class OrderExceptionHandler {

    @ExceptionHandler(ItemNotOnMenuException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    String badItem(ItemNotOnMenuException e) {
        return e.getMessage();
    }

    @ExceptionHandler(PriceUnavailableException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    String menuDown(PriceUnavailableException e) {
        return e.getMessage();
    }
}
