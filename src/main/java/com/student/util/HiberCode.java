package com.student.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HiberCode {
    private static SessionFactory sessionfactory=null;
    static {
    	try {
    		sessionfactory  = new Configuration().configure("Hibernate.cfg.xml").buildSessionFactory();
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    public static SessionFactory getSessionFactory() {
    	return sessionfactory;
    }
    
    public static Session getSession() {
    	return sessionfactory.openSession();
    }
    
    
    public static void shutdown() {
    	sessionfactory.close();
    }
}
