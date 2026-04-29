package fiap.com.br.trip.tools;

import fiap.com.br.trip.model.Restaurant;
import fiap.com.br.trip.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;

import java.util.List;

@RequiredArgsConstructor
public class RestaurantTools {

    private final RestaurantRepository restaurantRepository;

    @Tool(name = "get_restaurants", description = "Get a list of all restaurants by location")
    public List<Restaurant> getRestaurants(String destination) {
        return restaurantRepository.findByLocation(destination);
    }
}
