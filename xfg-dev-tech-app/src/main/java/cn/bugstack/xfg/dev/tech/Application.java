package cn.bugstack.xfg.dev.tech;


import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author 丨一
 * @version 1.0
 * @title Application
 * @description:
 * @date 2025/11/5 下午3:08
 */


@Configurable
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        
    }
}
