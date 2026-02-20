package com.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate {
	
	public static SessionFactory getSessionFactory() {
		
		 Configuration cfg = new Configuration();
		 cfg.configure("swarupa.xml");
		 SessionFactory sf = cfg.buildSessionFactory();
		 return sf;
		
	}

}
