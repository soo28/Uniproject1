package app;

import java.io.FileNotFoundException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import db.BaseQuery;

public class CWReq4 extends BaseQuery {

	public CWReq4(String configFilePath) throws FileNotFoundException {
		super(configFilePath);
	}

	
	//Helper Method to return Language ID and Name from Language Table 
	private ArrayList<Language> getLangIDName() throws SQLException{
		
		ResultSet rs = this.getResultSet("select language_id,name from language");
		ArrayList<Language> arrLangIDName = new ArrayList<Language>(); // Arraylist to store language id and name
		
		while(rs.next()) {
			
			int langID =rs.getInt("language_id");
			String name = rs.getString("name");
			Language langObj = new Language();
			langObj.setLanguage_id(langID);
			langObj.setName(name);
			arrLangIDName.add(langObj);
		}
		return arrLangIDName;
	}
	
	//Helper Method to return ArrayList of Film ID's - The number of times the film id repeats is the count of actors for that film id.
	private ArrayList<Film> getFilmIDs() throws SQLException {	
		//Get list of film ID's and Titles
		ResultSet rs = this.getResultSet("select film_id from film_actor");
		ArrayList<Film> arrFilmID = new ArrayList<Film>(); //	Arraylist to store film id's.
		while (rs.next()) {	
			int filmID = rs.getInt("film_id");	
			Film filmObj = new Film();
			filmObj.setFilmId(filmID);
			arrFilmID.add(filmObj);
		}	
		return arrFilmID;
	}
	
	//Helper Method that returns Arraylist of Film IDs and Language ID's
	private ArrayList<Film> getFilmIDLangID() throws SQLException{
		
		ResultSet rs = this.getResultSet("select film_id,language_id from film");
		ArrayList<Film> arrfilmLangID = new ArrayList<Film>();
		
		while(rs.next()) {
			
			int filmid = rs.getInt("film_id");
			int langID = rs.getInt("language_id");
			Film filmObj = new Film();
			filmObj.setFilmId(filmid);
			filmObj.setLangID(langID);		
			arrfilmLangID.add(filmObj);
		}	
		return arrfilmLangID;
	}
	
	//Helper method that updates the film objects with the number of actors in the film. 
	private ArrayList<Film> getFilmIDActorCount() throws SQLException{
		
		//Arraylist that stores film objects with the actor count
		ArrayList<Film> arrFilmIDActorCount = new ArrayList<Film>();
		
		// Get the existing film objects that contain the language ID's
		ArrayList<Film> arrfilmLangID = new ArrayList<Film>();
		arrfilmLangID = this.getFilmIDLangID();
		
		 //From the Film ID's find out the number of times each film id repeats.
		 //The no of times the film ids repeat is the number of actors in that film. 
		
		ArrayList<Film> arrtmpFilmIDs = new ArrayList<Film>();
		arrtmpFilmIDs = this.getFilmIDs();
		
		//Hashmap of Film ID's and Actor Counts.
        HashMap<Integer, Integer> filmIDCountMap = new HashMap<Integer, Integer>();
        //checking every element of the inputArray

        for (Film tmpFilm : arrtmpFilmIDs) {
        	int tmpID = tmpFilm.getFilmId();
        	
            if(filmIDCountMap.containsKey(tmpID)){
            	  //If element is present in elementCountMap, incrementing it's count by 1
            	filmIDCountMap.put(tmpID, filmIDCountMap.get(tmpID)+1);         	
            } else {
            	//If element is not present in elementCountMap, 
                //adding this element to elementCountMap with 1 as it's value
            	filmIDCountMap.put(tmpID, 1);
            }  
        }
        
        
        //Iterate the Hashmap and for each film id set the actor count in the film object along with language id.
        
		Iterator filmIDIterator = filmIDCountMap.entrySet().iterator();
		
		while (filmIDIterator.hasNext()) {
			Map.Entry mapElement = (Map.Entry) ((Iterator) filmIDIterator).next();
			int filmID1 = (int) mapElement.getKey();
			int actorCount = (int) mapElement.getValue();
			
			/** 
			 * Iterate through the arrfilmLangID arrayList and check if filmID from hashmap matches with film id from arraylist. 
			 * If matches then update the film object with the actor count. 
			 */
			
			for (Film filmObj : arrfilmLangID) {
			      if (filmObj != null) {
			    	  int filmID2 = filmObj.getFilmId();  
			    	  if (filmID1 == filmID2) {  
			    		
			    		  filmObj.setActorcount(actorCount);
			    		//  System.out.println("Film ID --->"+filmObj.getFilmId()+""+filmObj.getActorcount());
			    		  arrFilmIDActorCount.add(filmObj);    
			    	  }
			      }
			}
		}
        
        return arrFilmIDActorCount;
        
	}

	//method to return updated languages Arraylist
	
	public ArrayList<Language>  getLanguageActorCount() throws SQLException{
		
		ArrayList<Language> arrLangActorCount = new ArrayList<Language>();
		ArrayList<Language> arrLang = new ArrayList<Language>();
		arrLang = this.getLangIDName();
		ArrayList<Film> arrFilm = new ArrayList<Film>();
		arrFilm = this.getFilmIDActorCount();
			
		for (Film filmobj : arrFilm) {
			
			int langID1 = filmobj.getLangID();
			int actorCount = filmobj.getActorcount();
			
			for (Language lang: arrLang ) {
				int langID2 = lang.getLanguage_id();
				
				if (langID1 == langID2) {
					lang.setActorcount(lang.getActorcount() + actorCount);
					arrLangActorCount.add(lang);
				}else {
					lang.setActorcount(0);
					arrLangActorCount.add(lang);
				}
			}
		}
		
		return arrLangActorCount;
	}
	
	

	//method which returns hashmap with language name as key and total actor count as value
	public HashMap getActual() throws SQLException {
		
		HashMap<String,Integer> langMap = new HashMap<String ,Integer>();
		ArrayList<Language> arrTmpLang = new ArrayList<Language>();
		arrTmpLang = getLanguageActorCount();
		
		//Make a Hashmap where Key = Language Name and Value = Actor Count
		for(int i =0; i<arrTmpLang.size();i++) {
			langMap.put(arrTmpLang.get(i).getName(), arrTmpLang.get(i).getActorcount());
		}
			
		return langMap;
	}

	/*
	 * ------------------------------------------------------------- TODO:
	 * printOutput() to be completed as part of the coursework.
	 * --------------------------------------------------------------
	 */
	/*
	 * ---------------------------------------------------------------------- The
	 * printOutput() method prints result of your requirement code onto the console
	 * for the end-user to view. This method should rely on the requirement code
	 * results obtained through the getActual() method, decorate it in a human
	 * friendly format and display the results on the console. It is possible that
	 * this method may need to get additional data to make the output human
	 * friendly. For example, if the requirement code returns only the customer IDs,
	 * this method may additionally want to fetch the customer names to make the
	 * output human-friendly. You are allowed to write additional helper methods.
	 * 
	 * Prints the Language Name and Actor Count on the console
	 * ----------------------------------------------------------------------
	 */

	public void printOutput() throws SQLException {
		
		
		System.out.println("Language Actor Map---->" + this.getActual());
		
		
	}

}
