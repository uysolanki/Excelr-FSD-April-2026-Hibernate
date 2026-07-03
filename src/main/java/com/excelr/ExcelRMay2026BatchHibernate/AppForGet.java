package com.excelr.ExcelRMay2026BatchHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.excelr.ExcelRMay2026BatchHibernate.entity.Student;

public class AppForGet   //Insert
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure();		//default consider "hibernate.cfg.xml"
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
    
    	Session session1=factory.openSession();// cache is flushed
    	
    	Student stud1=session1.get(Student.class, 1);// will it query the db?
    	System.out.println("Hi");
    	System.out.println(stud1);					 // Yes
    												 //proof : select query will show on the console
    	
    	Student stud2=session1.get(Student.class, 1); // will it query the db?
    	System.out.println(stud1==stud2);
    	
    	Student stud3=session1.get(Student.class, 16);
    	System.out.println(stud3);
    	session1.close();							//No
    	factory.close();							//proof : no select query

    }
}
