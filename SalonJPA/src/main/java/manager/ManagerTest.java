package manager;

// ManagerTest.java

import jakarta.persistence.EntityManager;
import model.Uloga;

public class ManagerTest {
	
	public Uloga saveUloga (String naslov) {
		try {
			EntityManager em = JPAUtils.getEntityManager();
			
			Uloga u = new Uloga();
			u.setNazivUloge(naslov);
			em.getTransaction().begin();
			em.persist(u);
			em.getTransaction().commit();
			
			return u;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

//    public static void main(String[] args) {
//        
//        ManagerTest mt = new ManagerTest();
//        
//        Uloga u = mt.saveUloga("frizer");
//        System.out.println(u);
//    	
//    }
}