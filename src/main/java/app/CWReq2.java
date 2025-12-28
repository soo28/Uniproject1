package app;
import java.io.FileNotFoundException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import db.BaseQuery;

public class CWReq2 extends BaseQuery{

	public CWReq2(String configFilePath) throws FileNotFoundException {
		super(configFilePath);
	}
	
	
	/* ---------------------------------------------------------------------
	 * The getActual() method returns yours requirement code's output.
	 *  This method controls the whole logic and call different helper methods to return the count of films that documentary in their description. 
	 * ---------------------------------------------------------------------
	 */
	
	public int getActual() throws SQLException {

		ArrayList<Film> films = new ArrayList<Film>();
		ResultSet rs = this.getResultSet("Select * from film");

		while (rs.next()) {
			Film filmObj = new Film();
			String description = rs.getString("description");
			filmObj.setDescription(description);
			films.add(filmObj);
		}

		return docuCounter(films);
	}

	//Helper method that returns films that have documentary in their description.
	private int docuCounter(ArrayList<Film> films) {

		int count = 0;
		String description;

		for (int i = 0; i < films.size(); i++) {

			Film filmObj2 = films.get(i);
			description = filmObj2.getDescription();
			String search = "documentary";

			if (description.toLowerCase().indexOf(search.toLowerCase()) != -1) {

				count++;

			}
		}

		return count;

	}

	/* -------------------------------------------------------------
	 * TODO: printOutput() to be completed as part of the coursework.
	 * --------------------------------------------------------------
	 */
	/* ----------------------------------------------------------------------
	 * The printOutput() method prints result of your requirement code 
	 * onto the console for the end-user to view. This method should
	 * rely on the requirement code results obtained through the getActual() 
	 * method, decorate it in a human friendly format and display the results 
	 * on the console. It is possible that this method may need to get additional 
	 * data to make the output human friendly. For example, if the requirement 
	 * code returns only the customer IDs, this method may additionally 
	 * want to fetch the customer names to make the output human-friendly.
	 * You are allowed to write additional helper methods.
	 * 
	 * Prints the count of films that have documentary in their description. 
	 * ----------------------------------------------------------------------
	 */
	
	public void printOutput() throws SQLException{
		
			int count = getActual();
			System.out.println( "The total number of films with documentary in their description is--->"+count );
		}
		
	}


