package com.text;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;


public class test1 {

	public static void main(String[] args) 
	{
		Resource rs=new ClassPathResource("applicationcontext.xml");
		BeanFactory bn=new XmlBeanFactory(rs);
		employee1 e=(employee1)bn.getBean("emp");
		e.disp();
		

	}

}
