package com.client;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.model.Employee;
import com.model.Student;

public class Test {

	public static void main(String[] args) {
		Resource recource =new ClassPathResource("Spring.xml");
		BeanFactory bf =new XmlBeanFactory(recource);
		
		Student s = (Student)bf.getBean("stu");
		System.out.println(s);
		
		Employee e = (Employee)bf.getBean("emp");
		System.out.println(e);
		
		ApplicationContext apc = new ClassPathXmlApplicationContext("Spring.xml");
		Student st = (Student)apc.getBean("stu");
    	System.out.println(s);
    	
    	Employee em =(Employee) apc.getBean("emp");
	}

}
