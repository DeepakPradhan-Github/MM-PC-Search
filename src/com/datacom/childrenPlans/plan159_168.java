package com.datacom.childrenPlans;

import android.util.Log;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;


/**
 *
 * @author kapilk
 */
public class plan159_168 {
    public String[][] dab168;
    private String[][] SB168;
    private int maturitySA;
    private int ylyBonusCode;
    private int termBonusCode;
    private String type;
    private String rs;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
    private String mMode;
    private String mReturns;
 //   private String mMediReq;
    private String[] SBYear;
    private String[] SBRate;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private validatePlans mAppMIDlet;
    private double Rebate;
    private double rsum;
    private long yprem;
    private double premiumRate;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
    private long sprem;
  //  private MedicalReqment mMedicalReqment;
    private int mDabSum;
    private double mDABRate;
    private int mTermRiderSA;
    private int mCIRSA;
    private String mPWBRider;
    private double PWBRate;
    private long dabSUMY;
    private long dabSUMH;
    private long dabSUMQ;
    private long dabSUMM;
    private long dabSUMP;
    private long dabSUMS;
    public  int pwbtable;
 //   private UserDetails mUserDetails;
    private String mResultStr;
    public final String filename159,filename168;
    private int flag;
    private double sum;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP,TrPremS;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP,CIRPremS;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;
    private double TermRideRateY,TermRideRateH,TermRideRateQ,TermRideRateM,TermRideRateS,TermRideRateO;
    private int mplan;
    private String[][] SB159;
    private int GARate;
    private int GAterm;
    private long GAmount;
    private long basicYprem;
    private long basicHprem;
    private long basicMprem;

    public plan159_168(validatePlans childernPlan)
    {
    	 this.mAppMIDlet=childernPlan;
         this.filename159="props/Children Plans/plan159/plan159_";
         this.filename168="props/Children Plans/plan168/plan168_";
    }
    public int getPWBTable(String plan){
        int pwbTable=0;

        if(plan.equals("168"))
        {
            pwbTable=3;
        }
        return pwbTable;

    }
    public String prem159_168(UserDetails userDetails)
    {
         mplan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));       
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));        
         mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);     
        
         if(mplan == 159)
         {
              this.SB159=new String[][]
             {
                 {"18","20"}, {"20","20"}, {"22","30"},  {"24","30"},
             };
             this.maturitySA=0;
             this.type="B";
             this.GARate=75;
             TermRideRateY=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATEY));           
             TermRideRateH=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATEH));          
             TermRideRateQ=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATEQ));          
             TermRideRateM=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATEM));           
             TermRideRateS=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATES));            
             TermRideRateO=Double.parseDouble((String)userDetails.get(UserDetails.TERMRIDERRATEO));
           
             this.GAterm=mTerm;
             this.GARate=75;
             this.GAmount=MathFunctions.normalround(GARate*GAterm*(mSA/1000.0D));
           
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Children Plans/plan159/plan159_"+Integer.toString(mAge)+".txt");
         
         }else if(mplan == 168)
         {
               this.dab168=new String[][]
           {
              {"5","1","4.7"},{"5","5","1"},{"6","1","5.5"},{"6","6","1"},{"7","1","6.25"},{"7","7","1"},{"8","1","6.95"},{"8","8","1"},{"9","1","7.6"},{"9","9","1"},{"10","1","8.25"},{"10","7","1.45"},{"10","10","1"},{"11","1","8.85"},{"11","8","1.4"},{"11","11","1"},{"12","1","9.45"},{"12","9","1.35"},{"12","12","1"},{"13","1","9.95"},{"13","10","1.35"},{"13","13","1"},{"14","1","10.5"},{"14","11","1.35"},{"14","14","1"},{"15","1","10.95"},{"15","12","1.3"},{"15","15","1"},{"16","1","11.4"},{"16","13","1.3"},{"16","16","1"},{"17","1","11.85"},{"17","14","1.25"},{"17","17","1"},{"18","1","12.25"},{"18","15","1.25"},{"18","18","1"},{"19","1","12.65"},{"19","16","1.25"},{"19","19","1"},{"20","1","13"},{"20","17","1.25"},{"20","20","1"},{"21","1","13.35"},{"21","18","1.25"},{"21","21","1"},{"22","1","13.7"},{"22","19","1.2"},{"22","22","1"},{"23","1","14"},{"23","20","1.2"},{"23","23","1"},{"24","1","14.3"},{"24","21","1.2"},{"24","24","1"},{"25","1","14.55"},{"25","22","1.2"},{"25","25","1"}
           };
           this.SB168=new String[][]
           {
               {"3","20"}, {"2","20"}, {"1","20"},
           };
           this.maturitySA=40;
           this.ylyBonusCode=13;
           this.termBonusCode=1;
           this.type="C";
         //  this.pwbtable=3;
           mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));
           mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
           premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Children Plans/plan168/plan168_"+Integer.toString(mAge)+".txt");
         //  System.out.println("premiumRate "+premiumRate);
         }
         
    /*     Log.i("Get PLAN no.",mplan+"");
         Log.i("Get Age",mAge+"");
         Log.i("Get Term",mTerm+"");
         Log.i("Get PPT",mPPT+"");
         Log.i("Get Sum Assured",mSA+"");
         Log.i("Get Mode",mMode+"");
         Log.i("Get Returns",mReturns+"");
        // Log.i("Get Medical",mMediReq+"");
         Log.i("Get PWBrider",mPWBRider+"");
         Log.i("Get PWB Rate",PWBRate+"");
         Log.i("Get CIR SA",mCIRSA+"");
         Log.i("Get Term Rider SA",mTermRiderSA+"");
         Log.i("Get DAB SA",mDabSum+"");
         Log.i("Get Prem Rate",premiumRate+"");*/
         
         getSBYrRate();

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;

         getHighSumRebate();
         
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

        // displayMediReqments();

         return this.rs;
     }
  
     private void getSBYrRate()
     {  
    	if(mplan == 159)
        {
             this.SBYear=new String[SB159.length];
             for(int i=0;i<SB159.length;i++)
             {
                SBYear[i]= SB159[i][0];
             }
             this.SBRate=new String[SB159.length];
             for(int i=0;i<SB159.length;i++)
             {
                SBRate[i]= SB159[i][1];
             }
        }else if(mplan == 168)
        {
             this.SBYear=new String[SB168.length];
             for(int i=0;i<SB168.length;i++)
             {
                SBYear[i]= SB168[i][0];
             }
             this.SBRate=new String[SB168.length];
             for(int i=0;i<SB168.length;i++)
             {
                SBRate[i]= SB168[i][1];
             }
        }
    }


    private void getHighSumRebate()
     {
        this.Rebate=0.0;
        this.rsum=0.0;
        if(mplan == 159)
        {
            if (mSA >= 200000)
             {
                 if(mSA >= 10000000)
                 {
                    this.Rebate = 1D;
                    this.rsum = (((mSA/1000) / 1000) * this.Rebate);
                 }else
                 {
                    this.Rebate = 1D;
                    this.rsum = (mSA / 1000 * this.Rebate);
                 }
             }else
             {
                this.rsum = 0D;
             }
       }else if(mplan == 168)
       {
           if (mSA >= 105000)
          {
            if(mSA>=10000000)
            {
                this.Rebate = 2.0D;
                this.rsum = ((mSA / 1000.0D) / 1000.0D * this.Rebate);
            }else
            {
                this.Rebate = 2.0D;
                this.rsum = (mSA / 1000 * this.Rebate);
            }
          }else
          {
            this.rsum = 0D;
          }
       }
    }

    private void getPremiumForAll()
    {
       // System.out.println("PWBRate :"+PWBRate);
        if(mMode.equals("All"))
        {
         this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
         this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
         this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
         this.mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);
         this.pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
      
         if(mplan == 159)
         {
             //premiumRate=premiumRate159(Integer.toString(mAge), Integer.toString(mTerm),"1");
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan159/plan159_"+Integer.toString(mAge)+".txt");
            basicYprem=this.yprem;
            basicHprem=this.hprem;
            basicMprem=this.mprem;
         }
         else if(mplan == 168)
         {
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan168/plan168_"+Integer.toString(mAge)+".txt");

         }
         this.sprem= MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);

         getallRiders();
        }
    }

    private void getallRiders()
    {
        if(mplan == 159)
      {
           if(!(Integer.toString(mTermRiderSA).equals("0")))
           {
               this.yprem =this.yprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateY));
               this.hprem =this.hprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateH) / 2.0D);
               this.qprem =this.qprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateQ) / 4.0D);
               this.mprem =this.mprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateM) / 12.0D);
               this.pprem =this.pprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateS) / 12.0D);
               this.sprem =this.sprem + MathFunctions.normalround(((mTermRiderSA/1000.0D)*TermRideRateO));
              
           }

           if(mPWBRider.equals("Yes"))
           {
               long PWBSUMY =MathFunctions.normalround(((PWBRate-(PWBRate*0.02))/100.0D)*basicYprem);
               long PWBSUMH =MathFunctions.normalround(((PWBRate-(PWBRate*0.01))/100.0D)*basicHprem);
               long PWBSUMQ =MathFunctions.normalround((PWBRate*this.qprem)/100.0D);
               long PWBSUMM =MathFunctions.normalround(((PWBRate+(PWBRate*0.05))/100.0D)*basicMprem);
               long PWBSUMP =MathFunctions.normalround((PWBRate*this.pprem)/100.0D);

               this.yprem = this.yprem + PWBSUMY;
               this.hprem =this.hprem + PWBSUMH;
               this.qprem =this.qprem + PWBSUMQ;
               this.mprem =this.mprem + PWBSUMM;
               this.pprem=this.pprem + PWBSUMP;
              
            }
     }else if(mplan == 168)
     {
            dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;dabSUMP=0;dabSUMS=0;
            TrPremY=0;TrPremH=0;TrPremQ=0;TrPremM=0;TrPremP=0;TrPremS=0;
            CIRPremY=0;CIRPremH=0;CIRPremQ=0;CIRPremM=0;CIRPremP=0;CIRPremS=0;
            PwbPremY=0;PwbPremH=0;PwbPremQ=0;PwbPremM=0;PwbPremP=0;

            if(!(Integer.toString(mDabSum).equals("0")))
            {
                getDABRate2();
            }
            if(!(Integer.toString(mTermRiderSA).equals("0")))
            {
              long[] t=mAppMIDlet.getTermRiderSum(mTermRiderSA);
              TrPremY=t[0];
              TrPremH=t[1];
              TrPremQ=t[2];
              TrPremM=t[3];
              TrPremP=t[4];
              TrPremS=t[5];
            }
            if(!(Integer.toString(mCIRSA).equals("0")))
            {
               long[] c=mAppMIDlet.getCIRSum(mCIRSA);
               CIRPremY=c[0];
               CIRPremH=c[1];
               CIRPremQ=c[2];
               CIRPremM=c[3];
               CIRPremP=c[4];
               CIRPremS=c[5];
            }
            if(mPWBRider.equals("Yes"))
            {
               PwbPremY = MathFunctions.normalround(((yprem+dabSUMY+TrPremY)/100.0D)*PWBRate);
               PwbPremH = MathFunctions.normalround((((hprem+dabSUMH+TrPremH)/100.0D)*PWBRate));
               PwbPremQ = MathFunctions.normalround((((qprem+dabSUMQ+TrPremQ)/100.0D)*PWBRate));
               PwbPremM = MathFunctions.normalround((((mprem+dabSUMM+TrPremM)/100.0D)*PWBRate));
               PwbPremP = MathFunctions.normalround((((pprem+dabSUMP+TrPremP)/100.0D)*PWBRate));
            }
            this.yprem =this.yprem + dabSUMY+TrPremY+CIRPremY+PwbPremY;
            this.hprem =this.hprem + dabSUMH+TrPremH+CIRPremH+PwbPremH;
            this.qprem =this.qprem + dabSUMQ+TrPremQ+CIRPremQ+PwbPremQ;
            this.mprem =this.mprem + dabSUMM+TrPremM+CIRPremM+PwbPremM;
            this.pprem =this.pprem + dabSUMP+TrPremP+CIRPremP+PwbPremP;
            this.sprem =this.sprem+ dabSUMS+TrPremS+CIRPremS;
    }
      checkResult();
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
        if(this.pprem<75){
        this.pprem=75;
        }
        if(this.sprem<75){
            this.sprem=1200;
        }
   }
     private void getDABRate2()
    {
        double DAB = 0.0;
        if(mPPT != 1)
        {
            for (int i = 0; i < this.dab168.length; ++i)
            {
                if ((this.dab168[i][0].equals(Integer.toString(mTerm))) && (this.dab168[i][1].equals(Integer.toString(mPPT))))
                {
                    mDABRate = Double.parseDouble(this.dab168[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
            }

           dabSUMY = MathFunctions.normalround(DAB);
           // System.out..println("In GetDABRAte2 :: "+this.yprem);
           dabSUMH = MathFunctions.normalround(DAB / 2.0D);
           dabSUMQ = MathFunctions.normalround(DAB / 4.0D);
           dabSUMM = MathFunctions.normalround(DAB / 12.0D);
           dabSUMP = MathFunctions.normalround(DAB / 12.0D);

           for (int i = 0; i < this.dab168.length; ++i)
           {
                if ((this.dab168[i][0].equals(Integer.toString(mTerm))) && (this.dab168[i][1].equals("1")))
                {
                    mDABRate = Double.parseDouble(this.dab168[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
           }
           dabSUMS = MathFunctions.normalround(DAB);
        }else
        {
           for (int i = 0; i < this.dab168.length; ++i)
           {
                if ((this.dab168[i][0].equals(Integer.toString(mTerm))) && (this.dab168[i][1].equals("1")))
                {
                    mDABRate = Double.parseDouble(this.dab168[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
           }
           dabSUMS = MathFunctions.normalround(DAB);
        }
    }

     private void displayPremium()
   {
        if(mplan == 159)
            {   if(mMode.equals("All"))
                { if (mPPT!= 1)
                    {
                        this.rs = mAppMIDlet.getResult() + " under KOMAL JEEVAN PLAN (Plan No.-159) for SA:" + mSA + " Term:" + mTerm + " PPT:" + mPPT + mResultStr + "\n"+ "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" + "Sng- Rs." + this.sprem + "\n" ;
                    }
                } else
                {
                  String modePrem=getModePremium();
                  this.rs = mAppMIDlet.getResult() + " under KOMAL JEEVAN PLAN (Plan No.-159) for SA:" + mSA + " Term:" + mTerm + " PPT:" + mPPT +mResultStr + "\n"+modePrem + "\n"  ;
                }
            }else if(mplan == 168)
            {   if(mMode.equals("All"))
                {
                 if(mPPT != 1)
                    {
                        this.rs = mAppMIDlet.getResult()+ " under JEEVAN ANURAG PLAN (Plan No.-168) for SA:" + mAppMIDlet.getFields() + mResultStr + "\n"+ "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" + "Sng- Rs." + this.sprem + "\n" ;
                    }else
                    {
                        this.rs = mAppMIDlet.getResult() + " under JEEVAN ANURAG PLAN (Plan No.-168) for SA:" + mAppMIDlet.getFields() + mResultStr + "\n"  + "Sng- Rs." + this.sprem + "\n" ;
                    }
                }else
                 {
                    String modePrem=getModePremium();
                    this.rs = mAppMIDlet.getResult() + " under JEEVAN ANURAG PLAN (Plan No.-168) for SA:" + mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem + "\n";
                 }
            }
        mAppMIDlet.yrlyPremium=this.yprem;
        mAppMIDlet.halfYrlyPremium=this.hprem;
        mAppMIDlet.quaterlyPermium=this.qprem;
        mAppMIDlet.monthlyPremium=this.mprem;
        mAppMIDlet.singleModePremium=this.sprem;
        mAppMIDlet.SSLPremium=this.pprem;
   }

      public String getModePremium()
   {
        if(mMode.equals("Yearly"))
        {   
            yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
           
            if(mplan == 159)
              basicYprem=yprem;
            getallRiders();
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             if(mplan == 159)
                basicHprem=hprem;
             getallRiders();
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
            getallRiders();
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
            mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);
             if(mplan == 159)
               basicMprem=mprem;
            getallRiders();
            return  "Mly- Rs." + mprem;
        }else if(mMode.equals("SSS"))
        {
            pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
            getallRiders();
            return  "SSS- Rs." + pprem;
        }
        else if(mMode.equals("Single"))
        {
            this.mPPT=1;
      //      premiumRate=premiumRate159(Integer.toString(mAge), Integer.toString(mTerm),"1");
            if(mplan == 159)
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan159/plan159_"+Integer.toString(mAge)+".txt");
            else if(mplan == 168)
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1","props/Children Plans/plan168/plan168_"+Integer.toString(mAge)+".txt");
        
            sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);
            getallRiders();
            return  "Sng- Rs." + sprem;
        }
        return "";
   }

      private void displayReturns()
      {
           if(mReturns.equals("Yes"))
           {
                int term_end=mAge+mTerm;
                Vector v= new Vector();
                v = (Vector) mAppMIDlet.getSB(1,type,SBYear,SBRate);

                this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;

                if(mplan == 159)
                {
                    for(int i=0;i<SB159.length*2;i++)
                    {
                       this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                       i++;
                    }
                    this.rs=this.rs+"\n"+ ((maturitySA*(mSA/100))+((int)GAmount)) + " at age " + term_end + " (as Maturity) + LA ";
                    
                    validatePlans.termEnd=term_end;
                    validatePlans.maturityAmt=((maturitySA*(mSA/100))+((int)GAmount));
                    validatePlans.sb=v;
                 }
                else if(mplan == 168)
                 {
                      for(int i=0;i<SB168.length*2;i++)
                   {
                      this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                      i++;
                   }
                    long Bonus = mAppMIDlet.getBonus(ylyBonusCode);
                    long FAB = mAppMIDlet.getTermBonus(termBonusCode);
                    long totalBonus=Bonus+FAB;
                    if(FAB > 0)
                    {
                        this.rs=this.rs+"\n"+ ((maturitySA*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
                    }else
                    {
                        this.rs=this.rs+"\n"+ ((maturitySA*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " )";
                    }
                    
                    validatePlans.termEnd=term_end;
                    validatePlans.bonus=Bonus;
                    validatePlans.fab=FAB;
                    validatePlans.maturityAmt=((maturitySA*((mSA)/100))+totalBonus);
                    validatePlans.sb=v;
                }
           }
      }

}
