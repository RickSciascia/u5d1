package ricksciascia.u5d1.entities;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;


public class Pizza extends Menu{
    private List<Topping> listaIngredienti;
    public Pizza(String nome, int calorie, double prezzo , List<Topping> listaIngredienti) {
        super(nome, calorie, prezzo);
        this.listaIngredienti = listaIngredienti;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                " " + super.getNome() + " " + super.getCalorie() + " " + super.getPrezzo() + " " +
                "listaIngredienti=" + listaIngredienti +
                '}';
    }
}
