package app;

public class Language {
	
	private String name; 
	private int language_id;
	private int actorcount;
	
	public Language() {
		this.name ="";
		this.language_id = 0;
		this.actorcount =0;
	}


	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the language_id
	 */
	public int getLanguage_id() {
		return language_id;
	}

	/**
	 * @param language_id the language_id to set
	 */
	public void setLanguage_id(int language_id) {
		this.language_id = language_id;
	}
	
	/**
	 * @return the actorcount
	 */
	public int getActorcount() {
		return actorcount;
	}

	/**
	 * @param actorcount the actorcount to set
	 */
	public void setActorcount(int actorcount) {
		this.actorcount = actorcount;
	}


}

