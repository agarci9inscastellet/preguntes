package dam.m6.uf2;

import java.sql.Connection;
import java.sql.SQLException;

public class Controller {
	Connection conn;

	public static void main(String[] args) { 
		System.out.println("Current directory (aquí heu de posar el XML): " + System.getProperty("user.dir"));
		Controller controller = new Controller();
		controller.init();
	}

	private void init() {

		this.conn = ConnectionManager.getConnection("database.xml");
		MainView mainView = new MainView();
		PreguntaPgDAO preguntaPgDAO = new PreguntaPgDAO(conn);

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
	}
}
