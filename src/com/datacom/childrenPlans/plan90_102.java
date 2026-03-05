package com.datacom.childrenPlans;

import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import com.datacom.mmpc.validatePlans;
/**
 *
 * @author smitad
 */
public class plan90_102
{
    int maturitySA; // Maturity SA in terms of %.......
    int ylyBonusCode; // Yearly Bonus Code...........
    int termBonusCode;
    String type; // type of SAB.....
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
    private String mMode; 
    private String mReturns; 
    private double yearly_rebate;
    private double halfyearly_rebate;
    private double rsum;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long sprem;
    private validatePlans mappMIDlet;
    //private PremiumCalculations mappMIDlet;
    //private MedicalReqment mMedicalReqment;
    private String rs; 
    private double premiumRate;
    //private String mMediReq;
    private String mPWBRider;
    private double PWBRate;
   // private UserDetails mUserDetails;
    private String mResultStr;
    private double sum;
    private int flag;
    private int mPlan;
    public final int pwbtable;
    private int mTermRiderSA;
    private int mCIRSA;
    private int mDabSum;
    public final String filename90;
    private long pprem;
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;
     

    public plan90_102(validatePlans childernPlan)
    {
       this.mappMIDlet=childernPlan;
       this.maturitySA=100;//for plan 102
       this.ylyBonusCode=2;
       this.termBonusCode=1;
       this.type=null;//for plan 102
       this.pwbtable=2;//for plan 90
       this.filename90="props/Children Plans/plan90/plan90_";//for plan 90

   }
   public String[][] getTermRange()//for plan 102
   {
        return new String[][]
        {
            {"0","(20 to 30, 35, 40, 45)"},{"1","(19 to 29, 34, 39, 44)"},{"2","(18 to 28, 33, 38, 43)"},{"3","(17 to 27, 32, 37, 42)"},
            {"4","(16 to 26, 31, 36, 41)"},{"5","(15 to 25, 30, 35, 40)"},{"6","(15 to 24, 29, 34, 39)"},{"7","(15 to 23, 28, 33, 38)"},{"8","(15 to 22, 27, 32, 37)"},
            {"9","(15 to 21, 26, 31, 36)"},{"10","(15 to 20, 25, 30, 35)"},{"11","(15 to 19, 24, 29, 34)"},{"12","(15 to 18, 23, 28, 33)"},

        };
   }

   public String[][] getTermRange1()//for plan 102
   {
        return new String[][]
        {
          {"0","20","30","45"},{"1","19","29","44"},{"2","18","28","43"},{"3","17","27","42"},{"4","16","26","41"},{"5","15","25","40"},
            {"6","15","24","39"},{"7","15","23","38"},{"8","15","22","37"},{"9","15","21","36"},{"10","15","20","35"},{"11","15","19","34"},{"12","15","18","33"},

        };
   }
 
   public String prem90_102(UserDetails userDetails)
   {       
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
        
         //System.out.println("In plan90_102...... " + mPWBRider);

         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;

    
         if(mPlan==90)
         {
        	  mPPT = mTerm;//
              mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
              mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));           
              mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));  
              premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Children Plans/plan90/plan90_"+Integer.toString(mAge)+".txt");           	
             
         }else if(mPlan == 102)
         {
            mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
            premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Children Plans/plan102/plan102_"+Integer.toString(mAge)+".txt");//
         }        
         
         this.rsum=validatePlans.getHighSumRebate(mSA);

         if(mSA>=10000000)
         {
            flag = 0;
            sum = (mSA/1000.0D);
         }else
         {
            flag = 1;
            sum = mSA;
         }
         getPremiumForAll();

         displayPremium();

         displayReturns();

         return this.rs;
    }
   
   public void checkResult()
   {
       if(this.yprem<1200){
           this.yprem=1200;
       }
       if(this.hprem<600){
           this.hprem=600;
       }
       if(this.qprem<300){
           this.qprem=300;
       }
       if(this.mprem<75){
           this.mprem=75;
       }
       if(mPlan == 90)
       { if(this.pprem<75)
            {
              this.pprem=75;
            }
       }else if(mPlan ==102)
       {
        if(this.sprem<75)
        {
           this.sprem=75;
        }
      }
   }
   
   public String getModePremium()
   {
        if(mMode.equals("Yearly"))
           {
               yprem=MathFunctions.concate(mappMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
               getAllRiders();
               return "Yly- Rs." + yprem;
           }else if(mMode.equals("Half-Yearly"))
           {
               hprem=MathFunctions.concate(mappMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
               getAllRiders();
               return  "Hly- Rs." + hprem;
           }else if(mMode.equals("Quarterly"))
           {
               qprem=MathFunctions.concate(mappMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
               getAllRiders();
               return "Qly- Rs." + qprem;
           }else if(mMode.equals("Monthly"))
           {
               mprem=MathFunctions.concate(mappMIDlet.getMonthly(sum,premiumRate,rsum),flag);
               getAllRiders();
               return  "Mly- Rs." + mprem;
           }else if(mPlan == 90)
           {
               if(mMode.equals("SSS"))
                {
                   pprem=MathFunctions.concate(mappMIDlet.getSSS(sum,premiumRate,rsum),flag);
                   getAllRiders();
                   return  "SSS- Rs." + pprem;
                }
           }else if(mPlan == 102)
           {
             if(mMode.equals("Single"))
             {
               this.mPPT=1;
               premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan102/plan102_"+Integer.toString(mAge)+".txt");
               sprem=MathFunctions.concate(mappMIDlet.getSingle(sum,premiumRate,rsum),flag);
               getAllRiders();
               return  "Sng- Rs." + sprem;
             }
           }
       return "";
   }
   
   private void getPremiumForAll()
   {
     if(mMode.equals("All"))
     {
         this.yprem=MathFunctions.concate(mappMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
         this.hprem=MathFunctions.concate(mappMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
         this.qprem=MathFunctions.concate(mappMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
         this.mprem=MathFunctions.concate(mappMIDlet.getMonthly(sum,premiumRate,rsum),flag);

         if(mPlan==90)
         {
             this.pprem=MathFunctions.concate(mappMIDlet.getSSS(sum,premiumRate,rsum),flag);
         }else if(mPlan==102)
         {
            premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan102/plan102_"+Integer.toString(mAge)+".txt");
            this.sprem= MathFunctions.concate(mappMIDlet.getSingle(sum,premiumRate,rsum),flag);
         }
         getAllRiders();
     }
   }
   
   private void displayPremium()
   {
     if(mMode.equals("All"))
     {  if(mPlan == 90){
            if (mPPT != 1)
          {
            this.rs = mappMIDlet.getResult() + " under MARRIAGE/EDUCATION ANNUITY " +
                      "WITH PROFIT PLAN (Plan No.-90) for SA:" + mSA + " Term:" + mTerm + " PPT:" + mTerm + ""+
                      mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." +
                      this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." +
                      this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
          }
        }else if(mPlan == 102){
         this.rs = mappMIDlet.getResult() +
                 " under JEEVAN KISHORE PLAN (Plan No.-102) for SA:" +
                 mappMIDlet.getFields()+
                 mResultStr + "\n"+ "Yly- Rs." +
                 this.yprem + "\n" + "Hly- Rs." +
                 this.hprem + "\n" + "Qly- Rs." +
                 this.qprem + "\n" + "Mly- Rs." +
                 this.mprem + "\n" + "Sng- Rs." +
                 this.sprem + "\n" ;
        }

     }
     else
     {
        String modePrem=getModePremium();
        if(mPlan == 90){
             this.rs = mappMIDlet.getResult() + " under MARRIAGE/EDUCATION ANNUITY WITH PROFIT PLAN (Plan No.-90) for SA:" +  mSA + " Term:" + mTerm + " PPT:" + mTerm + "" + mResultStr + "\n"+ modePrem + "\n";
        }else if(mPlan== 102){
             this.rs =  mappMIDlet.getResult() + " under JEEVAN KISHORE PLAN (Plan No.-102) for SA:" +mappMIDlet.getFields()+  mResultStr + "\n"+modePrem + "\n" ;
        }
     }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        if(mPlan == 90){
        	validatePlans.SSLPremium=this.pprem;
        }else if(mPlan == 102){
        	validatePlans.singleModePremium=this.sprem;
        }
   }
   
   private void displayReturns()
   {
        if(mReturns.equals("Yes"))
        {
             int term_end=mAge+mTerm;
             long bonus = mappMIDlet.getBonus(ylyBonusCode);
             long FAB = mappMIDlet.getTermBonus(termBonusCode);

             long totalBonus=bonus + FAB;

             long total=mSA + totalBonus;
             if (FAB > 0)
             {
             this.rs=this.rs+"\n"+"Appr. Rtns at Age "+ term_end + "\n"+"SA- "+mSA+ "\n"+ "Bonus- "+bonus+ "\nFAB- " + FAB +"\n"+ "Total- " + total;
             }
             else
             {
             this.rs=this.rs+"\n"+"Appr. Rtns at Age "+ term_end + "\n"+"SA- "+mSA+ "\n"+ "Bonus- "+ bonus + "\n"+ "Total- " + total;
             }
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=bonus;
             validatePlans.fab=FAB;
             validatePlans.totalBonus=total;
        }
   }
   
   private void getAllRiders()
   {  if(mPlan==90)
      {
       dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;dabSUMP=0;
       TrPremY=0;TrPremH=0;TrPremQ=0;TrPremM=0;TrPremP=0;
       CIRPremY=0;CIRPremH=0;CIRPremQ=0;CIRPremM=0;CIRPremP=0;
       PwbPremY=0;PwbPremH=0;PwbPremQ=0;PwbPremM=0;PwbPremP=0;

       if(!(Integer.toString(mDabSum).equals("0")))
       {
          long[] d=mappMIDlet.getDABRate1(mDabSum);
          dabSUMY=d[0];
          dabSUMH=d[1];
          dabSUMQ=d[2];
          dabSUMM=d[3];
          dabSUMP=d[4];
       }
       if(!(Integer.toString(mTermRiderSA).equals("0")))
       {
         long[] t=mappMIDlet.getTermRiderSum(mTermRiderSA);
         TrPremY=t[0];
         TrPremH=t[1];
         TrPremQ=t[2];
         TrPremM=t[3];
         TrPremP=t[4];
         //System.out.println("TR Y : " + t[0] + "\nTR H : "+ t[1] + "\nTR Q : "+t[2] + "\nTR M : " + t[3] + "\nTR P : " + t[4]);
       }
     //  //System.out.println("DAB Y : " + d[0] + "\nDAB H : "+ d[1] + "\nDAB Q : "+d[2] + "\nDAB M : " + d[3] + "\nDAB P : " + d[4]);
    //   //System.out.println("TR Y : " + t[0] + "\nTR H : "+ t[1] + "\nTR Q : "+t[2] + "\nTR M : " + t[3] + "\nTR P : " + t[4]);

       if(!(Integer.toString(mCIRSA).equals("0")))
       {
          long[] c=mappMIDlet.getCIRSum(mCIRSA);
          CIRPremY=c[0];
          CIRPremH=c[1];
          CIRPremQ=c[2];
          CIRPremM=c[3];
          CIRPremP=c[4];
       }
       if(mPWBRider.equals("Yes"))
       {
          PwbPremY= MathFunctions.normalround(((yprem+dabSUMY+TrPremY)/100.0D)*PWBRate);
          PwbPremH=MathFunctions.normalround((((hprem+dabSUMH+TrPremH)/100.0D)*PWBRate));
          PwbPremQ= MathFunctions.normalround((((qprem+dabSUMQ+TrPremQ)/100.0D)*PWBRate));
          PwbPremM= MathFunctions.normalround((((mprem+dabSUMM+TrPremM)/100.0D)*PWBRate));
          PwbPremP=MathFunctions.normalround((((pprem+dabSUMP+TrPremP)/100.0D)*PWBRate));
       }
       //System.out.println("Pwb Yly :: " + PwbPremY);
      this.yprem =this.yprem + dabSUMY+TrPremY+CIRPremY+PwbPremY;
      this.hprem =this.hprem + dabSUMH+TrPremH+CIRPremH+PwbPremH;
      this.qprem =this.qprem + dabSUMQ+TrPremQ+CIRPremQ+PwbPremQ;
      this.mprem =this.mprem + dabSUMM+TrPremM+CIRPremM+PwbPremM;
      this.pprem =this.pprem + dabSUMP+TrPremP+CIRPremP+PwbPremP;
      } else if(mPlan == 102){
        if(mPWBRider.equals("Yes"))
        {
          this.yprem = this.yprem + MathFunctions.normalround(((PWBRate-(PWBRate*0.03))/100.0D)*this.yprem);           
          this.hprem =this.hprem + MathFunctions.normalround(((PWBRate-(PWBRate*0.015))/100.0D)*this.hprem);
          this.qprem =this.qprem + MathFunctions.normalround((PWBRate*this.qprem)/100.0D);
          this.mprem =this.mprem + MathFunctions.normalround(((PWBRate+(PWBRate*0.015))/100.0D)*this.mprem);
        }
      }
      checkResult();
   }

}



