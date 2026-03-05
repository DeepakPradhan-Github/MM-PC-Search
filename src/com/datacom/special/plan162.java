package com.datacom.special;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan162
{
    private final validatePlans mAppMIDlet;   
    private final int ylyBonusCode;
    private final int termBonusCode;
    private String rs;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
    private String mMode;
    private String mReturns;
   // private String mMediReq;
    private int mDabSum;
    private double Rebate;
    private double rsum;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private double premiumRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
  //  private MedicalReqment mMedicalReqment;
    private int mTermRiderSA;
    private int mCIRSA;
    private String mPWBRider;  
    private double PWBRate;   
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP;   
    public int pwbtable;
    private final String[][] dab162;    
    private int GAterm,GARate;
    private long GAmount;
    private long sprem;
    private double mDABRate;
    private long dabSUMS;
    private double rsum1;  
   // private UserDetails mUserDetails;
    private int mtermCeasing;
    private int mpptCeasing;
    private int mStoreTerm;
    private int mStrorePPT;
    private String mResultStr;
    private int flag;
    private double sum;
    public final String filename162;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP,TrPremS;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP,CIRPremS;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;

    public plan162(validatePlans midlet)
    {
         mAppMIDlet = midlet;
         this.dab162=new String[][]
         {
             {"5","1","4.65"}, {"5","2","2.55"}, {"5","3","1.7"}, {"10","1","8.1"}, {"10","2","4.45"}, {"10","3","3"}, {"10","4","2.3"}, {"10","6","1.7"}, {"15","1","10.7"}, {"15","2","5.9"}, {"15","3","4"}, {"15","4","3.05"}, {"15","6","2.25"}, {"15","8","1.75"}, {"15","10","1.55"}, {"20","1","12.65"}, {"20","2","7"},
             {"20","3","4.75"}, {"20","4","3.65"}, {"20","6","2.65"}, {"20","8","2.1"}, {"20","10","1.85"}, {"20","12","1.6"}, {"25","1","14.15"}, {"25","2","7.85"}, {"25","3","5.3"}, {"25","4","4.05"}, {"25","6","3"}, {"25","8","2.35"}, {"25","10","2.05"}, {"25","12","1.8"}, {"25","16","1.45"},

         };
         this.ylyBonusCode=9;
         this.termBonusCode=0;
         this.pwbtable=3;
         this.filename162="props/Special Plans/plan162/plan162_";
    }  

    public String prem162(UserDetails userDetails)
    {
     //    mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
    //     mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);       
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);


          mStoreTerm=mTerm;
          mStrorePPT=mPPT;

         mtermCeasing=Integer.parseInt((String)userDetails.get(UserDetails.TERMCEASING));
         mpptCeasing=Integer.parseInt((String)userDetails.get(UserDetails.PPTCEASING));
        
         this.GAterm=5;
         this.GARate=50;
         if(mSA>=500000 && mSA<=999999)
         {
             this.GAmount=MathFunctions.normalround(GARate*GAterm*(mSA/1000.0D)) ;
            // System.out.println("Ga Rate : " + GAmount);
         }else
         {
            this.GAmount=MathFunctions.normalround(GARate*GAterm*(((mSA/1000.0D))/1000.0D)) ;
     //       System.out.println("Ga rate " + GARate + "Ga Term " + GAterm + "Ga Amt  : " + GAmount + "mSa : " + mSA);
            this.GAmount=Long.parseLong(Long.toString(GAmount)+"000");
       //     System.out.println("caktn " + (((mSA/1000))/1000));
         }


         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;
               
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));

         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,"props/Special Plans/plan162/plan162_"+Integer.toString(mAge)+".txt");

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

//         displayMediReqments();

         return this.rs;
     }

    private void getHighSumRebate()
    { 
        this.Rebate=0.0;
        this.rsum=0.0;

         if (mSA >= 5000000)
         {
            if(mSA >=10000000)
            {
                 this.Rebate = 0.5D;
                 this.rsum = ((mSA / 1000.0D) / 1000.0D * this.Rebate);

            }else
            {
            this.Rebate = 0.5D;
            this.rsum = (mSA / 1000 * this.Rebate);
            }
        }else
        {
            this.rsum = 0D;
        }

        if (mSA >= 5000000)
        {
        if(mSA >=10000000)
        {
             this.Rebate = 2D;
             this.rsum1 = ((mSA / 1000.0D) / 1000.0D * this.Rebate);

        }else
        {
        this.Rebate = 2D;
        this.rsum1 = (mSA / 1000 * this.Rebate);
        }
        }else
        {
              this.rsum1=0;
        }
    }

    private void getPremiumForAll()
    {
         if(mMode.equals("All"))
         {
             this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
             this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
             this.mprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
             this.pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
           
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge), Integer.toString(mTerm),"1",
                     "props/Special Plans/plan162/plan162_"+Integer.toString(mAge)+".txt");
             this.sprem= MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum1),flag);
             getAllRiders();
         }
    }

    private void getDABRate2()
    {
        mTerm=checkTermCondn();
        mPPT=checkPPTCondn();

        double DAB = 0.0;

            for (int i = 0; i < this.dab162.length; ++i)
            {
                if ((this.dab162[i][0].equals(Integer.toString(mTerm))) && (this.dab162[i][1].equals(Integer.toString(mPPT))))
                {
                    mDABRate = Double.parseDouble(this.dab162[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
            }

           dabSUMY = MathFunctions.normalround(DAB);      
           dabSUMH = MathFunctions.normalround(DAB / 2.0D);
           dabSUMQ = MathFunctions.normalround(DAB / 4.0D);
           dabSUMM = MathFunctions.normalround(DAB / 12.0D);
           dabSUMP = MathFunctions.normalround(DAB / 12.0D);

           for (int i = 0; i < this.dab162.length; ++i)
           {
                if ((this.dab162[i][0].equals(Integer.toString(mTerm))) && (this.dab162[i][1].equals("1")))
                {
                    mDABRate = Double.parseDouble(this.dab162[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
           }
           dabSUMS = MathFunctions.normalround(DAB);       
        mTerm=mStoreTerm;
        mPPT=mStrorePPT;
    }

    private void displayPremium()
    {
        if(mMode.equals("All"))
        {            
            if(mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult()+ " under JEEVAN SHREE-1 PLAN (Plan No.-162) for SA:" + mAppMIDlet.getFields() +mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" +"Sng- RS." + this.sprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
             String modePrem=getModePremium();
           //  checkResult();
            this.rs = mAppMIDlet.getResult()+" under JEEVAN SHREE-1 PLAN (Plan No.-162) for SA:" + mAppMIDlet.getFields() + mResultStr + "\n" + modePrem + "\n";
        }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        validatePlans.singleModePremium=this.sprem;
        validatePlans.SSLPremium=this.pprem;
    }

    private void displayReturns()
    {
        if(mReturns.equals("Yes"))
        {
             int term_end=mAge+mTerm;
             long totalBonus=mAppMIDlet.getBonus(ylyBonusCode)+ mAppMIDlet.getTermBonus(termBonusCode);
             long total=mSA+ totalBonus+GAmount;
             this.rs=this.rs+"\n"+"Appr. Rtns at age " +term_end ;

             this.rs=this.rs+"\n"+"SA- "+mSA+ "\n"+"GA- "+ this.GAmount+"\n"+ "Bonus- "+ totalBonus+ "\n" + "Total- "+ total+ " + LA";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=GAmount;
             validatePlans.fab=totalBonus;
             validatePlans.totalBonus=total;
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
        }if(this.sprem<75){
        this.sprem=75;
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
               this.mprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);              
                getAllRiders();           
                return  "Mly- Rs." + mprem;
            }else if(mMode.equals("SSS"))
            {
                pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);               
                getAllRiders();             
                return  "SSS- Rs." + pprem;
            }else if(mMode.equals("Single"))
            {
                this.mPPT=1;
                premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge), Integer.toString(mTerm),"1",
                        "props/Special Plans/plan162/plan162_"+Integer.toString(mAge)+".txt");
                sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum1),flag);
                getAllRiders();             
                return  "Sng- Rs." + sprem;
            }
        return "";
    }
    private void getAllRiders()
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
           CIRPremS=c[5];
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
       this.sprem=this.sprem+dabSUMS+TrPremS+CIRPremS;
       checkResult();
    }   


    private int checkTermCondn()
    {
         if(mtermCeasing!=0)
         {
             return mtermCeasing;
         }
         return mTerm;
    }
    private int checkPPTCondn()
    {
         if(mpptCeasing!=0)
         {
             return mpptCeasing;
         }
         return mPPT;
    }
}
