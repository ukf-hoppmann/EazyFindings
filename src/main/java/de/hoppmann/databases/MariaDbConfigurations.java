package de.hoppmann.databases;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerAnnotation;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerGene;
import de.hoppmann.databases.dataDB.panels.Disease;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.dataDB.reportSniplets.GeneSniplet;
import de.hoppmann.databases.dataDB.reportSniplets.PhenotypeSniplet;
import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.AnnotationNotes;
import de.hoppmann.databases.dataDB.variants.Variant;

public class MariaDbConfigurations {

	
	static protected Configuration configuration;
	static protected ServiceRegistry registry;
	static protected SessionFactory sessionFactory;
	static protected Session session;
	
	public MariaDbConfigurations() {}
	
	
	public static void prepareConfigurations (String configurationXmlPath) {
		configuration = new Configuration().configure(configurationXmlPath)
				.addAnnotatedClass(Disease.class)
				.addAnnotatedClass(Panel.class)
				.addAnnotatedClass(GeneSniplet.class)
				.addAnnotatedClass(PhenotypeSniplet.class)
				.addAnnotatedClass(Variant.class)
				.addAnnotatedClass(Annotation.class)
				.addAnnotatedClass(AnnotationNotes.class)
				.addAnnotatedClass(User.class)
				.addAnnotatedClass(FilterInfo.class)
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(PrimerGene.class)
				.addAnnotatedClass(PrimerAnnotation.class)
				.addAnnotatedClass(ClinicalInfo.class);

		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		sessionFactory = configuration.buildSessionFactory(registry);
		session = sessionFactory.openSession();
	}
	
	
	
}
