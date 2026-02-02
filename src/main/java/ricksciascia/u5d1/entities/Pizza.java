package ricksciascia.u5d1.entities;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;


public class Pizza extends Menu{
    public Pizza(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }
}
