package app;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.BaseQuery;

public class CWReq1 extends BaseQuery{

	public CWReq1(String configFilePath) throws FileNotFoundException {
		super(configFilePath);
	}
	
	
	/**  
	 * The GetActual() method controls and coordinates the whole logic and calls different helper methods to return the films with "D" title.
	 * @return Arraylist of Strings (film titles).
	 * @throws SQLException
	 */
	public ArrayList<String> getActual() throws SQLException {
					
					ResultSet rs = this.getResultSet("Select * from film");
					ArrayList<String>dFilms = new ArrayList<String>(); //List that contains film titles beginning with character 'D' 
					ArrayList<Film> arrFilms = new ArrayList<Film>(); //List of all film titles retrieved from database and stored in film class.
					
					while(rs.next()) {				
						String title = rs.getString("title"); //retrieve film title from DB
						Film filmObj = new Film();
						filmObj.setTitle(title);
						arrFilms.add(filmObj); // Add film object to array list		
					}
					//System.out.println("arrfilms size --->"+arrFilms.size());
					dFilms = getDtitles(arrFilms); // Retrieve array list of films with title 'D'			
					return dFilms; 
			
		}
	
	//Helper method that returns an array list containing all films beginning with "D" or "d" title. 
	private ArrayList<String> getDtitles(ArrayList<Film> films){
		
			//System.out.println("films size --->"+films.size());
			ArrayList<String>dfilmArr = new ArrayList<String>(); //Array list to store film titles beginning with character d.
			
			//Iterate through the films array list to retrieve the film titles beginning with character d
			for(int i = 0;i<films.size();i++) {
				
				Film film1 = films.get(i); 
				String strtitle = film1.getTitle();
				//System.out.println("films title --->"+strtitle);
				char firstchar = strtitle.charAt(0);
				
				if(firstchar == 'D' || firstchar == 'd') {
					
					dfilmArr.add(strtitle);
					
				}
				
			}
		
			return dfilmArr;
	}
	
	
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
	 * Returns the list of films that begin with title 'd' or 'D'
	 * ----------------------------------------------------------------------
	 */
	
	public void printOutput() throws SQLException{
		
		
				ArrayList<String>  dNameList = this.getActual();
				for(int i = 0; i<dNameList.size();i++) {
					System.out.println("Film Titles beginning with character d or D --->"+dNameList.get(i));
				}
		
		}
		
		
	}


