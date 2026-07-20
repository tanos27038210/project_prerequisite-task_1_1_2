import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        //получаем бин HelloWorld дважды
        HelloWorld beanWorld1 = (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld beanWorld2 = (HelloWorld) applicationContext.getBean("helloworld");

        //Получаем бин Cat дважды
        Cat beanCat1 = (Cat) applicationContext.getBean("cat");
        Cat beanCat2 = (Cat) applicationContext.getBean("cat");

        System.out.println(beanWorld1 == beanWorld2);
        System.out.println(beanCat1 == beanCat2);

    }
}