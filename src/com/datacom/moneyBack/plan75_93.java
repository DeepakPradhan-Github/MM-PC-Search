package com.datacom.moneyBack;

import android.util.Log;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;
public class plan75_93
{    
    private final String type;
    private String rs;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;   
    private String mMode;
    private String mReturns;
//    private String mMediReq;
    private int mDabSum;   
    private double rsum;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private double premiumRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
//    private MedicalReqment mMedicalReqment;
    private int mTermRiderSA;
    private int mCIRSA;
    private String mPWBRider;   
    private double PWBRate;   
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP;   
    public int pwbtable;
    private validatePlans mAppMIDlet;
    private String[] SBYear;
    private String[] SBRate;
    private final int termBonusCode;
    private final int ylyBonusCode;
    private final int maturitySA;
//  private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;  
    private int mPlan;
    private String title;
    private String[][] SB;
    public final String filename75;
    public final String filename93;

    public plan75_93(validatePlans midlet)
    {
        mAppMIDlet = midlet;      
        this.maturitySA=40;
        this.ylyBonusCode=3;
        this.termBonusCode=2;
        this.pwbtable=2;
        this.type="A";
        
        this.filename75="props/Money Back Plans/plan75/plan75_";
        this.filename93="props/Money Back Plans/plan93/plan93_";
    }   

    public String prem75_93(UserDetails userDetails)
    {
 //        mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));       
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
//         mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         Log.i(" In plan75_93.......................","");

         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;         
         
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));

         if(mPlan == 75){
            title=" under MONEY BACK PLAN (Plan No.-75) for SA:";
//          premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"/props/Money Back Plans/plan75/plan75.txt");
          premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Money Back Plans/plan75/plan75.txt");  
         }else if(mPlan == 93){
            title=" under NEW MONEY BACK PLAN (Plan No.-93) for SA:";
//          premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"/props/Money Back Plans/plan93/plan93.txt");
          premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Money Back Plans/plan93/plan93.txt");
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

//         displayMediReqments();

         return this.rs;
     } 

    private void getPremiumForAll()
    {
         if(mMode.equals("All"))
         {            
             this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
             this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
             this.mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);
             this.pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
                       
             getAllRiders();
         }
    }

    private void displayPremium()
    {
        if(mMode.equals("All"))
        {           
            if(mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult()+ title + mAppMIDlet.getFields() +mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
             String modePrem=getModePremium();
             
            this.rs = mAppMIDlet.getResult()+ title + mAppMIDlet.getFields() + mResultStr + "\n" + modePrem + "\n";
        }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        validatePlans.SSLPremium=this.pprem;
    }

    private void displayReturns()
    {
        if(mReturns.equals("Yes"))
        {
            if(mPlan == 75 )
            {
                this.SB=new String[][]
                {
                  {"5","20"}, {"10","20"}, {"15","20"},
                };
            }
            else if(mPlan == 93)
            {
                this.SB=new String[][]
                {
                     {"5","15"}, {"10","15"}, {"15","15"}, {"20","15"},
                };

            }
             getSBYrRate();
           
             int term_end=mAge+mTerm;

             Vector v= new Vector();
             v = (Vector) mAppMIDlet.getSB(1,type,SBYear,SBRate);
             
             this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;
             for(int i=0;i<SB.length*2;i++)
             {
                this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                i++;
             }

             long Bonus = mAppMIDlet.getBonus(ylyBonusCode);
             long FAB = mAppMIDlet.getTermBonus(termBonusCode);
             long totalBonus=Bonus+FAB;
             
             this.rs=this.rs+"\n"+ ((maturitySA*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=Bonus;
             validatePlans.fab=FAB;
             validatePlans.maturityAmt=((maturitySA*((mSA)/100))+totalBonus);
             validatePlans.sb=v;
             // System.out..println("Result  ::: "+this.rs);
        }
    }

//    private void displayMediReqments()
//    {
//         if(mMediReq.equals("Yes"))
//         {
//            mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//         }
//    }

    private void checkResult()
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
        if(this.pprem<75){
        this.pprem=75;
        }
    }

    private String getModePremium()
    {       
        if(mMode.equals("Yearly"))
        {
            yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);            
            getAllRiders();             
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);            
             getAllRiders();            
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);           
            getAllRiders(); 
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
            mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);          
            getAllRiders();          
            return  "Mly- Rs." + mprem;
        }else if(mMode.equals("SSS"))
        {
            pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);            
            getAllRiders();           
            return  "SSS- Rs." + pprem;
        }
        return "";
    }
  
    private void getAllRiders()
    {
        dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;dabSUMP=0;
        TrPremY=0;TrPremH=0;TrPremQ=0;TrPremM=0;TrPremP=0;
        CIRPremY=0;CIRPremH=0;CIRPremQ=0;CIRPremM=0;CIRPremP=0;
        PwbPremY=0;PwbPremH=0;PwbPremQ=0;PwbPremM=0;PwbPremP=0;

        if(!(Integer.toString(mDabSum).equals("0")))
        {
           long[] d=mAppMIDlet.getDABRate1(mDabSum);
           dabSUMY=d[0];
           dabSUMH=d[1];
           dabSUMQ=d[2];
           dabSUMM=d[3];
           dabSUMP=d[4];
        }
        if(!(Integer.toString(mTermRiderSA).equals("0")))
        {
          long[] t=mAppMIDlet.getTermRiderSum(mTermRiderSA);
          TrPremY=t[0];
          TrPremH=t[1];
          TrPremQ=t[2];
          TrPremM=t[3];
          TrPremP=t[4];
        }
      //  System.out.println("DAB Y : " + d[0] + "\nDAB H : "+ d[1] + "\nDAB Q : "+d[2] + "\nDAB M : " + d[3] + "\nDAB P : " + d[4]);
     //   System.out.println("TR Y : " + t[0] + "\nTR H : "+ t[1] + "\nTR Q : "+t[2] + "\nTR M : " + t[3] + "\nTR P : " + t[4]);

        if(!(Integer.toString(mCIRSA).equals("0")))
        {
           long[] c=mAppMIDlet.getCIRSum(mCIRSA);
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
       this.yprem =this.yprem + dabSUMY+TrPremY+CIRPremY+PwbPremY;
       this.hprem =this.hprem + dabSUMH+TrPremH+CIRPremH+PwbPremH;
       this.qprem =this.qprem + dabSUMQ+TrPremQ+CIRPremQ+PwbPremQ;
       this.mprem =this.mprem + dabSUMM+TrPremM+CIRPremM+PwbPremM;
       this.pprem =this.pprem + dabSUMP+TrPremP+CIRPremP+PwbPremP;
       checkResult();
    }
   

    private void getSBYrRate()
    {
         this.SBYear=new String[SB.length];
         for(int i=0;i<SB.length;i++)
         {
            SBYear[i]= SB[i][0];
         }
         this.SBRate=new String[SB.length];
         for(int i=0;i<SB.length;i++)
         {
            SBRate[i]= SB[i][1];
         }
    }
}
