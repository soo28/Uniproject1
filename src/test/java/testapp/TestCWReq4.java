package testapp;

import java.io.FileNotFoundException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

import app.CWReq4;
import junit.framework.TestCase;

public class TestCWReq4 extends TestCase {
	
	private CWReq4 r;

	public TestCWReq4(String testName) throws FileNotFoundException {
		super(testName);
		r = new CWReq4("src/test/java/testapp/DBconfiguration1.json");
	}
	
    @Override
    protected void setUp() throws Exception {
    	System.out.println("\n\n\n\n");
    	System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++");
    	System.out.println("Running tests in " + this.getClass().getName() + "...");
    	System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++\n\n");
    	r.openconn();
    }
    
    @Override
    protected void tearDown() throws Exception {
    	r.closeconn();
    	System.out.println("Finished tests in " + this.getClass().getName());
    	System.out.println("-------------------------------------------------------\n\n");
    }
    
	/* -------------------------------------------------------------
	 * TODO: getExpected() to be completed as part of the coursework.
	 * --------------------------------------------------------------
	 */
	/* ---------------------------------------------------------------------
	 * The getExpected() method returns yours requirements's expected results.
	 * These results can be obtained by writing complex SQL queries 
	 * and using the ResultSet API to obtain the expected results. Unlike 
	 * the requirement code, where you talk to the database multiple times 
	 * to get tables into memory and compute over them, the expected results 
	 * can be obtained by running SQL queries which have advanced SQL 
	 * primitives in it such as SUM, COUNT, ORDER BY, GROUP BY, etc.
	 * In this instance, the return type is a String, you are free to choose
	 * other return types depending on the requirement. You are allowed to 
	 * write additional helper methods.
	 * ---------------------------------------------------------------------
	 */
    
    
    private HashMap getExpected() throws SQLException{
    	
    	HashMap <String,Integer> langExpMap = new HashMap<String,Integer>();
    	
    	ResultSet rs = r.getResultSet("select  a.name as Language, count(c.`actor_id`) as 'No of Actors'\n" + 
    			"from language a\n" + 
    			"left join film b \n" + 
    			"on a.language_id = b.language_id\n" + 
    			"left join film_actor c\n" + 
    			"on b.film_id = c.film_id\n" + 
    			"group by a.language_id, a.name");
    	
    	int x = 0;
    	String l;		
    	
    	while(rs.next()) {
    		
    		x = rs.getInt("No of Actors");
    		l = rs.getString("Language");
    		
    		langExpMap.put(l,x);
    	}
   	
    	return  langExpMap;
    }
	
	/* -------------------------------------------------------------
	 * TODO: testAndOutput() to be modified, if required, as part 
	 * of the coursework.
	 * --------------------------------------------------------------
	 */
	/* ---------------------------------------------------------------------
	 * The testAndOutput() method does two things:
	 *    1. Invokes the method which prints output from the requirement 
	 *    	 code on to the console in a human-friendly format.
	 *    2. Compares the expected result with the actual result.
	 *    
	 * This method may need to be modified if you are using a type which 
	 * is other than a string for returning your expected and actual results.
	 * ---------------------------------------------------------------------
	 */
    /**
     *  Output Results and Test Sample Requirement
     * @throws FileNotFoundException 
     * @throws SQLException 
     */
    
    public void testAndOutput() throws FileNotFoundException, SQLException
    {
    	r.printOutput();
    	
    	HashMap actual = r.getActual();
    
    	System.out.println("GetActual Values  --->" +actual);
    
    	HashMap expected = getExpected();
    	
    	System.out.println("GetExpected Values --->" +expected);
    	assertEquals(expected, actual);
    }
}
