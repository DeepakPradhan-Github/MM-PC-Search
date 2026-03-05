package com.datacom.pension;

import java.util.Vector;

import com.datacom.mmpc.validatePlan189;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import com.datacom.reader.Reader;

public class plan189
{
    private final validatePlan189 mAppMIDlet;
    private int mAge;
    private long mPremiumBudget;
    private String mMode;
    private String mPensionOptions;
    private long mAnnuityAmtMly;
    private double mAnnuityRateMly,mAnnuityRateQly,mAnnuityRateHly,mAnnuityRateYly;
    private double mIncentiveRateMly,mIncentiveRateQly,mIncentiveRateHly,mIncentiveRateYly;
    private long mAnnuityAmtHly;
    private long mAnnuityAmtQly;
    private long mAnnuityAmtYly;
    private String rs;
    private String mName;

    public plan189(validatePlan189 midlet)
    {
         mAppMIDlet = midlet;
    }

    public String prem189(UserDetails userDetails)
    {
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));       
         mPremiumBudget=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         validatePlan189.yrlyPremiumBudget=String.valueOf(mPremiumBudget);//for Commision
         mMode=(String)userDetails.get(UserDetails.MODE);
         mName=(String)userDetails.get(UserDetails.NAME);
         mPensionOptions=(String)userDetails.get(UserDetails.PENSION_OPTION);
         //System.out.println("pension option " + mPensionOptions);
         
//         String[] arrOption = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I"};
//         String[] arrMode = new String[]{"M", "Q", "H", "Y"};
//         int[] arrMultiply = new int[]{12, 4, 2, 1};

         getIncentiveRate();
         getAnnuityRate();
         getPremiumForAll();
         return this.rs;
    }

    private void getPremiumForAll()
    {        
        if(mMode.equals("All"))
        {
            calcAnnuityMly();
            calcAnnuityQly();
            calcAnnuityHly();
            calcAnnuityYly();
            this.rs= mAppMIDlet.getResult() + "Your Annuity for the Premium Budget Rs. "+mPremiumBudget+
                    " and for Annuity Option '"+ getAnnuityDescription()+"' is as follows:-\n"
                    +"Monthly- " + checkAmount(mAnnuityAmtMly)
                    + "\nQuarterly- " + checkAmount(mAnnuityAmtQly)
                    + "\nHalf Yearly- "+ checkAmount(mAnnuityAmtHly)
                    + "\nYearly- " + checkAmount(mAnnuityAmtYly);
            

        }else if(mMode.equals("Monthly"))
        {
            calcAnnuityMly();
            this.rs= mAppMIDlet.getResult() +"Your Monthly Annuity for the Premium Budget Rs. "+mPremiumBudget+
                    " and for Annuity Option '"+ getAnnuityDescription()+"' is Rs."
                    +checkAmount(mAnnuityAmtMly);
        }else if(mMode.equals("Yearly"))
        {
            calcAnnuityYly();
            this.rs= mAppMIDlet.getResult() +"Your Yearly Annuity for the Premium Budget Rs. "+mPremiumBudget+
                    " and for Annuity Option '"+ getAnnuityDescription()+"' is Rs."
                    +checkAmount(mAnnuityAmtYly);
        }else if(mMode.equals("Half-Yearly"))
        {
            calcAnnuityHly();
            this.rs= mAppMIDlet.getResult() +"Your Half-Yearly Annuity for the Premium Budget Rs. "+mPremiumBudget+
                    " and for Annuity Option '"+ getAnnuityDescription()+"' is Rs."
                    +checkAmount(mAnnuityAmtHly);
        }else if(mMode.equals("Quarterly"))
        {
             calcAnnuityQly();
             this.rs= mAppMIDlet.getResult() +"Your Quarterly Annuity for the Premium Budget Rs. "+mPremiumBudget+
                    " and for Annuity Option '"+ getAnnuityDescription()+"' is Rs."
                    +checkAmount(mAnnuityAmtQly);
        }
        
        validatePlan189.yrlyPremium=checkAmount(mAnnuityAmtYly);
        validatePlan189.halfYrlyPremium=checkAmount(mAnnuityAmtHly);
        validatePlan189.quaterlyPermium=checkAmount(mAnnuityAmtQly);
        validatePlan189.monthlyPremium=checkAmount(mAnnuityAmtMly);
        
    }

    private void calcAnnuityMly()
    {
//        double result=(mPremiumBudget * (((mAnnuityRateMly + mIncentiveRateMly)/12.0)/1000.0D));
//        try{
//            result=MathFunctions.roundValue(result, 3);
//            //System.out.println("Result Monthly "+result+"\n");
//        }catch(Exception  e){
//            e.printStackTrace();
//        }
//         mAnnuityAmtMly = MathFunctions.roundOF(result);
        mAnnuityAmtMly = MathFunctions.roundOF(mPremiumBudget * (((mAnnuityRateMly + mIncentiveRateMly)/12.0)/1000.0D));
        if(mAnnuityAmtMly<500){
            mAnnuityAmtMly=0;
        }
        //System.out.println("Monthly Annuity"+mAnnuityAmtMly);
    }

    private void calcAnnuityQly()
    {
//        double result=(mPremiumBudget * (((mAnnuityRateQly + mIncentiveRateQly)/4.0)/1000.0D));
//        try{
//            result=MathFunctions.roundValue(result, 3);
//            //System.out.println("Result Quarterly "+result+"\n");
//        }catch(Exception  e){
//            e.printStackTrace();
//        }
//        mAnnuityAmtQly = MathFunctions.roundOF(result);
        mAnnuityAmtQly = MathFunctions.roundOF(mPremiumBudget * (((mAnnuityRateQly + mIncentiveRateQly)/4.0)/1000.0D));
        if(mAnnuityAmtQly<1000){
            mAnnuityAmtQly=0;
        }
        //System.out.println("Qly Annuity "+mAnnuityAmtMly);
    }

    private void calcAnnuityHly()
    {
//        double result=(mPremiumBudget * (((mAnnuityRateHly + mIncentiveRateHly)/2.0)/1000.0D));
//        try{
//            result=MathFunctions.roundValue(result, 3);
//            //System.out.println("Result HalfYearly "+result+"\n");
//        }catch(Exception  e){
//            e.printStackTrace();
//        }
//        mAnnuityAmtHly = MathFunctions.roundOF(result);
        mAnnuityAmtHly = MathFunctions.roundOF(mPremiumBudget * (((mAnnuityRateHly + mIncentiveRateHly)/2.0)/1000.0D));
        if(mAnnuityAmtHly<2000){
            mAnnuityAmtHly=0;
        }
        //System.out.println("Hly Annuity"+mAnnuityAmtMly);
    }

    private void calcAnnuityYly()
    {
//        double result=(mPremiumBudget * (((mAnnuityRateYly + mIncentiveRateYly))/1000.0D));
//        try{
//            result=MathFunctions.roundValue(result, 3);
//            //System.out.println("Result Yearly"+result+"\n");
//        }catch(Exception  e){
//            e.printStackTrace();
//        }
//        mAnnuityAmtYly = MathFunctions.roundOF(result);
        mAnnuityAmtYly = MathFunctions.roundOF(mPremiumBudget * (((mAnnuityRateYly + mIncentiveRateYly))/1000.0D));
        if(mAnnuityAmtYly<3000){
            mAnnuityAmtYly=0;
        }
        //System.out.println("Monthly Annuity"+mAnnuityAmtMly);
    }

    public double getIncentiveRate()
    {

        mIncentiveRateMly=0.0;
        mIncentiveRateQly=0.0;
        mIncentiveRateHly=0.0;
        mIncentiveRateYly=0.0;
        if(mPremiumBudget>=150000 && mPremiumBudget<300000){
            mIncentiveRateMly=2.0;
            mIncentiveRateQly=2.5;
            mIncentiveRateHly=2.5;
            mIncentiveRateYly=3.0;
        }else if(mPremiumBudget>=300000 && mPremiumBudget<500000){
            mIncentiveRateMly=3.25;
            mIncentiveRateQly=3.5;
            mIncentiveRateHly=3.5;
            mIncentiveRateYly=3.75;
        }else if(mPremiumBudget>=500000){
            mIncentiveRateMly=3.5;
            mIncentiveRateQly=3.75;
            mIncentiveRateHly=3.75;
            mIncentiveRateYly=4.0;
        }
        return 0.0D;
    }

    public double getAnnuityRate()
    {
        mAnnuityRateMly = 0.0;
        mAnnuityRateQly = 0.0;
        mAnnuityRateHly = 0.0;
        mAnnuityRateYly = 0.0;
        String[] searchData=new String[]{mAge+""};

        int[] searchDataIndex=new int[]{0};

        int[] requiredDataIndex=new int[]{1,2,3,4};
//        Reader rd=new Reader(searchData, searchDataIndex, "props/Pension Plans/plan189/annuity"+mPensionOptions+".txt", true, requiredDataIndex);
        Reader rd=new Reader(mAppMIDlet, searchData, searchDataIndex, "props/Pension Plans/plan189/annuity"+mPensionOptions+".txt", true, requiredDataIndex);
        rd.searchData();
        Vector data=rd.getrequiredData();
        String[] dataTemp=null;//=(String[])data.elementAt(a);

        //System.out.print("Size" + data.size());
        if(data.size()>0)
        {
            for(int a=0;a<data.size();a++)
            {
                 dataTemp=(String[])data.elementAt(a);
                  for(int b=0;b<dataTemp.length;b++)
                  {
                        mAnnuityRateMly = Double.parseDouble(dataTemp[0]);
                        mAnnuityRateQly = Double.parseDouble(dataTemp[1]);
                        mAnnuityRateHly = Double.parseDouble(dataTemp[2]);
                        mAnnuityRateYly = Double.parseDouble(dataTemp[3]);
                  }
            }
            //System.out.println("Incent m" + mAnnuityRateMly + "Incent q" + mAnnuityRateQly + "Incent H" + mAnnuityRateHly+"Incent Y" + mAnnuityRateYly);
        }
        return 0.0D;
    }

    private String getAnnuityDescription() {
        String annuityDescription="";
        if(mPensionOptions.equals("A")){
                annuityDescription="Annuity for Life";
        }else if(mPensionOptions.equals("B")){
                annuityDescription="Annuity for Min. 5 years and life thereafter";
        }else if(mPensionOptions.equals("C")){
                annuityDescription="Annuity for Min 10 years and life thereafter";
        }else if(mPensionOptions.equals("D")){
                annuityDescription="Annuity for Min 15 years and life thereafter";
        }else if(mPensionOptions.equals("E")){
                annuityDescription="Annuity for Min 20 years and life thereafter";
        }else if(mPensionOptions.equals("F")){
                annuityDescription="Annuity for Life with Return Of Purchase price on death";
        }else if(mPensionOptions.equals("G")){
                annuityDescription="Immediate Annuity increasing at 3 % p.a (simple) payable for life";
        }else if(mPensionOptions.equals("H")){
                annuityDescription="Annuity for Life and thereafter 50% to spouse";
        }else if(mPensionOptions.equals("I")){
                annuityDescription="Annuity for Life and thereafter 100% to spouse";
        }
        validatePlan189.pensionOption=annuityDescription;
        return annuityDescription;
    }

    private String checkAmount(long amt) {
        String amount="NA";
        if(amt>0){
            amount=amt+"";
        }
        return  amount;
    }  
}


