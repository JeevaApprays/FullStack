package com.examly.springapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// add these two imports:
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication(
    // disable DataSource and HibernateJpa so no DB is required
    exclude = {
      DataSourceAutoConfiguration.class,
      HibernateJpaAutoConfiguration.class
    }
)
public class PetAdoptionManagementSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetAdoptionManagementSystemApplication.class, args);
    }
}
