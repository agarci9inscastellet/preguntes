package dam.m6.uf2;

import java.sql.Connection;
import java.sql.SQLException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Controller {
	Connection conn;
	SessionFactory sessionFactory;

	public static void main(String[] args) { 
		System.out.println("Current directory (aquí heu de posar el XML): " + System.getProperty("user.dir"));
		Controller controller = new Controller();
		controller.init();
	}

	private void init() {
		/**
		 * Connexió JDBC  
		 * 
		 * EXERCICI 1: 
		 * Aconsegueix una connexió a la base de dades 
		 * utilitzant la classe ConnectionManager.
		 * 
		 * Crea una instància de PreguntaPgDAO amb la connexió establerta.
		 */
		PreguntaPgDAO preguntaPgDAO = null;//SUBSTITUEIX AQUESTA LÍNIA AMB EL CÒDIGO PER ACREAR LA CONNEXIÓ I EL DAO

		
		/**
		 * 
		 * CONNEXIÓ HIBERNATE
		 * 
		 * EXERCICI 4: Aconsegueix una instància de SessionFactory utilitzant la configuració d'Hibernate.
		 * Crea una instància de PreguntaHibernatePgDAO amb la SessionFactory establerta.
		 */

		PreguntaHibernatePgDAO preguntaHibernatePgDAO = null; //SUBSTITUEIX AQUESTA LÍNIA AMB EL CÒDIGO PER ACREAR EL DAO HIBERNATE


		MainView mainView = new MainView();

		int option;
		do {
			option = mainView.mainMenu();
			switch (option) {
				case 1:
					mainView.showPreguntes(preguntaPgDAO.getAll());
					break;
				case 2:
					Pregunta newPregunta = mainView.showQuestionForm();
					if (newPregunta != null) {
						preguntaPgDAO.add(newPregunta);
					} else {
						mainView.showError("Error en crear la pregunta.");
					}
					break;
				case 3:
					mainView.showPreguntes(preguntaHibernatePgDAO.getAll());
					break;
				case 4:
					Pregunta newHibernatePregunta = mainView.showQuestionForm();
					if (newHibernatePregunta != null) {
						preguntaHibernatePgDAO.add(newHibernatePregunta);
					} else {
						mainView.showError("Error en crear la pregunta.");
					}
					break;
				case 0:
					break;
				default:
					mainView.showError("Opció no vàlida.");
					break;
			}
		} while (option != 0);

		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				mainView.showError("No s'ha pogut tancar la connexió: " + e.getMessage());
			}
		}
		if (sessionFactory != null) {
			sessionFactory.close();
		}
	}
}
