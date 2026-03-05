package com.datacom.mmpc;

import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author Smita Dolas
 */
public class MathFunctions
{
     /*
      * This is Lic RoundOf Function
      * if decimal value greater .5 then add 1 to value before decimal
      * else add 0 to value before decimal
      * ie 2.5 = 2
      * ie 2.6 = 3
      */


     public static long roundOF(double ingcmg)
     {
        String cmgString = Double.toString(ingcmg);
        String remainingString = "", startString = "";

        double compareValue = .5;

        cmgString = cmgString.substring(0,cmgString.length());

        startString = cmgString.substring(0, cmgString.indexOf("."));

        remainingString = cmgString.substring(cmgString.indexOf("."),cmgString.length());

        double decValue = Double.parseDouble(remainingString);

        long startValue = Integer.parseInt(startString);

        if(decValue > compareValue)
        {
           startValue  = startValue + 1;
        }
        else
        {
           startValue = startValue + 0;
        }
        return startValue;

    }

    /*
     * This is NormalRound Function
     * Add 0.5 to the double value ie (2.4 + 0.5)= (long)2.9 = 2
     * ie 2.4 = 2
     * Add 0.5 to the double value ie (2.5 + 0.5)= (long)3.0 = 3
     * ie 2.5 = 3
     */
    public static long normalround(double num)
    {
        long a=(int)Math.floor(num+0.5D);

        return a;

    }


    public static long concate(double doubleValue)
    {
         String  concateVal="" /* String after concatenation */;
         String NoB4decimal=""/* String  before decimal */;
         String Noafterdecimal=""/* String after decimal */;

         String premstr=Double.toString(doubleValue);
         /* If double value is 42982.4567
          */
       //  System.out.println("Double Val ::: " + premstr);
         long finalVal=0;

         NoB4decimal=premstr.substring(0,premstr.indexOf('.')); // Seperating String b4 decimal
         /* ie NoB4decimal = 42982
         */
   
         Noafterdecimal=premstr.substring(premstr.indexOf('.')+ 1,premstr.length()); // Seperating String after decimal
          /* ie  Noafterdecimal = 4567
         */
    
         if(Noafterdecimal.length()== 1) // If after decimal only one digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concat B4 decimal value and after decimal value
        
            finalVal=Long.parseLong(concateVal+"00");   // concat "00" to concateVal string
       
         }
         else if(Noafterdecimal.length()== 2) // If after decimal only two digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concate B4 decimal value and after decimal value
      
            finalVal=Long.parseLong(concateVal+"0");   // concat "0" to concateVal string
         
         }
         else if(Noafterdecimal.length()== 3) // If after decimal only three digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concate B4 decimal value and after decimal value
        
            finalVal=Long.parseLong(concateVal);
       
         }
         else if(Noafterdecimal.length()== 4) // If after decimal only Four digit
         {
            finalVal = roundOfWith4thDigit(NoB4decimal,Noafterdecimal);
         }
         else if(Noafterdecimal.length()>=5) // If after decimal greater than or equal to 5  digit
         {
            finalVal = roundOfWith4th5thDigit(NoB4decimal,Noafterdecimal);
         }

         return finalVal;
    }

    public static long concate(double doubleValue,int check)
    {
         if(check==1)
         {
              String cmgString = Double.toString(doubleValue);
             String remainingString = "", startString = "";

            double compareValue = .5;

            cmgString = cmgString.substring(0,cmgString.length());

            startString = cmgString.substring(0, cmgString.indexOf("."));

            remainingString = cmgString.substring(cmgString.indexOf("."),cmgString.length());

            double decValue = Double.parseDouble(remainingString);

            long startValue = Integer.parseInt(startString);

            if(decValue > compareValue)
            {
               startValue  = startValue + 1;
            }
            else
            {
               startValue = startValue + 0;
            }
            return startValue;
             
         }else
         {
         String  concateVal="" /* String after concatenation */;
         String NoB4decimal=""/* String  before decimal */;
         String Noafterdecimal=""/* String after decimal */;

         String premstr=Double.toString(doubleValue);
         /* If double value is 42982.4567
          */
         long finalVal=0;

         NoB4decimal=premstr.substring(0,premstr.indexOf('.')); // Seperating String b4 decimal
         /* ie NoB4decimal = 42982
         */
   
         Noafterdecimal=premstr.substring(premstr.indexOf('.')+ 1,premstr.length()); // Seperating String after decimal
          /* ie  Noafterdecimal = 4567
         */
   
   
         if(Noafterdecimal.length()== 1) // If after decimal only one digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concat B4 decimal value and after decimal value
   
            finalVal=Long.parseLong(concateVal+"00");   // concat "00" to concateVal string
   
         }
         else if(Noafterdecimal.length()== 2) // If after decimal only two digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concate B4 decimal value and after decimal value
   
            finalVal=Long.parseLong(concateVal+"0");   // concat "0" to concateVal string
   
         }
         else if(Noafterdecimal.length()== 3) // If after decimal only three digit
         {
            concateVal=NoB4decimal+Noafterdecimal; // Concate B4 decimal value and after decimal value
   
            finalVal=Long.parseLong(concateVal);
   
         }
         else if(Noafterdecimal.length()== 4) // If after decimal only Four digit
         {
            finalVal = roundOfWith4thDigit(NoB4decimal,Noafterdecimal);
         }
         else if(Noafterdecimal.length()>=5) // If after decimal greater than or equal to 5  digit
         {
            finalVal = roundOfWith4th5thDigit(NoB4decimal,Noafterdecimal);
         }

         return finalVal;
         }
    }


    public static long roundOfWith4thDigit(String NoB4decimal,String Noafterdecimal)
    {
         String numberUpto3digit="",digit4="",doubleVal="";
         String concateVal="";

         long afterDecimalConcateNo=0,temp=0,finalVal=0;

         numberUpto3digit=Noafterdecimal.substring(0,3); // Seperating string upto 3 digit
         /* ie   numberUpto3digit = 456
          */
   

         digit4=Noafterdecimal.substring(3,4); // Seperating 4th digit
         /* ie   digit4 = 7
         */
   

         doubleVal=numberUpto3digit+ "." + digit4;
        /* ie   doubleVal = 456.7
         */

         afterDecimalConcateNo=roundOF((Double.parseDouble(doubleVal))); // Convert doubleVal in double and roundoff
         /* ie   afterDecimalConcateNo= 457
          */
   

        if(Long.toString(afterDecimalConcateNo).length()==3) // If Roundoff(After decimal value) is of length 3
        {
            concateVal=NoB4decimal+afterDecimalConcateNo; // Concat B4 decimal value and Roundoff(After decimal value)
   
            /* ie    concateVal = 42982457
             */
        }
        else if(Long.toString(afterDecimalConcateNo).length()==2) // If Roundoff(After decimal value) is of length 2
        {
           concateVal=NoB4decimal + "0" + afterDecimalConcateNo; // Concat B4 decimal value + "0" + Roundoff(After decimal value)
   

        }
        else if(Long.toString(afterDecimalConcateNo).length()==1) // If Roundoff(After decimal value) is of length 1
        {
            concateVal=NoB4decimal + "00" + afterDecimalConcateNo; // Concat B4 decimal value + "00" + Roundoff(After decimal value)
   
        }
        else if(Long.toString(afterDecimalConcateNo).length()==4) // If Roundoff(After decimal value) is of length 4
        {

          concateVal=NoB4decimal + numberUpto3digit;
           /* ie if afterDecimalConcateNo length is 4
            * NoB4decimal=42982
            * numberUpto3digit=456
            * concateVal=42982456
            */
   
          temp=Long.parseLong(concateVal) + 1;
          /*
           * temp = 42982456 + 1 = 42982457
           */
          concateVal=Long.toString(temp);
        }

        finalVal=Long.parseLong(concateVal);

        return finalVal;
    }

    public static long roundOfWith4th5thDigit(String NoB4decimal,String Noafterdecimal)
    {
          String numberUpto3digit="",concateVal="";
          int digit45,digit123;
          long afterDecimalConcateNo=0,finalVal=0;

          numberUpto3digit=Noafterdecimal.substring(0,3);
           /* ie  consider  Value which is pass to function is 63777.562780908
                  * numberUpto3digit=562
                  */
         digit45=Integer.parseInt(Noafterdecimal.substring(3,5));// digit45=78

           if(digit45>50) // 78>50
           {
              digit123=Integer.parseInt(numberUpto3digit) + 1;
              // digit123=562+1=563
           }
           else
           {
              digit123=Integer.parseInt(numberUpto3digit);
           }

           if(Integer.toString(digit123).length()==3)
           {
                concateVal=NoB4decimal+Integer.toString(digit123);
                // concateVal= 63777563

           }else if(Integer.toString(digit123).length()==2)
           {
               concateVal=NoB4decimal + "0" + Integer.toString(digit123);
       
           }else if(Long.toString(digit123).length()==1)
           {
                concateVal=NoB4decimal + "00" + Integer.toString(digit123);
    
           }
           else if(Long.toString(digit123).length()==4)
           {
                concateVal=NoB4decimal + numberUpto3digit;
                   /* ie if digit123 of length is 4
                * NoB4decimal=5678
                * numberUpto3digit=345
                * concateVal=5678345
                */
    
                afterDecimalConcateNo=Long.parseLong(concateVal) + 1;
                // afterDecimalConcateNo=5678345 + 1 = 5678346
                concateVal=Long.toString(afterDecimalConcateNo);
           }

           finalVal=Long.parseLong(concateVal);   // Conver concateVal into Long

           return finalVal;
    }
    /*
     * Purpose : gives total months diff between two dates
     * Inputs  : i) Date1 : date1 as String
     *          ii) Date2 : date2 as String
     * @returns month diff as int
     * @author : Smita Dolas
     */
    public static int getTotalMonthDiff(String date,String date1)
    {
        int month=Integer.parseInt(date.substring((date.indexOf("/")+1),
                                   date.lastIndexOf('/')));
        int month1=Integer.parseInt(date1.substring((date1.indexOf("/")+1),
                                   date1.lastIndexOf('/')));

        int days = Integer.parseInt(date.substring(0,date.indexOf("/")));
        int days1 = Integer.parseInt(date1.substring(0,date1.indexOf("/")));

        int year= Integer.parseInt(date.substring(date.lastIndexOf('/')+1));
        int year1= Integer.parseInt(date1.substring(date1.lastIndexOf('/')+1));

            int yrDif = Math.max(year,year1) - Math.min(year,year1);
            int monthDif = Math.max(month,month1) - Math.min(month,month1);
            int daysDif = Math.max(days,days1) - Math.min(days,days1);

            if(month > month1 || days > days1)
            {
                if(daysDif > 14)
                {
                    if(yrDif == 0)
                    {
                        monthDif = monthDif - 1;
                    }
                    else
                    {
                        monthDif = (yrDif * 12)- monthDif - 1;
                    }
                }
                else
                {
                    if(yrDif == 0)
                    {
                       monthDif = monthDif - 0 ;
                    }
                    else
                    {
                       monthDif = (yrDif * 12) - monthDif - 0 ;
                    }
                }

            }
            else
            {
              if(daysDif > 14)
                {
                    monthDif = monthDif + 1 + (yrDif * 12);
                }
                monthDif = monthDif + 0 + (yrDif * 12);
            }
            return monthDif;
    }



     /*
     * Utility method to convert string representation of date to an integer
     * array of day, month, year form
     * @param sDate string representation of date of the format in dd/mm/yyyy
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static int[] getDate(String sDate)
    {

        int[] date = {
                        Integer.parseInt(sDate.substring(0,sDate.indexOf("/"))),
                        Integer.parseInt(sDate.substring((sDate.indexOf("/")+1), sDate.lastIndexOf('/'))),
                        Integer.parseInt(sDate.substring(sDate.lastIndexOf('/')+1))
                        };
        return date;
    }

    /*
     * To check if date one comes before another date or visa versa
     * @param date1 Date object
     * @param date2 Date object
     * @return if 0 then both dates are equal
     *            1 date1 comes before date2
     *            2 date2 comes before date1
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static int compareDates(java.util.Date date1, java.util.Date date2)
    {
        int res=0;
        if(date1.getTime()<date2.getTime()){
            res = 1;
        }else if(date1.getTime()>date2.getTime()){
            res = 2;
        }else if(date1.getTime()==date2.getTime()){
            res = 0;
        }
        return res;
    }


    /*
     * Checks of the checkDate parmeter is between the range of dates
     * @param date1 the start date
     * @param date2 the end date
     * @param checkDate the date to be checked
     * @return if true then checkDate is in between the range of dates.
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static boolean compareDates(java.util.Date date1, java.util.Date date2, java.util.Date checkDate)
    {
//         if((checkDate.getTime()>=date1.getTime()) && (checkDate.getTime()<=date2.getTime())){
//             return true;
//         }
//         else if((checkDate.getTime()<=date1.getTime()) && (checkDate.getTime()>=date2.getTime())){
//             return true;
//         }
//         else
//            return false;


        Calendar cal = Calendar.getInstance();

        cal.setTime(date1);
        String strmonth = cal.get(Calendar.MONTH)+"";
        String day = cal.get(Calendar.DATE)+"";
        if(day.length()==1)
        {
            day= "0"+day;
        }
        int month  = Integer.parseInt(strmonth)+1;
        strmonth = Integer.toString(month);
        if(strmonth.length()== 1)
        {
            strmonth = "0"+strmonth;
        }
        String firstdate = day+strmonth+cal.get(Calendar.YEAR);
//        System.out.println("firstdate :"+firstdate);

        cal.setTime(date2);
        strmonth = cal.get(Calendar.MONTH)+"";
        day = cal.get(Calendar.DATE)+"";
         if(day.length()==1)
         {
             day= "0"+day;
         }
        month  = Integer.parseInt(strmonth)+1;
        strmonth = Integer.toString(month);
        if(strmonth.length()== 1)
        {
            strmonth = "0"+strmonth;
        }
        String Seconddate = day+strmonth+cal.get(Calendar.YEAR);
     //   System.out.println("Seconddate :"+Seconddate);

        cal.setTime(checkDate);
        strmonth = cal.get(Calendar.MONTH)+"";
        day = cal.get(Calendar.DATE)+"";
         if(day.length()==1)
         {
             day= "0"+day;
         }
        month  = Integer.parseInt(strmonth)+1;
        strmonth = Integer.toString(month);
        if(strmonth.length()== 1)
        {
            strmonth = "0"+strmonth;
        }
        String currentDate = day+strmonth+cal.get(Calendar.YEAR);
   //     System.out.println("currentDate :"+currentDate);

        if(comparedates(firstdate,currentDate)==0 ||comparedates(Seconddate,currentDate)==0 )
        {
               return true;
        }
        if(comparedates(firstdate,currentDate)==2)
        {
           if(comparedates(Seconddate,currentDate)==1)
           {
               return true;
           }

        }
        if(comparedates(firstdate,currentDate)==1)
        {
           if(comparedates(Seconddate,currentDate)==2)
           {
               return true;
           }

        }else
        {
           return false;
        }
        return false;
    }
    /*
     * Concverts string representation of date to an java.util.Date object. The string format
     * should be of dd/mm/yyyy
     * @param sDate string representation of date of the format in dd/mm/yyyy
     * @return Date object
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static java.util.Date convert(String sDate)
    {

        int[] d = getDate(sDate);
        java.util.Calendar d1 = (java.util.Calendar.getInstance());

        d1.set(java.util.Calendar.YEAR, d[2]);
        d1.set(java.util.Calendar.MONTH, d[1]-1);
        d1.set(java.util.Calendar.DAY_OF_MONTH, d[0]);

        return d1.getTime();
    }

     /*
     * Purpose : Its gives the Difference between two Dates(in days,in month,in year)     *
     * Inputs  : i) date1 : Date1 in Date format
     *          ii) date  : Date2 in Date format
     *         iii) check : If Difference between two Dates have to calculate in Days then Input as "d"
     *                      If Difference between two Dates have to calculate in Months then Input as "m"
     *                      If Difference between two Dates have to calculate in Years then Input as "y"
     * @returns the diff as integer
     * @author : Smita Dolas
     */
    public static int dateDiff(java.util.Date date1 , java.util.Date date2,String check)
    {
        if(check.equals("d"))
        {
             final double MILLIS_PER_DAY = 24 * 60 * 60 * 1000L;
             double dif = (date2.getTime() - date1.getTime()) / (MILLIS_PER_DAY);
             return (int)normalround(dif);
        }

        if(check.equals("m"))
        {
            Calendar cal = Calendar.getInstance();
            Calendar cal1 = Calendar.getInstance();

            cal.setTime(date1);
            cal1.setTime(date2);
            int yearDiff = cal1.get(Calendar.YEAR) - cal.get(Calendar.YEAR);

            int diff = 12 - (cal.get(Calendar.MONTH) + 1);
            int diff1 = 12 - (cal1.get(Calendar.MONTH) + 1);

            if(diff > diff1)
            {
                return (12*yearDiff) + (diff - diff1) ;
            }
            else if(diff1 > diff)
            {
                return (12*yearDiff) - (diff1 - diff);
            }
            else
            {
                return (12*yearDiff);
            }
        }

        if(check.equals("y"))
        {
            Calendar cal = Calendar.getInstance();
            Calendar cal1 = Calendar.getInstance();

            cal.setTime(date1);
            cal1.setTime(date2);

            return cal1.get(Calendar.YEAR) - cal.get(Calendar.YEAR);
        }
        return 0;
    }
     /*
     * Purpose : Its gives Number of days in a month
     * Inputs  : i) Month ii) Year
     * @returns the days in integer
     * @author : Smita Dolas
     */
    public static int daysInMonth(int month,int year)
    {
       int daysInMonth=0;
     //  int month=Integer.parseInt(sDate.substring((sDate.indexOf("/")+1), sDate.lastIndexOf('/')));
    //   int year= Integer.parseInt(sDate.substring(sDate.lastIndexOf('/')+1));

       switch(month)
       {           
           case 1:
               daysInMonth = 31;
               break;
           case 2:
               if(checkIfLeapYear(year))
               {
                   daysInMonth = 29;
               }else
               {
                   daysInMonth = 28;
               }
               break;
           case 3:
               daysInMonth = 31;
               break;
           case 4:
               daysInMonth = 30;
               break;
           case 5:
               daysInMonth = 31;
               break;
           case 6:
               daysInMonth = 30;
               break;
           case 7:
               daysInMonth = 31;
               break;
           case 8:
               daysInMonth = 31;
               break;
           case 9:
               daysInMonth = 30;
               break;
           case 10:
               daysInMonth = 31;
               break;
           case 11 :
               daysInMonth = 30;
               break;
           case 12 :
               daysInMonth = 31;
               break;

       }
       return daysInMonth;
    }

    public static int getMonthinNo(String month)
    {
        String m=month.substring(0,3);

        if(month.equalsIgnoreCase("January") || month.equalsIgnoreCase(m))
        {
            return 1;
        }if(month.equalsIgnoreCase("February") || month.equalsIgnoreCase(m))
        {
            return 2;
        }if(month.equalsIgnoreCase("March") || month.equalsIgnoreCase(m))
        {
            return 3;
        }if(month.equalsIgnoreCase("April") || month.equalsIgnoreCase(m))
        {
            return 4;
        }if(month.equalsIgnoreCase("May") || month.equalsIgnoreCase(m))
        {
            return 5;
        }if(month.equalsIgnoreCase("June") || month.equalsIgnoreCase(m))
        {
            return 6;
        }if(month.equalsIgnoreCase("July") || month.equalsIgnoreCase(m))
        {
            return 7;
        }if(month.equalsIgnoreCase("August") || month.equalsIgnoreCase(m))
        {
            return 8;
        }if(month.equalsIgnoreCase("September") || month.equalsIgnoreCase(m))
        {
            return 9;
        }if(month.equalsIgnoreCase("October") || month.equalsIgnoreCase(m))
        {
            return 10;
        }if(month.equalsIgnoreCase("November") || month.equalsIgnoreCase(m))
        {
            return 11;
        }if(month.equalsIgnoreCase("December") || month.equalsIgnoreCase(m))
        {
            return 12;
        }
        return 1;
    }
    /*
     * Purpose : Check the current Year is a Leap year or not
     * Inputs  : i) Year : year as integer
     * @returns the True for Leap Year
     * @returns the False for not a Leap Year
     * @author : Smita Dolas
     */
    public static boolean checkIfLeapYear(int year)
    {
       if (year % 4 == 0)
       {
	    // Is year Divisible by 4 but not 100?
	    if (year % 100 != 0)
            {

                return true;
            }
	    // Is year Divisible by 4 and 100 and 400?
	    else if (year % 400 == 0)
            {

                return true;
	    }
	    // It is Divisible by 4 and 100 but not 400!
	    else
            {

                return false;
	    }
	}
	// It is not divisible by 4.
	else
        {

            return false;
	}
    }
    /*
     * Purpose : Convert the String date in (dd/mm/yyyy) format
     * Inputs  : i) date : date as String
     * @returns the String date(dd/mm/yyyy)     *
     * @author : Smita Dolas
     */
    public static String dateFormat(String date)
    {
         String dateNew = date.substring(0,2) + "/" +
                          date.substring(2,4) + "/" +
                          date.substring(4,date.length());

         return dateNew;

    }
     /*
     * Purpose : To calculate the date , its add (Days,Month,year)
     *           to the provided date.
     * Inputs  : i) check : If Days have to add in Provided date then Input as "d"
     *                      If Month have to add in Provided date then Input as "m"
     *                      If Year have to add in Provided date then Input as "y"
     *          ii) date  : Date in Date format
     *         iii) add   : add days,month,year as Integer
     * @returns the string date
     * @author : Smita Dolas     *
     */
    public static java.util.Date dateAdd(String check,java.util.Date date,int add)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        long t = 0;
        t = date.getTime();

        final long MILLIS_PER_DAY = 24 * 60 * 60 * 1000L;

        if(check.equals("d"))
        {
            t += add * MILLIS_PER_DAY;
            cal.setTime(new Date(t));
            return convert(Integer.toString(cal.get(Calendar.DAY_OF_MONTH))+"/"+Integer.toString(cal.get(Calendar.MONTH) + 1) + "/" + Integer.toString(cal.get(Calendar.YEAR)));
        }
        if(check.equals("m"))
        {
              int Days=0;
              int Month=0;
              int Year=0;
              int i=0;

              Days = cal.get(Calendar.DAY_OF_MONTH) ;
              Month =cal.get(Calendar.MONTH) + 1 + add ;
              Year = cal.get(Calendar.YEAR);

              if(Month > 12)
              {
                  while(Month > 12)
                  {
                      i++;
                      Month = Month - 12;
                  }
                  Year = Year + i;
              }
              int days=daysInMonth(Month, Year);
              if(Days > days)
              {
                  Days = days;

              }
              return convert(Days + "/" + Month + "/" + Year);
        }
        if(check.equals("y"))
        {
            return convert(Integer.toString(cal.get(Calendar.DAY_OF_MONTH)) +"/"+ Integer.toString(cal.get(Calendar.MONTH) + 1)  + "/" +
                     Integer.toString(cal.get(Calendar.YEAR) + add));
        }
        return convert("");
    }
/*
     * Purpose : To calculate the date , its Subtract (Months,Year,Days) from the provided date.     *
     * Inputs  : i) check : If Days have to add in Provided date then Input as "d"
     *                      If Month have to add in Provided date then Input as "m"
     *                      If Year have to add in Provided date then Input as "y"
     *          ii) date  : Date in Date format
     *         iii) add   : add days,month,year as Integer
     * @returns the string date
     * @author : Smita Dolas     *
     */
    public static java.util.Date dateSubtract(String check,java.util.Date date,int subtract)
    {
        Calendar cal = Calendar.getInstance();
        if(check.equals("m"))
        {
              int Days=0;
              int Month=0;
              int Year=0;
              cal.setTime(date);
              int i=0;

              Days = cal.get(Calendar.DAY_OF_MONTH) ;
              Month =cal.get(Calendar.MONTH) + 1 - subtract ;
              Year = cal.get(Calendar.YEAR);

              if(Month < 0)
              {
                  while(Month < 0)
                  {
                      i++;
                      Month = Month + 12;
                  }
                  Year = Year - i;
              }
              if(Month == 0)
              {
                  Month =12;
                  Year = Year -1;
              }

            return convert(Days + "/" + Month + "/" + Year);
        }
        return convert("");
    }

     /**
     * Equalte the function to general rounding like in excel
     * @param val Number to be rounded
     * @return The real part of the value that was to be rounded
     * @throws Exception
     */
    public static long round(double val) throws Exception{
        try{
            String s = ""+val;
            long result = 0;
            s =  s.substring((s.indexOf(".")+1), (s.indexOf('.')+2));
            int g = Integer.parseInt(s);
            if(g > 0){
                if(g <=5){
                   result = (long)val;
                }else{
                    result = (long)val + 1;
                }
            }else if (g == 0){
                result = (long) val;
            }
            return result;
        }catch(Exception e)
        {
            throw e;
        }

    }


      /**
     * Clone of the java.lang.Math.pow() function.
     * @param x the base value
     * @param y the exponent
     * @return the calculate x^y
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static double pow(double x, double y)
    {
        //Convert the real power to a fractional form
        int den = 1024; //declare the denominator to be 1024

        /*Conveniently 2^10=1024, so taking the square root 10
        times will yield our estimate for n.  In our example
        n^3=8^2    n^1024 = 8^683.*/

        int num = (int)(y*den); // declare numerator

        int iterations = 10;  /*declare the number of square root
            iterations associated with our denominator, 1024.*/

        double n = Double.MAX_VALUE; /* we initialize our
            estimate, setting it to max*/

        while( n >= Double.MAX_VALUE && iterations > 1)
        {
            /*  We try to set our estimate equal to the right
            hand side of the equation (e.g., 8^2048).  If this
            number is too large, we will have to rescale. */
            n = x;

            for( int i=1; i < num; i++ )
            {
                n*=x;
            }

            /*here, we handle the condition where our starting
            point is too large*/
            if( n >= Double.MAX_VALUE )
            {
                iterations--;  /*reduce the iterations by one*/

                den = (int)(den / 2);  /*redefine the denominator*/

                num = (int)(y*den); //redefine the numerator
            }
        }

        /*************************************************
        ** We now have an appropriately sized right-hand-side.
        ** Starting with this estimate for n, we proceed.
        **************************************************/
        for( int i = 0; i < iterations; i++ )
        {
            n = java.lang.Math.sqrt(n);
        }
        // Return our estimate
        return n;
    }

    public static double pow1(double a, int b)
    {
    double r = 1D;

    if (b == 1)
    {
      return a;
    }

    if ((b == 0) || (a == 1D))
    {
      return 1D;
    }

    if (a == 0D)
    {
      return 0D;
    }

    if ((a > 0D) || (a < 0D))
    {
      int i;
      if (b > 0)
      {
        for (i = 0; i < b; ++i)
        {
          r *= a;
        }
      }
      if (b < 0)
      {
        for (i = b; i < 0; ++i)
        {
          r *= a;
        }
        r = 1D / r;
      }
    }

    return r;
  }

    /**
     * Calculate the present vlaue based on the formula
     * PV = (FV / ((1+Rate)^Nper));
     * @param Rate The interest rate on the account per period
     * @param NoPeriod No of periods
     * @param Pmt  The amount of each periodic payment, usually a negative amount.
     * @param FV   Specifying future value or cash balance you want after you've made the final payment.
     * @param Due  Specifies when payments are due.
     * @return present value calculate
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static double presentValue(double Rate, int NoPeriod, double Pmt, double FV, double Due) throws Exception
    {
        //NoPeriod - No of periods
        //Pmt  - The amount of each periodic payment, usually a negative amount.
        //Rate - The interest rate on the account per period
        //FV   - Specifying future value or cash balance you want after you've made the final payment.
        //Due  - Specifies when payments are due.
        //Function PV(Rate As Double, NPer As Double, Pmt As Double, [FV], [Due]) As Double
        //Formula  ----  PV = FV /(1+Rate)^NPer
        double pv = (FV * pow1((1 + Rate), -NoPeriod));

        return pv;
    }
   /*
     * Calculate the present vlaue based on the formula
     * FV = (PV / ((1+Rate)^Nper));
     * @param Rate The interest rate on the account per period
     * @param NoPeriod No of periods
     * @param Pmt  The amount of each periodic payment, usually a negative amount.
     * @param FV   Specifying future value or cash balance you want after you've made the final payment.
     * @return present value calculate
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
     public static double futureValue(double Rate, int NoPeriod, double Pmt, double PV) throws Exception
    {
        double FV = PV * pow((1 + Rate), NoPeriod);
        return roundValue(FV, 0);
    }

      double fv(double r, int nper, double c, double pv, int type) {
        double fv = -(c * (MathFunctions.pow(1 + r, nper) - 1) / r + pv
                        * MathFunctions.pow(1 + r, nper));

        return fv;
    }
    /*
     * Function help in calculation for rounding value of the fval, to fno decimal places
     * @param fval the number to be rounded.
     * @param fno the number of decimal places the rounding is to be done.
     * @return the rounded value
     * @author Nimit Hingu <nimith@insuremagic.com>
     */
    public static double roundValue(double fval, int fno) throws Exception
    {
        try
        {
            double p = pow(10, fno);

            return (((long)((fval * p) + 0.5)) / p);
        } catch (Exception e)
        {
            throw e;
        }
    }

    /*
     * Purpose : To Calculate the End Date of the Month(EOM).For particular month it
     *           checks in whether its end date is 30 or 31
     * Inputs  : CalcDate :-Calculation Date as Date
     * Outputs : End Date of the Month as Date
     * @author : Smita Dolas
     *
     */
    public static java.util.Date calcEOM(java.util.Date CalcDate)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(CalcDate);

        if((cal.get(Calendar.MONTH ) + 1) == 12)
        {
            return dateAdd("d",convert("01/" + "01/" + Integer.toString(cal.get(Calendar.YEAR) + 1)),-1);
        }
        else
        {
             return dateAdd("d",convert("01/" + Integer.toString(cal.get(Calendar.MONTH) + 1)+ "/"+ Integer.toString(cal.get(Calendar.YEAR))),-1);
        }

    }

    /*
     * Purpose : To Calculate Dummy FUP Date in case of fully paid up Policies. FUP Dates
     *           are required in case of Bonus Calculations.
     * Inputs  : CommDate :- Policy Commencement Date  As Date
     *           CalcDate :- Calculation Date As Date (The date on which the calculation
     *                           is required to be done may be future date in case of WonderPlans
     * Outputs : Dummy Date As Date
     * @author : Smita Dolas
     */
    public static java.util.Date calcDummyFUPDate(java.util.Date CommDate,java.util.Date CalcDate,String payMode)
    {
     /*
     * Dummy FUP Date=Day And Month of Commencement Date  & Year of Calculation Date
     * If Dummy FUP Date Calculated is less than Calculation Date, Add 1 year to it
     */
     Calendar cal = Calendar.getInstance();
     Calendar cal1 = Calendar.getInstance();
     Calendar cal2 = Calendar.getInstance();

     cal1.setTime(CommDate);
     cal2.setTime(CalcDate);

     java.util.Date dummyDate;

     cal.setTime(calcEOM(convert("01/" + Integer.toString(cal1.get(Calendar.MONTH) + 1) + "/" + Integer.toString(cal2.get(Calendar.YEAR)))));


      if(cal1.get(Calendar.DAY_OF_MONTH) > cal.get(Calendar.DAY_OF_MONTH))
      {
          dummyDate = calcEOM(convert("01/" + Integer.toString(cal1.get(Calendar.MONTH) + 1) + "/" + Integer.toString(cal2.get(Calendar.YEAR))));

      }
      else
      {
         dummyDate = convert(Integer.toString(cal1.get(Calendar.DAY_OF_MONTH)) + "/" + Integer.toString(cal1.get(Calendar.MONTH) + 1) + "/" + Integer.toString(cal2.get(Calendar.YEAR)));

      }

   //   if((compareDates(dummyDate, CalcDate)== 1) ||
    //            (compareDates(dummyDate, CalcDate == 0)))
     if(dummyDate.getTime() <= CalcDate.getTime())
     {
         dummyDate= dateAdd("y", dummyDate,1);

     }

      // This Dummy Date is Calculated based on the PaymentMode
      if(payMode != "Yearly")
      {
          dummyDate= dateAdd("y", dummyDate,-1);

          do
          {
              dummyDate= dateAdd("m",dummyDate,getDiviFact(payMode));

          }while(MathFunctions.compareDates(dummyDate,CalcDate) > 2);
       /*   while(convert(dummyDate).getTime() > convert(CalcDate).getTime())
          {
              dummyDate= dateAdd("m",dummyDate,getDiviFact(payMode));
              System.out.println("Dummy Date:: "+dummyDate);
          }*/
      }

      return dummyDate;
   }

    /*
     * Purpose : Gives division factor according to the Mode
     * Inputs  : i) Mode : Mode as String
     * @returns the divi Factor as int
     * @author : Smita Dolas
     */
     public static int getDiviFact(String mode)
     {
        int month = 0;

        if (mode.equals("Yearly") || mode.equals("Single"))
        {
            month = 12;
        } else if (mode.equals("Half Yearly")) {
            month = 6;
        } else if (mode.equals("Quarterly")) {
            month = 3;
        } else if (mode.equals("Monthly") || mode.equals("SSS"))
        {
            month = 1;
        }
        return month;
    }

     /*
     * Purpose : Get the Diff of Year,Month,Days between two Dates
     * Inputs  : i) StartDate : In Date Format
      *          ii) Enddate : In Date Format
     * @returns the Array of Diff ie Arr[0] will be Year
     * Arr[1] will be Month
     * Arr[2] will be Days
     * @author : Smita Dolas
     */
     public static int[] getDiffInYMD(java.util.Date startDate,java.util.Date endDate)
     {
         Calendar cal = Calendar.getInstance();
         Calendar cal1 = Calendar.getInstance();

         java.util.Date laterDate = null,earlyDate = null;

         if(startDate.getTime() == endDate.getTime())
         {
             int[] d ={0,0,0};
             return d;

         }
         else
         {if(startDate.getTime() > endDate.getTime())
         {
             laterDate = startDate;
             earlyDate = endDate;
         }
         else
         {
             laterDate = endDate;
             earlyDate = startDate;
         }
         cal.setTime(laterDate);
         cal1.setTime(earlyDate);

         int months = dateDiff(earlyDate,laterDate, "m");

         if(cal1.get(Calendar.DAY_OF_MONTH) > cal.get(Calendar.DAY_OF_MONTH))
         {
             if((cal1.get(Calendar.DAY_OF_MONTH) == daysInMonth((cal1.get(Calendar.MONTH) + 1), cal1.get(Calendar.YEAR))) &&
                 (cal.get(Calendar.DAY_OF_MONTH) == daysInMonth((cal.get(Calendar.MONTH) + 1), cal.get(Calendar.YEAR))))
             {
             }
             else
             {
                 months = months - 1;
             }
         }
         if(months == 0)
         {
             int[] d={ (int)(months / 12.0D),
                   (months - ((int)(months / 12.0D) * 12)),
                    dateDiff(earlyDate,laterDate,"d")
                   };
               return  d;
         }else
         {
         // d[0]= Year,d[1]= Month,d[2]=days
         int[] d={ (int)(months / 12.0D),
                   (months - ((int)(months / 12.0D) * 12)),
                   dateDiff(dateAdd("m",earlyDate,months),laterDate,"d")
                   };
         return  d;
         }
         }
     }

     public static int getAnnualModeFactor(String mode)
     {
        int month = 0;

        if (mode.equals("Yearly") || mode.equals("Single") || mode.equals("All"))
        {
            month = 1;
        } else if (mode.equals("Half-Yearly")) {
            month = 2;
        } else if (mode.equals("Quarterly")) {
            month = 4;
        } else if (mode.equals("Monthly") || mode.equals("SSS"))
        {
            month = 12;
        }
        return month;
    }
    public static int comparedates(String date1,String date2)
    {
     int res = 0;
     String stryear1 = date1.substring(4,date1.length());
     String stryear2 = date2.substring(4,date1.length());

     int year1 = Integer.parseInt(stryear1);
     int year2= Integer.parseInt(stryear2);

     if(year1>year2){

         res = 1;
         return res;
     }else if(year1<year2){

         res = 2;
         return res;
     }else{
         String strmonth1 = date1.substring(2,4);
         String strmonth2 = date2.substring(2,4);
         int month1 = Integer.parseInt(strmonth1);
         int month2 = Integer.parseInt(strmonth2);
         if(month1>month2){

              res = 1;
              return res;
         }
         else if(month1<month2){

              res = 2;
              return res;
         }else{
             String strday1 = date1.substring(0,2);
             String strday2 = date2.substring(0,2);

             int day1 = Integer.parseInt(strday1);
             int day2 = Integer.parseInt(strday2);
             if(day1>day2){

                  res = 1;
                  return res;
             }else if(day1<day2){

                  res = 2;
                  return res;
             }else{

                  res = 0;
                  return res;
             }
         }
     }
    }

    public static String getTodayDate()
    {
         Calendar cal = Calendar.getInstance();
         String date = Integer.toString((cal.get(Calendar.DATE)));
         String month = Integer.toString((cal.get(Calendar.MONTH) + 1));
         if(date.length() == 1)
         {
              date = "0" + date;
         }
         if(month.length() == 1)
         {
              month = "0" + month;
         }
             return date + month + Integer.toString(cal.get(Calendar.YEAR)).substring(2,4);
    }

    public static String dateWithoutslash(String date)
    {
     String temp1 = date.substring(0,2);
     String temp2 = date.substring(3,5);
    // System.out.println("modified Date :"+temp1+temp2+date.substring(6,date.length()));
     return temp1+temp2+date.substring(6,date.length());
    }
}

