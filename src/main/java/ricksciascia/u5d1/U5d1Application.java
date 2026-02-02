package ricksciascia.u5d1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ricksciascia.u5d1.entities.MenuLista;
import ricksciascia.u5d1.entities.Pizza;

@SpringBootApplication
public class U5d1Application {

	public static void main(String[] args) {
        SpringApplication.run(U5d1Application.class, args);

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U5d1Application.class);

        Pizza p1 = ctx.getBean("getPizza", Pizza.class);
        Pizza p2 = ctx.getBean("getBoscaiola", Pizza.class);
        System.out.println(p1);
        System.out.println(p2);
        MenuLista m1 = ctx.getBean("menu", MenuLista.class);
        System.out.println(m1);
	}

}
