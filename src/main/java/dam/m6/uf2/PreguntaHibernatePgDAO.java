package dam.m6.uf2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PreguntaHibernatePgDAO {

    private final SessionFactory sessionFactory;

    public PreguntaHibernatePgDAO(SessionFactory sessionFactory) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        this.sessionFactory = sessionFactory;
    }

    public void add(Pregunta pregunta) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(pregunta);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public List<Pregunta> getAll() {
        try (Session session = sessionFactory.openSession()) {
            Query<Pregunta> query =
                    session.createQuery("FROM Pregunta", Pregunta.class);
            return query.getResultList();
        }
    }

    public List<Pregunta> getByText(String text) {
        try (Session session = sessionFactory.openSession()) {
            Query<Pregunta> query = session.createQuery(
                    "FROM Pregunta WHERE pregunta LIKE :text",
                    Pregunta.class);
            query.setParameter("text", "%" + text + "%");
            return query.getResultList();
        }
    }
}
