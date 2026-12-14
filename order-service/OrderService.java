package orders;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class OrderService {

    private final PriceProvider prices;
    private final OrderRepository repository;

    OrderService(PriceProvider prices, OrderRepository repository) {
        this.prices = prices;
        this.repository = repository;
    }

    Order place(String customer, String item) {
        double price = prices.findPrice(item).orElseThrow(() -> new ItemNotOnMenuException(item));
        Order order = new Order(customer, item, price);
        repository.save(order);
        return order;
    }

    List<Order> findAll() {
        return repository.findAll();
    }
}
