package fiap.com.br.trip.views;


import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.theme.lumo.LumoIcon;
import fiap.com.br.trip.model.Activity;
import fiap.com.br.trip.model.ActivityType;

public class CardActivity extends Card {

    public CardActivity(Activity activity) {
        var content = new Paragraph(activity.getDescription());
        add(content);
        setTitle(activity.getTitle());
        setMedia(getIconType(activity.getType()));

        Badge badge = new Badge(activity.getDurationInMinutes() + " min");
        badge.addThemeVariants(BadgeVariant.SUCCESS);
        setHeaderSuffix(badge);

        addThemeVariants(CardVariant.HORIZONTAL);

    }

    private Component getIconType(ActivityType type) {
        return switch (type) {
            case MUSEUM -> VaadinIcon.CAMERA.create();
            case HOTEL -> VaadinIcon.BUILDING.create();
            case NATURE -> VaadinIcon.INFO.create();
            case RESTAURANT -> VaadinIcon.CUTLERY.create();
            case SHOPPING -> VaadinIcon.CART.create();
            case PARK -> VaadinIcon.CAR.create();
            default -> VaadinIcon.QUESTION.create();
        };
    }
}
