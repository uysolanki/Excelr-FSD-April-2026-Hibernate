package com.excelr.ExcelRMay2026BatchHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.excelr.ExcelRMay2026BatchHibernate.entity.Student;

public class AppForSave   //Insert
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure();		//default consider "hibernate.cfg.xml"
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
    
    	Session session1=factory.openSession();
    	Transaction tx=session1.beginTransaction();//DML operations
    	
    	Student s1=new Student();
    	s1.setPer(80.0);
    	s1.setSname("Virat");
    	
    	
    	Student s2=new Student();
    	s2.setPer(85.0);
    	s2.setSname("Rahul");
    	
    	
    	Student s3=new Student();
    	s3.setPer(90.0);
    	s3.setSname("Rohit");
    	session1.save(s1);  //passed the object  
    	session1.save(s2); 
    	session1.save(s3); 
    	tx.commit();
    	
    	
    	
    	session1.close();
    	factory.close();

    }
}
