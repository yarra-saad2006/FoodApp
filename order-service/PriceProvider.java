package orders;

import java.util.Optional;

/** How orders learn a price. The HTTP call to menu-service is just one implementation. */
interface PriceProvider {
    /** @return the price, or empty if the item doesn't exist. */
    Optional<Double> findPrice(String item);
}
