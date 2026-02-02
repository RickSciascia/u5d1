package ricksciascia.u5d1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ricksciascia.u5d1.entities.Drink;
import ricksciascia.u5d1.entities.Pizza;
import ricksciascia.u5d1.entities.Topping;

@Configuration
public class Config {
    @Bean
    public Pizza getPizzaBianca() {
        return new Pizza("Pizza Bianca",800,4.00);
    }

    @Bean(name = "getAcqua")
    public Drink getAcqua() {
        return new Drink("Acqua 500ml",0,1.5);
    }

    @Bean(name = "getCocaCola")
    public Drink getCocaCola() {
        return new Drink("Coca-Cola 500ml",250,3.5);
    }

    @Bean(name = "getPomodoro")
    public Topping getTopping() {
        return new Topping("Pomodoro",150,0.5);
    }

    @Bean(name = "getMozzarella")
    public Topping getMozzarella() {
        return new Topping("Mozzarella",350,0.5);
    }

    @Bean(name = "getFunghi")
    public Topping getFunghi() {
        return new Topping("Funghi",150,1.5);
    }

    @Bean(name = "getSalsiccia")
    public Topping getSalsiccia() {
        return new Topping("Salsiccia",300,2.0);
    }
}
