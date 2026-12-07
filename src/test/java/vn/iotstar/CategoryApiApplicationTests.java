package vn.iotstar;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:testdb;MODE=MSSQLServer",
		"storage.location=target/test-uploads" })
class CategoryApiApplicationTests {

	@Test
	void contextLoads() {
	}
}
