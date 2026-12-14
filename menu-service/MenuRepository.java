package menu;

import java.util.Map;
import java.util.Optional;

/** Storage abstraction. Swap the implementation (DB, file...) without touching MenuService. */
interface MenuRepository {
    Optional<Double> findPrice(String item);
    Map<String, Double> findAll();
}
