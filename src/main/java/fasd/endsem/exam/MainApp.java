package fasd.endsem.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        DemoClass emp = new DemoClass("Sohail", "Developer", 50000, "IT", true);
        session.save(emp);

        tx.commit();
        session.close();

        System.out.println("Updated Data Saved Successfully!");
    }
}
