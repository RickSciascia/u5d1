package ricksciascia.u5d1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public abstract class Menu {
    private String nome;
    private int calorie;
    private double prezzo;


    @Override
    public String toString() {
        return "Menu{" +
                "nome='" + nome + '\'' +
                ", calorie=" + calorie +
                ", prezzo=" + prezzo +
                '}';
    }
}
