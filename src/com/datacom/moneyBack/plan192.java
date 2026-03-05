package com.datacom.moneyBack;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;
public class plan192
{ 
    public String[][] SB192;
    int termBonusCode;
    int ylyBonusCode;  
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;  
    //private String mMode;
    private String mReturns;
   // private String mMediReq;
    private int mDabSum;
    //private int mTermRiderSA;
    private double Rebate;
    private double rsum;
    private double yearly_rebate;   
    private double premiumRate;
    private long yprem;   
  //  private MedicalReqment mMedicalReqment;
    private int mCIRSA;
    private String mPWBRider;   
    private double PWBRate;
    private final validatePlans mAppMIDlet;
    private String rs;  
    private long dabSUMY;
    private String[] SBYear;
    private String[] SBRate;
    private String[] retAges;
    private String[] retAmount;
    public int pwbtable;
    private double mCDBRate;
    private int mCDBSA;
   // private UserDetails mUserDetails;
    private long CDBPremium;
    private String mResultStr;
    public final String filename192;
    private long CIRPremY;
    private long PwbPremY;
    
    public plan192(validatePlans midlet)
    {
        mAppMIDlet = midlet;
        this.SB192=new String[][]{
            {"15","15","5","20"}, {"15","15","10","20"}, {"20","20","5","20"}, {"20","20","10","20"}, {"20","20","15","20"},
        };
        this.ylyBonusCode=23;
        this.termBonusCode=2;
        this.pwbtable=2;
        this.filename192="props/Money Back Plans/plan192/plan192_";
    }   

    public String prem192(UserDetails userDetails)
    {
       //  mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));         
       //  mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
      //   mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));        
         mCDBSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         //mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         mCDBRate=2.5;
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         this.yearly_rebate = 0D;             
         
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
       
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename192+Integer.toString(mAge)+".txt");

         getHighSumRebate();        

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
       if((mSA >= 100000) && (mSA <= 499999))
       {
            this.Rebate = 2.0D;
            this.rsum = (mSA / 1000 * this.Rebate);
        } else if (mSA >= 500000)
        {
            if(mSA >= 10000000)
            {
                this.Rebate = 4.0D;
                this.rsum = (((mSA/1000) / 1000) * this.Rebate);
            }
            else
            {
                this.Rebate = 4.0D;
                this.rsum = (mSA / 1000 * this.Rebate);
            }
        }
    }

    private void getPremiumForAll()
    { 
        this.yprem=MathFunctions.roundOF(mAppMIDlet.getYearly(mSA,premiumRate,yearly_rebate,rsum));
      
        getAllRiders();
    }

    private void displayPremium()
    {  
        if(mPPT != 1)
        {
            this.rs = mAppMIDlet.getResult()+ " under JEEVAN BHARTI -I PLAN (Plan No.-192) for SA:" + mAppMIDlet.getFields() +mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n";
        }
        validatePlans.yrlyPremium=this.yprem;
    }

    private void displayReturns()
    {
        if(mReturns.equals("Yes"))
        {
             int term_end=mAge+mTerm;
             int matur=0;
             Vector v= new Vector();
             if(mTerm==15)
             {
                 matur=60;
             }else if(mTerm==20)
             {
                 matur=40;
             }
             long maturitySA= ((mSA/100)) * matur;
                          
             getSBYrRate();
             getSB(2,"A",SBYear,SBRate);
             this.rs=this.rs+"\n"+"Appr. Rtns as per Age" ;

             for(int i=0;i<retAges.length;i++)
             {
                this.rs=this.rs+"\n"+ retAmount[i]+" at age " +retAges[i];
                v.addElement(retAmount[i]);
                v.addElement(retAges[i]);
                                
             }  
             long Bonus = mAppMIDlet.getBonus(ylyBonusCode);
             long FAB = mAppMIDlet.getTermBonus(termBonusCode);
             long totalBonus=Bonus+FAB;

             this.rs=this.rs+"\n"+ (totalBonus+maturitySA)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=Bonus;
             validatePlans.fab=FAB;
             validatePlans.maturityAmt=totalBonus+maturitySA;
             validatePlans.sb=v;
        }
    }

//    private void displayMediReqments()
//    {
//         if(mMediReq.equals("Yes"))
//         {  mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//         }
//    }

    private void checkResult()
    {
         if(this.yprem<1200){
            this.yprem=1200;
        }       
    }      
  
    private void getSBYrRate()
    {
        Vector year=new Vector();
        Vector rate=new Vector();

         for (int i = 0; i < this.SB192.length; ++i)
         {
            if ((this.SB192[i][0].equals(Integer.toString(mTerm))) && (this.SB192[i][1].equals(Integer.toString(mPPT))) )
            {
               year.addElement(this.SB192[i][2]);
               rate.addElement(this.SB192[i][3]);
            }
         }
        SBYear=convertVectorintoString(year);
        SBRate=convertVectorintoString(rate);

    }
    public String[] convertVectorintoString(Vector temp)
    {
        String[] string = new String[temp.size()];
        for (int i = 0; i < temp.size(); i++)
        {
            string[i] = (String) temp.elementAt(i);
        }
        return string;
    }
    public void getSB(int table,String type,String[] SBYear,String[] SBRate)
    {
        retAges=new String[SBYear.length];
        retAmount=new String[SBYear.length];

         for(int i=0;i<SBYear.length;i++)
         {
             retAges[i]=Integer.toString(Integer.parseInt(SBYear[i])+mAge);
             retAmount[i]=Integer.toString((int)((Integer.parseInt(SBRate[i])) * (mSA / 100)));
         }
    }
   
    private void getAllRiders()
    {
        dabSUMY=0;CIRPremY=0;CDBPremium=0;PwbPremY=0;
        
        if(!(Integer.toString(mDabSum).equals("0")))
        {
            this.dabSUMY=MathFunctions.normalround(mDabSum * 0.001D);
        }
        if(!(Integer.toString(mCIRSA).equals("0")))
        {
           CIRPremY = mAppMIDlet.getCIRSum(mCIRSA)[0];
        }
        if(mAge >= 18 && mAge <=35)
        {
            if(mTerm == 15 || mTerm == 20)
            {
                CDBPremium= MathFunctions.normalround((mCDBSA/1000.0D)*mCDBRate);
            }
        }
        if(mPWBRider.equals("Yes"))
        {
            PwbPremY = MathFunctions.normalround(((yprem+dabSUMY+CDBPremium)/100.0D)*PWBRate);
        }
        this.yprem=this.yprem+dabSUMY+CIRPremY+CDBPremium+PwbPremY;
        checkResult();
    }
   
}
