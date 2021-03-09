/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;

/**
 * @author hoppmann
 *
 */

@SuppressWarnings("unchecked")
public class GeneInfoDB {

	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;





	public GeneInfoDB() {
		configuration = new Configuration().configure("hibernate/hibernateGeneInfoDBSqlite.cfg.xml")
				.addAnnotatedClass(HGMD.class)
				.addAnnotatedClass(OMIM.class)
				.addAnnotatedClass(RefSeqCCDS.class)
				.addAnnotatedClass(HPO.class)
				.addAnnotatedClass(DbNSFP.class);

		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		sf = configuration.buildSessionFactory(registry);
	}



	
	public List<String> getHpoTermList () {
		Session session = sf.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<HPO> root = query.from(HPO.class);
		query.select(root.get("hpoTerm")).distinct(true);
		List<String> hpoTermList = session.createQuery(query).getResultList();
		session.close();
		return hpoTermList;
	}

	
	public List<HPO> getHpoInfoByHpoTerm (String hpoTerm){
		Session session = sf.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<HPO> query = builder.createQuery(HPO.class);
		Root<HPO> root = query.from(HPO.class);
		query.select(root).where(builder.equal(root.get("hpoTerm"), hpoTerm));
		List<HPO> hpoList = session.createQuery(query).getResultList();
		session.close();
		return hpoList;
	}
	
	



	public List<RefSeqCCDS> getRefSeqCcdsInfoByGene(String geneName){
		Session session = sf.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<RefSeqCCDS> query = builder.createQuery(RefSeqCCDS.class);
		Root<RefSeqCCDS> root = query.from(RefSeqCCDS.class);
		query.select(root).where(builder.equal(root.get("geneName"), geneName));
		List<RefSeqCCDS> ccdsList = session.createQuery(query).getResultList();
		session.close();
		return ccdsList;
	}






	public List<HGMD> getHGMDInfoByGene (String geneName) {
		Session session = sf.openSession();
		Query<HGMD> q = session.createQuery("from HGMD where geneName = :geneName");
		q.setParameter("geneName", geneName);
		List<HGMD> hgmdResultList = q.getResultList();
		session.close();
		return hgmdResultList;
	}







	public List<DbNSFP> getdbNSFPInfoByGene (String geneName) {
		Session session = sf.openSession();
		Query<DbNSFP> q = session.createQuery("from DbNSFP where geneName = :geneName");
		q.setParameter("geneName", geneName);
		List<DbNSFP> dbNsfpResultList = q.getResultList();
		session.close();
		return dbNsfpResultList;
	}









	public List<OMIM> getOmimInfoByGene (String geneName) {
		Session session = sf.openSession();
		Query<OMIM> q = session.createQuery("from OMIM where geneName = :geneName");
		q.setParameter("geneName", geneName);
		List<OMIM> omimResultList = q.getResultList();
		session.close();
		return omimResultList;
	}








}
