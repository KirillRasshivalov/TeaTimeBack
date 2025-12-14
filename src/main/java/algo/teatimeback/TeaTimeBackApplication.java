package algo.teatimeback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({DataBaseConfig.class})
public class TeaTimeBackApplication {

    public static void main(String[] args) {

        SpringApplication.run(TeaTimeBackApplication.class, args);
    }

}
