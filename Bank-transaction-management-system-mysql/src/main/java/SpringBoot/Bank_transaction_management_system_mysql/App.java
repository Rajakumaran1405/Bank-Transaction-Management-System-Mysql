package SpringBoot.Bank_transaction_management_system_mysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@ComponentScan(basePackages={"SpringBoot.Bank_transaction_management_system_mysql","Controller","Entity","repository","service"})
@EnableJpaRepositories(basePackages = "repository") // <-- add this
@EntityScan(basePackages = "Entity") 

public class App {

    public static void main(String[] args) {
        SpringApplication.run(
            App.class, args
        );
    }
}
