package app;
import java.io.FileNotFoundException; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import db.BaseQuery;

public class CWReq3 extends BaseQuery{

	public CWReq3(String configFilePath) throws FileNotFoundException {
		super(configFilePath);
	}
	

	//Helper method to return film ids and titles
	private ArrayList<Film> getFilmIDTitles() throws SQLException {
		
		//Get list of film ID's and Titles
		ResultSet rs = this.getResultSet("select * from film");
		ArrayList<Film> arrfilmTitles = new ArrayList<Film>();	
		while (rs.next()) {
			
			int filmID = rs.getInt("film_id");
			String title = rs.getString("title");
			Film filmObj = new Film();	
			filmObj.setFilmId(filmID);
			filmObj.setTitle(title);
			arrfilmTitles.add(filmObj);
		}	
		return arrfilmTitles;
	}
	
		//Helper method to return film ids
		private ArrayList<Film> getFilmIDs() throws SQLException {
			
			//Get list of film ID's and Titles
			ResultSet rs = this.getResultSet("select * from film_actor");
			ArrayList<Film> arrfilm = new ArrayList<Film>();	
			while (rs.next()) {
				
				int filmID = rs.getInt("film_id");
				// int actorID =  rs.getInt("actor_id");
				
				Film filmObj = new Film();
				filmObj.setFilmId(filmID);
				//filmObj.setActor(actorID);
				arrfilm.add(filmObj);
			}	
			return arrfilm;
		}
		
	/**
	 *  The getActual() method returns yours requirement code's output.
	 *  This method controls the whole logic and call different helper methods to - 
	 *  Get all film id and film titles from db and create a film object and store in 1 arraylist.
	 *  Get  all film id and actor ids and create an arraylist.
	 *  Find  film id with max count of actors
	 *  Get title of film id with max no of actors
	 */
	public String getActual() throws SQLException {
		
		int counter = 1;
		int maxFilmId=0;
		int tempCounter;
		String strFilmtitle = "";
		ArrayList<Film> arrfilmtmp = new ArrayList<Film>();
		arrfilmtmp = this.getFilmIDs();
		
		//Find filmID that repeats most number of times i.e film id that has max actor count.
		for (int i = 0; i < (arrfilmtmp.size() - 1); i++) {
		
			int outerID = arrfilmtmp.get(i).getFilmId();
			tempCounter = 0;
			 
	  				for (int j = 1; j < arrfilmtmp.size(); j++) {
	  				
		    			int innerID = arrfilmtmp.get(j).getFilmId();
		  					
						if (outerID == innerID) {
							tempCounter++;
						}
	
						if (tempCounter > counter) {
	
							maxFilmId = outerID;
							counter = tempCounter;
	
						}  						  				 
	  					  					
	  				}
				
		}		
		
		arrfilmtmp = new ArrayList<Film>();
		arrfilmtmp = getFilmIDTitles();
		
		for (int i=0;i<arrfilmtmp.size();i++) {	
		  int filmid = arrfilmtmp.get(i).getFilmId();  
		  if(maxFilmId == filmid) {
			  strFilmtitle = arrfilmtmp.get(i).getTitle();
		  }
		}
		return strFilmtitle;
		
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
	 * ----------------------------------------------------------------------
	 */
	
	public void printOutput() throws SQLException{
		
		System.out.println("Film with maximum number of actors ----> "+getActual());
		
		
	}

}
