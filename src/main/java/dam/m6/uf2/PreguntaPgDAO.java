package dam.m6.uf2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PreguntaPgDAO {
    private Connection conn;

    public PreguntaPgDAO(Connection conn) {
        this.conn = conn;
    }


    public List<Pregunta> getAll() {
        List<Pregunta> preguntes = new ArrayList<>();

        if (conn == null)
            return preguntes;

        String sql = "SELECT id, pregunta, op1, op2, op3, op4, resposta FROM preguntes";

        /******
         * EXERCICI 2: Implementa el mètode getAll() per recuperar totes les preguntes de la base de dades i retornar-les com una llista d'objectes Pregunta.
         * 1. Crea un PreparedStatement amb la consulta SQL.    
         * 2. Executa la consulta i obté un ResultSet amb les preguntes.
         * 3. Itera sobre el ResultSet i crea un objecte Pregunta per cada fila, afegint-lo a la llista de preguntes.
         * 4. Retorna la llista de preguntes.   
         *************/

        return preguntes;
    }

    public void add(Pregunta item) {
        if (conn == null)
            return;

        String sql = "INSERT INTO preguntes (pregunta, op1, op2, op3, op4, resposta) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        /******
         * EXERCICI 3: Implementa el mètode add() per afegir una nova pregunta a la base de dades.
         * 1. Crea un PreparedStatement amb la consulta SQL.
         * 2. Assigna els valors dels paràmetres del PreparedStatement amb les propietats de l'objecte Pregunta.
         * 3. Executa l'actualització i comprova si s'ha afegit correctament.
         *************/
    }  
}
