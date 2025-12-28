package app;

import java.util.ArrayList;
import java.util.List;

//film class to store information about each film
public class Film {
	
	//string variable to store name of the movie
	private String title;
	private String description;
	//private List<Integer> arrActors = new ArrayList<>(); // List of actors for that film
	private int filmId;
	private int actorID;
	private int langID;
	private int actorCount;
	private Language language;
	//constructor for film class 
	

	public Film() {
		 this.title ="";
		 this.description="";
		 this.filmId = 0;
		 this.actorID = 0;
		 this.langID =0;
		 this.actorCount = 0;
		
		// this.arrActors = new ArrayList<Integer>(); // initialise the array list
	}

	/**
	 * @return the filmId
	 */
	public int getFilmId() {
		return filmId;
	}

	/**
	 * @param filmId the filmId to set
	 */
	public void setFilmId(int paramfilmID) {
		this.filmId = paramfilmID;
	}

	/**
	 * @return the actorsArr
	 */
//	public List<Integer> getActorsArr() {
//		return this.arrActors;
//	}


	/**
	 * @return the title
	 */
	public String getTitle() {
		return this.title;
	}
	
	public int getActor() {
		return this.actorID;
	}
	
	public void setActor(int paramID) {
		this.actorID = paramID;
	}



	/**
	 * @return the description
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String paramDesc) {
		this.description = paramDesc;
	}

	/**
	 * @param title the title to set
	 */
	public void setTitle(String paramTitle) {
		this.title = paramTitle;
	}

	/**
	 * @return the langID
	 */
	public int getLangID() {
		return langID;
	}

	/**
	 * @param langID the langID to set
	 */
	public void setLangID(int langID) {
		this.langID = langID;
	}

	/**
	 * @return the actorcount
	 */
	public int getActorcount() {
		return this.actorCount;
	}

	/**
	 * @param actorcount the actorcount to set
	 */
	public void setActorcount(int paramCount) {
		this.actorCount = paramCount;
	}

	/**
	 * @return the language
	 */
	public Language getLanguage() {
		return this.language;
	}

	/**
	 * @param language the language to set
	 */
	public void setLanguage(Language language) {
		this.language = language;
	}

}
