package com.excelr.ExcelRMay2026BatchHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.excelr.ExcelRMay2026BatchHibernate.entity.Student;

public class AppForLoad   //Insert
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure();		//default consider "hibernate.cfg.xml"
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
    
    	Session session1=factory.openSession();// cache is flushed
    	
    	Student stud1=session1.load(Student.class, 1);// will it query the db?
    	 											  // No
    												  //proof : no select query will show on the console
    	System.out.println("Hi");
    	System.out.println(stud1.getRno());			 // will it query the db?	
    												// No
		  											//proof : no select query will show on the console
    	
    	System.out.println("bye");
    	System.out.println(stud1.getSname());		 // will it query the db?
    												// Yes
													//proof : select query will show on the console
    	
    	
    	Student stud2=session1.load(Student.class, 1); 
    	
    	
    	System.out.println(stud1==stud2);            //true
    	
    	Student stud3=session1.load(Student.class, 16);
    	System.out.println(stud3);
    	
    	session1.close();							//No
    	factory.close();							//proof : no select query

    }
}
