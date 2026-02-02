package ricksciascia.u5d1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ricksciascia.u5d1.entities.Drink;
import ricksciascia.u5d1.entities.MenuLista;
import ricksciascia.u5d1.entities.Pizza;
import ricksciascia.u5d1.entities.Topping;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class Config {
    @Bean(name = "getPizza")
    public Pizza getPizza() {
        ArrayList<Topping> listaIng = new ArrayList<Topping>();
        listaIng.add(getPomodoro());
        listaIng.add(getMozzarella());
        return new Pizza("Pizza Margherita",800,4.00, listaIng);
    }
    @Bean(name = "getBoscaiola")
    public Pizza getBoscaiola() {
        ArrayList<Topping> listaIng = new ArrayList<>();
        listaIng.add(getFunghi());
        listaIng.add(getSalsiccia());
        listaIng.add(getMozzarella());
        return new Pizza("Pizza Boscaiola",1400,8,listaIng);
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
    public Topping getPomodoro() {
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

    @Bean
    public MenuLista menu() {
        ArrayList<Pizza> pizze = new ArrayList<>();
        pizze.add(getPizza());
        pizze.add(getBoscaiola());
        ArrayList<Drink> drink = new ArrayList<>();
        drink.add(getAcqua());
        drink.add(getCocaCola());
        ArrayList<Topping> ingredienti = new ArrayList<>();
        ingredienti.add(getPomodoro());
        ingredienti.add(getMozzarella());
        ingredienti.add(getFunghi());
        ingredienti.add(getSalsiccia());
        return new MenuLista(pizze,drink,ingredienti);
    }
}
