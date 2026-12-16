package com.gopal.fooddonation;
import org.junit.jupiter.api.Test;import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:food;MODE=MySQL","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","app.jwt.secret=test-only-secret-at-least-32-bytes-long","app.admin.password=test-admin-password"}) class ApplicationTest { @Test void contextLoads(){} }
