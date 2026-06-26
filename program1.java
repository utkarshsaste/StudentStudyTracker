import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.*;

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Class Name      :        StudyLog
//  Input           :        LocalDate Date, String Subject, double Duration, String Description
//  Output          :        Nothing
//  Description     :        Costructor used to iitialize StudyLog details
//  Author          :        Rohan Vijay Divekar
//  Date            :        06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class StudyLog
{
    private LocalDate Date;
    private String Subject;
    private double Duration;
    private String Description;

    public StudyLog(LocalDate a, String b, double c, String d)
    {
        this.Date = a;
        this.Subject = b;
        this.Duration = c;
        this.Description = d;
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     getDate()
//  Input           :     Nothing
//  Output          :     LocalDate
//  Description     :     Used to return the date on which the study activity was performed
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public LocalDate getDate()
    {
        return this.Date;
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     getSubject()
//  Input           :     Nothing
//  Output          :     String
//  Description     :     Used to return the Subject name from the study log
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
 
    public String getSubject()
    {
        return this.Subject;
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     getDuration()
//  Input           :     Nothing
//  Output          :     double
//  Description     :     Used to return the duration of study log in hours
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    
    public double getDuration()
    {
        return this.Duration;
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     getDescription()
//  Input           :     Nothing
//  Output          :     String
//  Description     :     Used to return the description of the study activity
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public String getDescription()
    {
        return this.Description;
    }
    
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     toString()
//  Input           :     Nothing
//  Output          :     String
//  Description     :     Used to return formatted string representation of study log
//                        including date, subject, duration and description
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    public String toString()
    {
        return Date+ " | "+Subject+" | "+Duration+" | "+Description;
    }
}

// Done
class StudyTracker
{
    public ArrayList <StudyLog>Database = new ArrayList<StudyLog>();

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     InsertLog()
//  Input           :     Nothing
//  Output          :     Nothing
//  Description     :     Used to accept study details from the user and store them
//                        into the study tracker database
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void InsertLog()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("---- Enter valid details of your study ----");
        System.out.println("-------------------------------------------\n");

        LocalDate Dateobj = LocalDate.now();
        
        System.out.println("Please enter the name of subject like C/C++/Java/Python");
        String sub = sobj.nextLine();

        System.out.println("Enter the time period of your study in hours");
        double dur = sobj.nextDouble();
        sobj.nextLine();

        System.out.println("Please provide the description of your study");
        String desc= sobj.nextLine();

        StudyLog studyobj = new StudyLog(Dateobj, sub, dur, desc);

        Database.add(studyobj);

        System.out.println("Study log gets stored succesfully");
        System.out.println("-------------------------------------------\n");
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     DisplayLog()
//  Input           :     Nothing
//  Output          :     Nothing
//  Description     :     Used to display all stored study logs from the database
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void DisplayLog()
    {
        System.out.println("-------------------------------------------");

        if(Database.isEmpty())
        {
            System.out.println("----------- Nothing to display ------------");
            System.out.println("-------------------------------------------\n");
            return;
        }

        System.out.println("-- Log report of Student Study Tracker -");
        System.out.println("-------------------------------------------\n");

        for(StudyLog s : Database)
        {
            System.out.println(s);
        }

        System.out.println("-------------------------------------------");
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     ExportCSV()
//  Input           :     Nothing
//  Output          :     Nothing
//  Description     :     Used to export all study log records into a CSV file
//                        named as StudentStudyTracker.csv
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void ExportCSV()
    {
        if(Database.isEmpty())
        {
            System.out.println("-------------------------------------------");
            System.out.println("------------ Nothing to export ------------");
            System.out.println("-------------------------------------------\n");
            return;
        }
        
        String Filename = "StudentStudyTracker.csv";

        try(FileWriter fwobj = new FileWriter(Filename))
        {
            fwobj.write("Date,Subject,Duration,Description\n");

            for(StudyLog s : Database)
            {
                fwobj.write(s.getDate()+","+
                            s.getSubject().replace(",", " ")+","+
                            s.getDuration()+","+
                            s.getDescription().replace(",", " ")+"\n");
            }

            System.out.println("Data gets exported in CSV : "+Filename);
        }
        catch(Exception eobj)
        {
            System.out.println("Exception occured in CSV handling");
        }
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     SummaryByDate()
//  Input           :     Nothing
//  Output          :     Nothing
//  Description     :     Used to display total study duration grouped by date
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void SummaryByDate()
    {
        System.out.println("-------------------------------------------");
        
        if(Database.isEmpty())
        {
            System.out.println("Nothing to display as database is empty");
            System.out.println("-------------------------------------------\n");

            return;
        }

        System.out.println("----Summary by Date from Student study tracker-----");
        System.out.println("-------------------------------------------\n");

        TreeMap <LocalDate, Double>tobj = new TreeMap<LocalDate, Double>();

        LocalDate lobj = null;
        double d = 0.0, old = 0.0;

        for(StudyLog sobj : Database)
        {
            lobj = sobj.getDate();
            d = sobj.getDuration();

            if(tobj.containsKey(lobj))
            {
                old = tobj.get(lobj);
                tobj.put(lobj,d+old);
            }
            else
            {
                tobj.put(lobj,d);
            }
        }

        // Display the details as per date
        for(LocalDate l : tobj.keySet())
        {
            System.out.println("Date : "+l+"Total study duration : "+tobj.get(l));
        }

        System.out.println("-------------------------------------------\n");
    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name   :     SummaryBySubject()
//  Input           :     Nothing
//  Output          :     Nothing
//  Description     :     Used to display total study duration grouped by subject
//  Author          :     Rohan Vijay Divekar
//  Date            :     06/03/2026
//  
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void SummaryBySubject()
    {
        System.out.println("-------------------------------------------");
        
        if(Database.isEmpty())
        {
            System.out.println("Nothing to display as database is empty");
            System.out.println("-------------------------------------------\n");

            return;
        }

            System.out.println("--Summary by Subject from study tracker--");
            System.out.println("-------------------------------------------\n");

            TreeMap <String, Double>tobj = new TreeMap<String, Double>();

            String s = null;
            double d = 0.0, old = 0.0;

            for(StudyLog sobj : Database)
            {
                s = sobj.getSubject();
                d = sobj.getDuration();

                if(tobj.containsKey(s))
                {
                    old = tobj.get(s);
                    tobj.put(s,d+old);
                }
                else
                {
                    tobj.put(s,d);
                }
            }

            // Display the details as per subject
            for(String str : tobj.keySet())
            {
                System.out.println("Subject : "+str+"Total study duration : "+tobj.get(str));
            }

            System.out.println("-------------------------------------------\n");
        }
}

class StudentStudyTracker
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        StudyTracker stobj = new StudyTracker();

        System.out.println("-------------------------------------------");
        System.out.println("--- Welcome to Student Study Tracker ---");
        System.out.println("-------------------------------------------\n");

        int iChoice = 0;

        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new study log");
            System.out.println("2 : View all study log");
            System.out.println("3 : Export study log to CSV file");
            System.out.println("4 : Summary of study log by date");
            System.out.println("5 : Summary of study log by subject");
            System.out.println("6 : Exit the application");
            System.out.println();
            
            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                // Insert new study log
                case 1 : 
                    stobj.InsertLog();
                    break;

                // View all study log
                case 2:
                    stobj.DisplayLog();
                    break;

                // Export study log to CSV file
                case 3 : 
                    stobj.ExportCSV();
                    break;

                // Summary of study log by date
                case 4 : 
                    stobj.SummaryByDate();
                    break;

                // Summary of study log by subject
                case 5:
                    stobj.SummaryBySubject();
                    break;

                // Exit the application
                case 6:
                    System.out.println("-------------------------------------------");
                    System.out.println("Thank you for using Student Study Tracker");
                    System.out.println("-------------------------------------------");

                    break;

                default:
                    System.out.println("Please enter valid option\n");
                    break;
            }   
            
        }while(iChoice != 6);   // End of do while
        
    }  // End of main
}   // End of starter class