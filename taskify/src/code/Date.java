package code;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * The Date class provides methods for handling dates and times,
 * including validating, formatting, and creating Calendar objects.
 */
public class Date {

    private Calendar calendarDate;

    public Date(String inputDate) {
        Calendar calDate = Calendar.getInstance();
        calDate.setLenient(false);
        if (isGoodInputDate(inputDate)) {
            String stringDate = formatDate(inputDate);

            try {
                String[] dateItems = stringDate.split("-");
                int[] dateValues = new int[dateItems.length];
                for (int i = 0; i < dateItems.length; i++) {
                    dateValues[i] = Integer.parseInt(dateItems[i]);
                }
                calDate.set(Calendar.YEAR, dateValues[0]);
                calDate.set(Calendar.MONTH, dateValues[1] - 1);
                calDate.set(Calendar.DATE, dateValues[2]);
                calDate.set(Calendar.HOUR, dateValues[3]);
                calDate.set(Calendar.MINUTE, dateValues[4]);
                calDate.set(Calendar.AM_PM, dateValues[5]);

                calDate.getTime();
                setCalendarDate(calDate);

            } catch (RuntimeException e) {
                System.out.println("Invalid date. Please enter a real date.");
                calendarDate = null;
            }
        } else {
            System.out.println("Invalid date format. Please enter a future date in the format yyyy-MM-dd or yyyy-MM-dd-hh-mm-a");
            calendarDate = null;
        }
    }

    public static Date newDate() {
        Scanner scanner = new Scanner(System.in);
        Date dueDate;
        while (true) {
            System.out.println("Enter your task's intended completion date (yyyy-MM-dd), or date and time (yyyy-MM-dd hh:mm AM/PM):");
            String inputDate = scanner.nextLine();
            dueDate = new Date(inputDate);
            if (!isOverdue(dueDate.getCalendarDate()) && isRealDate(dueDate.getCalendarDate())) {
                return dueDate;
            } else {
                System.out.println("Invalid date. Please enter a future date.");
            }
        }
    }

    public static boolean isRealDate(Calendar calDate) {
        try {
            calDate.getTime();
        } catch (RuntimeException e) {
            return false;
        }
        return true;
    }

    public static boolean isGoodInputDate(String inputDate) {
        if (inputDate != null && !inputDate.isEmpty()) {
            return inputDate.matches("\\d{4}[ /:.-]\\d{1,2}[ /:.-]\\d{1,2}([ /:.-]\\d{1,2}[ /:.-]\\d{1,2}[ /:.-](0|1|AM|am|PM|pm|a.m.|p.m.))?");
        }
        return false;
    }

    public static String formatDate(String inputDate) {
        String s1 = inputDate.replaceAll("AM|am|a.m.", "0");
        String s2 = s1.replaceAll("PM|pm|p.m.", "1");
        String stringDate = s2.replaceAll("[ /:.]", "-");
        if (stringDate.matches("\\d{4}[ /:.-]\\d{1,2}[ /:-]\\d{1,2}")) {
            stringDate += "-11-59-1";
        }
        return stringDate;
    }

    private boolean isWithTime(Calendar calDate) {
        return !(calDate.get(Calendar.HOUR_OF_DAY) == 23 && calDate.get(Calendar.MINUTE) == 59);
    }

    public static boolean isOverdue(Calendar calDate) {
        Calendar rightNow = Calendar.getInstance();
        return rightNow.after(calDate);
    }

    private void setCalendarDate(Calendar calDate) {
        this.calendarDate = (Calendar) calDate.clone();
    }

    public Calendar getCalendarDate() {
        return (Calendar) this.calendarDate.clone();
    }

    public String toOutputDate() {
        if (this.calendarDate == null) {
            return "";
        }
        int style = 0;
        String dateFormat = "(EEE) MMM dd, yyyy hh:mm a";
        if (!isWithTime(this.calendarDate)) {
            dateFormat = "(EEE) MMM dd, yyyy";
        }
        SimpleDateFormat pattern = new SimpleDateFormat(dateFormat);
        String stringDate = pattern.format(this.calendarDate.getTime());
        if (isOverdue(this.calendarDate)) {
            return "OVERDUE! (" + stringDate + ")";
        }
        return stringDate;
    }

    @Override
    public String toString() {
        if (this.calendarDate == null) {
            return "";
        }
        SimpleDateFormat pattern = new SimpleDateFormat("yyyy-MM-dd-hh-mm-a");
        return pattern.format(this.calendarDate.getTime());
    }


}
