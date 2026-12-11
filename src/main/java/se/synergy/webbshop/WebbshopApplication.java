package se.synergy.webbshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.service.CartService;
import se.synergy.webbshop.service.OrderService;

@SpringBootApplication
public class WebbshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebbshopApplication.class, args);
    }

    @Bean
    public Store store() {
        return Store.withSampleData();
    }

    @Bean
    public CartService cartService(Store store) {
        return new CartService(store);
    }

    @Bean
    public OrderService orderService(Store store) {
        return new OrderService(store);
    }
}
