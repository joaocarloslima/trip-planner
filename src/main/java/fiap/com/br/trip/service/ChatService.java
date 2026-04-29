package fiap.com.br.trip.service;

import fiap.com.br.trip.model.Activity;
import fiap.com.br.trip.repository.ReservationRepository;
import fiap.com.br.trip.repository.RestaurantRepository;
import fiap.com.br.trip.tools.ReservationTools;
import fiap.com.br.trip.tools.RestaurantTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private final ChatClient chatClient;

    private final PromptTemplate promptTemplate = new PromptTemplate("""
            Crie uma lista de sugestões de atividades divertidas para fazer em {destination}.
            Forneça o título da atividade, descrição, tipo e duração em minutos.
            Os tipos válidos são: MUSEUM, PARK, RESTAURANT, SHOPPING, HOTEL, NATURE.
            Quando for indicar restaurante, use os dados obtidos em get_restaurants para indicar restaurantes da cidade de destino.
            Gere no máximo 5 atividades.
    """);
    private final RestaurantRepository restaurantRepository;
    private final ReservationRepository reservationRepository;

    public ChatService(ChatClient.Builder builder, RestaurantRepository restaurantRepository, ReservationRepository reservationRepository) {
        this.chatClient = builder.build();
        this.restaurantRepository = restaurantRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<Activity> generatePlan(String destination) {
        return chatClient
                .prompt(promptTemplate.create(Map.of("destination", destination)))
                .tools(new RestaurantTools(restaurantRepository))
                .call()
                .entity(new ParameterizedTypeReference<List<Activity>>() {});
    }

    public String sendReservationMessage(String message){
        return chatClient.prompt()
                .system("Você é um agendador de reservas de restaurantes. Recebe mensagens com os dados da reserva e salva no banco de dados usando a ferramenta make_reservation.")
                .user(message)
                .tools(new ReservationTools(reservationRepository))
                .call()
                .content();

    }
}
