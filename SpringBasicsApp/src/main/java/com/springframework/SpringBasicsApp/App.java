package com.springframework.SpringBasicsApp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springframework.Entity.Alien;

public class App {
  public static void main(String[] args) {
//    System.out.println("Hello World!");
	  
//  	In core java we create object 
//		Alien aInAlien = new Alien();
//		If developer create that object , he has to take the responsibility
//		but in Spring boot you can tell spring framework to create and maintain the Object
//		Using ApplicationContext is the central container in the Spring Framework.
  	
  	
//  	Since we make use of Spring 
//  	We need to manually confirgure the system
//  	example Car -> manufactured in -> Factory
//  	Like that for every bean , there is a bean factory to look up 
//  	
//  	BeanFactory factory = new XmlBeanFactory(new FileSystemResource("spring.xml"));
//
//  	Alien alien = (Alien) factory.getBean("alien");
//  			
//  	Earlier bean was configured by giving file Path.
//  	
//  	Create a new ClassPathXmlApplicationContext, loading the definitions
// 	    from the given XML file and automatically refreshing the context.
// 	    It takes the location as input means file name
// 	    
// 	    
// 	    ClassPathXmlApplicationContext Constructor
// 	    @param configLocations array of resource locations
// 	    * @param refresh whether to automatically refresh the context,
// 	    * loading all bean definitions and creating all singletons.
// 	    * Alternatively, call refresh manually after further configuring the context.
      ApplicationContext context =
              new ClassPathXmlApplicationContext("spring.xml");

      Alien alien = context.getBean("alien", Alien.class);
      alien.code();


//      This is for Object creation using scope
      
//      Alien alien1 = (Alien)context.getBean("alien");
//      alien.code();

  }
}
