package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Student student = context.getBean(Student.class);
        Teacher bean = context.getBean(Teacher.class);
        bean.showRoll();
        student.show();
        bean.showTeacher();
        System.out.println( "Hello World!" );
    }
}