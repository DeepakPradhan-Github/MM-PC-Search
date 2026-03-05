package com.datacom.moneyBack;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;
public class plan178
{
    private final validatePlans mAppMIDlet;        
    private final int ylyBonusCode;
    private final int termBonusCode;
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
//    private MedicalReqment mMedicalReqment;
    private int mTermRiderSA;
    private int mCIRSA;
    private String mPWBRider;    
    private double PWBRate;  
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP;   
    public int pwbtable;
    private final String[][] dab178;
    private final String[][] SB178; 
    private String[] SBYear;
    private String[] SBRate;
    private double mDABRate;
    private long dabSUMS;
    private long sprem;  
//    private UserDetails mUserDetails;
    private int pptTemp;
    private double DABS;
    private String mResultStr;
    private int flag;
    private double sum;
    public final String filename178;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP,TrPremS;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP,CIRPremS;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;

    public plan178(validatePlans midlet)
    {
         mAppMIDlet = midlet;

         this.dab178=new String[][]
         {
            {"10","6","1.55"}, {"10","10","1"}, {"15","6","2.05"}, {"15","15","1"}, {"20","6","2.4"}, {"20","20","1"},

         };
         this.SB178=new String[][]
         {
             {"0","5.5"}
         };
       
        this.ylyBonusCode=14;
        this.termBonusCode=0;
        this.type="E";
        this.pwbtable=3;
        this.filename178="props/Money Back Plans/plan178/plan178_";
    }

    public String prem178(UserDetails userDetails)
    {
//         mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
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

         getSBYrRate();

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;        
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
        
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename178+Integer.toString(mAge)+".txt");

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
        if((mSA >= 200000) && (mSA <= 499999) && (mPPT == 1))
        {
            this.Rebate = 7.5D;
            this.rsum = (mSA / 1000 * this.Rebate);
        }else if ((mSA >= 500000) && (mPPT == 1))
        {
            if(mSA>=10000000)
            {
                 this.Rebate = 12.5D;
                 this.rsum = ((mSA / 1000.0D) / 1000.0D * this.Rebate);
             }else
             {
                this.Rebate = 12.5D;
                this.rsum = (mSA / 1000 * this.Rebate);
             }
        }else if ((mSA >= 200000) && (mSA <= 499999) && (mPPT != 1))
        {
            this.Rebate = 1.25D;
            this.rsum = (mSA / 1000 * this.Rebate);
        }else if ((mSA >= 500000) && (mPPT != 1))
        {
            if(mSA>=10000000)
            {
                this.Rebate = 2.25D;
                this.rsum = ( (mSA / 1000.0D) / 1000.0D * this.Rebate);
            }else
            {
                this.Rebate = 2.25D;
                this.rsum = (mSA / 1000 * this.Rebate);
            }
        }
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
           
             this.pptTemp=this.mPPT;
             this.mPPT=1;
             getHighSumRebate();
            
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1",filename178+Integer.toString(mAge)+".txt");
             this.sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);            
             this.mPPT=this.pptTemp;
             getAllRiders();
         }
    }

    private void getDABRate2()
    {
       double DAB = 0.0;
        if(mPPT != 1)
        {
            for (int i = 0; i < this.dab178.length; ++i)
            {
                if ((this.dab178[i][0].equals(Integer.toString(mTerm))) && (this.dab178[i][1].equals(Integer.toString(mPPT))))
                {
                    mDABRate = Double.parseDouble(this.dab178[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
            }

           dabSUMY = MathFunctions.normalround(DAB);
           // //System.out..println("In GetDABRAte2 :: "+this.yprem);
           dabSUMH = MathFunctions.normalround(DAB / 2.0D);
           dabSUMQ = MathFunctions.normalround(DAB / 4.0D);
           dabSUMM = MathFunctions.normalround(DAB / 12.0D);
           dabSUMP = MathFunctions.normalround(DAB / 12.0D);                

           for (int i = 0; i < this.dab178.length; ++i)
           {
                if ((this.dab178[i][0].equals(Integer.toString(mTerm))) && (this.dab178[i][1].equals("1")))
                {
                    mDABRate = Double.parseDouble(this.dab178[i][2]);                 
                    DABS=((mDabSum /1000.0D) * mDABRate);
                }
           }
           if(DABS!=0)
           {
           dabSUMS = MathFunctions.normalround(DAB);       
           }
          

        }else
        {
           for (int i = 0; i < this.dab178.length; ++i)
           {
                if ((this.dab178[i][0].equals(Integer.toString(mTerm))) && (this.dab178[i][1].equals("1")))
                {
                    mDABRate = Double.parseDouble(this.dab178[i][2]);
                    DAB=((mDabSum /1000.0D) * mDABRate);
                }
           }
           if(DAB!=0)
           {
           dabSUMS = MathFunctions.normalround(DAB);           
           }
        }
    }

    private void displayPremium()
    {
        if(mMode.equals("All"))
        {            
            if(mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult()+ " under JEEVAN TARANG PLAN (Plan No.-178) for SA:"  + mAppMIDlet.getFields() +mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n"+"Sng- Rs." + this.sprem  + "\n" ;
            }
        }else
        {
             String modePrem=getModePremium();
             
            this.rs = mAppMIDlet.getResult()+" under JEEVAN TARANG PLAN (Plan No.-178) for SA:"  + mAppMIDlet.getFields() + mResultStr + "\n" + modePrem + "\n";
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
             Vector v= new Vector();
             v=(Vector)mAppMIDlet.getSB(1,type, SBYear, SBRate);
             String Amt = null;
             this.rs=this.rs+"\nAppr. Rtns as per Age " + "\n"+((mAppMIDlet.getBonus(ylyBonusCode)) +(mAppMIDlet.getTermBonus(termBonusCode)))+" at age " + term_end;

             for(int i=0;i<SB178.length*2;i++)
             {
                this.rs=this.rs+"\n"+ v.elementAt(i) + " yly from age " + (term_end+1)+" For Lifetime + LA at age 100";
                Amt=(String) v.elementAt(i);
                i++;
             }
             
            Vector v1=new Vector();            
            v1.addElement((mAppMIDlet.getBonus(ylyBonusCode)) +(mAppMIDlet.getTermBonus(termBonusCode)));
            v1.addElement(term_end);
            v1.addElement("**"+Amt);
            v1.addElement(term_end+1+" to " + 100);            
            validatePlans.sb=v1;            
         }
    }

//    private void displayMediReqments()
//    {
//         if(mMediReq.equals("Yes"))
//         {
//            mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//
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
        if(this.sprem<75){
            this.sprem=1200;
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
        }else if(mMode.equals("Single"))
        {
             this.mPPT=1;
           //  premiumRate=premiumRate178(Integer.toString(mAge),Integer.toString(mTerm),"1");
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1",filename178+Integer.toString(mAge)+".txt");
             this.sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);          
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
      //  //System.out.println("DAB Y : " + d[0] + "\nDAB H : "+ d[1] + "\nDAB Q : "+d[2] + "\nDAB M : " + d[3] + "\nDAB P : " + d[4]);
     //   //System.out.println("TR Y : " + t[0] + "\nTR H : "+ t[1] + "\nTR Q : "+t[2] + "\nTR M : " + t[3] + "\nTR P : " + t[4]);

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
            if(mAge>=0 && mAge<=17)
            {
               PwbPremY = MathFunctions.normalround(((PWBRate-(PWBRate*0.02))/100.0D)*this.yprem);
               PwbPremH = MathFunctions.normalround(((PWBRate-(PWBRate*0.01))/100.0D)*this.hprem);
               PwbPremQ = MathFunctions.normalround((PWBRate*this.qprem)/100.0D);
               PwbPremM = MathFunctions.normalround(((PWBRate+(PWBRate*0.05))/100.0D)*this.mprem);
               PwbPremP = MathFunctions.normalround((PWBRate*this.pprem)/100.0D);
            }else
            {
               PwbPremY= MathFunctions.normalround(((yprem+dabSUMY+TrPremY)/100.0D)*PWBRate);
               PwbPremH=MathFunctions.normalround((((hprem+dabSUMH+TrPremH)/100.0D)*PWBRate));
               PwbPremQ= MathFunctions.normalround((((qprem+dabSUMQ+TrPremQ)/100.0D)*PWBRate));
               PwbPremM= MathFunctions.normalround((((mprem+dabSUMM+TrPremM)/100.0D)*PWBRate));
               PwbPremP=MathFunctions.normalround((((pprem+dabSUMP+TrPremP)/100.0D)*PWBRate));
            }
        }
        
       this.yprem =this.yprem + dabSUMY+TrPremY+CIRPremY+PwbPremY;
       this.hprem =this.hprem + dabSUMH+TrPremH+CIRPremH+PwbPremH;
       this.qprem =this.qprem + dabSUMQ+TrPremQ+CIRPremQ+PwbPremQ;
       this.mprem =this.mprem + dabSUMM+TrPremM+CIRPremM+PwbPremM;
       this.pprem =this.pprem + dabSUMP+TrPremP+CIRPremP+PwbPremP;
       //System.out.println("Sprem : " + sprem);
       this.sprem =this.sprem + dabSUMS+TrPremS+CIRPremS;
       //System.out.println("Sprem : " + sprem +"\n DAB : "+dabSUMS);
       checkResult();
    }

    private void getSBYrRate()
    {
         this.SBYear=new String[SB178.length];
         for(int i=0;i<SB178.length;i++)
         {
            SBYear[i]= SB178[i][0];
         }
         this.SBRate=new String[SB178.length];
         for(int i=0;i<SB178.length;i++)
         {
            SBRate[i]= SB178[i][1];
         }
    }     
}

