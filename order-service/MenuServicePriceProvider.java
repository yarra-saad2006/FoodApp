package orders;

import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Component
class MenuServicePriceProvider implements PriceProvider {

    private final RestClient menuClient;

    MenuServicePriceProvider(RestClient menuClient) {
        this.menuClient = menuClient;
    }

    @Override
    public Optional<Double> findPrice(String item) {
        try {
            return Optional.ofNullable(menuClient.get()
                    .uri(u -> u.path("/menu/price").queryParam("item", item).build())
                    .retrieve()
                    .body(Double.class));
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        } catch (ResourceAccessException e) {
            throw new PriceUnavailableException(e);
        }
    }
}
