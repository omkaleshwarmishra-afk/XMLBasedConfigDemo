package in.strikes;

import in.strikes.payment.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {
    public void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // get bean by id/name
//        OrderService orderService = (OrderService) context.getBean("orderService");

//
//        OrderService orderService =  context.getBean(OrderService.class);
//
//        OrderService orderService =
//                context.getBean("orderService",OrderService.class);
//
//        orderService.placeOrder();

        UserService user = context.getBean(UserService.class);

        System.out.println(user.getUsername());

    }
}
