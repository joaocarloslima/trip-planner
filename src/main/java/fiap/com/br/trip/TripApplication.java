package fiap.com.br.trip;

import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;

@SpringBootApplication
@StyleSheet(Lumo.STYLESHEET)
public class TripApplication implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(TripApplication.class, args);
    }
}
