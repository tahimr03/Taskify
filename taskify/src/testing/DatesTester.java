//package testing;
//
////import testing libraries
//import static org.junit.Assert.*;
//import org.junit.Test;
//
////tests can access all project files
//import code.*;
//
//import java.util.ArrayList;
//import java.util.Calendar;
//import java.util.List;
//
//public class DatesTester {
//
//    //for non-static functions
//    private Main main;
//    private Date date;
//
//    public DatesTester() {
//        main = new Main();
//        date = new Date();
//    }
//
//    //check that realDate recognizes an incorrect date
//    @Test
//    public void Check_real_date() {
//        boolean resultReal = date.realDate(new int[]{2024, 04, 22});
//        boolean resultNonReal = date.realDate(new int[]{2024, 14, 22});
//        assertNotEquals(resultReal, resultNonReal);
//    }
//
//    //checks that calDate corresponds to correct year, month, day
//    @Test
//    public void Check_cal_date() {
//        var result = date.getCalDate(new int[]{2024,04,22});
//        assertTrue(result.get(result.YEAR) == 2024);
//        //month adjusted in Date class; int value is month - 1
//        assertEquals(result.get(Calendar.MONTH), Calendar.MAY);
//        assertTrue(result.get(result.DAY_OF_MONTH) == 22);
//    }
//
//    //checks that string input corresponds to date integers
//    @Test
//    public void Check_create_task(){
//        var result = new ArrayList<String>(List.of(new String[]{"Task name", "Category","2024-05-22-12-10-PM"}));
//        Calendar calDate = Calendar.getInstance();
//        calDate.set(2024,04,22,12,10,45);
//        var expected = Tasks.createTask("Task name","Category", calDate);
//        assertEquals(result,expected);
//    }
//}