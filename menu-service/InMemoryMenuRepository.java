package menu;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
class InMemoryMenuRepository implements MenuRepository {

    private final Map<String, Double> prices = new ConcurrentHashMap<>(
            Map.of("pizza", 120.0, "burger", 90.0));

    @Override
    public Optional<Double> findPrice(String item) {
        return Optional.ofNullable(prices.get(item));
    }

    @Override
    public Map<String, Double> findAll() {
        return Map.copyOf(prices);
    }
}
