package menu;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
class MenuService {

    private final MenuRepository repository;

    MenuService(MenuRepository repository) {
        this.repository = repository;
    }

    double getPrice(String item) {
        return repository.findPrice(item).orElseThrow(() -> new ItemNotFoundException(item));
    }

    Map<String, Double> getAll() {
        return repository.findAll();
    }
}
