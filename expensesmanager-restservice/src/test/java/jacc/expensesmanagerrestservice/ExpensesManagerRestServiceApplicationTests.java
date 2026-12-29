package jacc.expensesmanagerrestservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jacc.expensesmanager.restservice.ExpensesManagerRestServiceApplication;

@SpringBootTest(classes = ExpensesManagerRestServiceApplication.class, properties = {
		"app.security.username=test-user", "app.security.password=test-password" })
class ExpensesManagerRestServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
