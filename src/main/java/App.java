import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // HelloWorld beans (singleton by default)
        HelloWorld hello1 = context.getBean("helloWorld", HelloWorld.class);
        HelloWorld hello2 = context.getBean("helloWorld", HelloWorld.class);
        System.out.println("HelloWorld beans are same? " + (hello1 == hello2));

        // Cat beans (prototype)
        Cat cat1 = context.getBean("cat", Cat.class);
        Cat cat2 = context.getBean("cat", Cat.class);
        System.out.println("Cat beans are same? " + (cat1 == cat2));
    }
}