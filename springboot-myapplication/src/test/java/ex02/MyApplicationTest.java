package ex02;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.ApplicationContext;

import ex01.MyComponent;

@org.springframework.context.annotation.ComponentScan
@SpringBootConfiguration
public class MyApplicationTest {
	
	public void testMyComponentNotNull(ApplicationContext applicationContext) {
		MyComponent myComponent = applicationContext.getBean("MyComponent", MyComponent.class);
	}

}
