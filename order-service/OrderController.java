package orders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
class OrderController {

    private final OrderService service;

    OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    String order(@RequestParam String customer, @RequestParam String item) {
        Order order = service.place(customer, item);
        return "Order for " + order.item() + " costs " + order.price() + " EGP";
    }

    @GetMapping
    List<Order> list() {
        return service.findAll();
    }
}
