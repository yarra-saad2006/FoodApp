package menu;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/menu")
class MenuController {

    private final MenuService service;

    MenuController(MenuService service) {
        this.service = service;
    }

    @GetMapping
    Map<String, Double> all() {
        return service.getAll();
    }

    @GetMapping("/price")
    double price(@RequestParam String item) {
        return service.getPrice(item);
    }
}
