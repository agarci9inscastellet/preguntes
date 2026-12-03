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

    public List<Pregunta> getAll() {
        /**
         * EXERCICI 5: Implementa el mètode getAll() per recuperar totes les preguntes de la base de dades utilitzant Hibernate i retornar-les com una llista d'objectes Pregunta.
         * 1. Obre una sessió amb el sessionFactory.    
         * 2. Crea una consulta per obtenir totes les preguntes.
         * 3. Executa la consulta i obté una llista d'objectes Pregunta.
         * 4. Retorna la llista de preguntes.   
         */
        return null; // retorna la llista de preguntes obtinguda de la base de dades
    }

    public void add(Pregunta pregunta) {

        /***
         * EXERCICI 6: Implementa el mètode add() per afegir una nova pregunta a la base de dades utilitzant Hibernate.
         * 1. Obre una sessió amb el sessionFactory.
         * 2. Inicia una transacció.
         * 3. Guarda l'objecte Pregunta a la base de dades.             
         */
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
