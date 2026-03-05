package com.datacom.mmpc;

import java.util.ArrayList;
import java.util.List;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;

import com.datacom.mmpc.AppInfoAdapter.ViewHolder;

  public class mmpc extends Activity {
	private GridView mGridMain1;
//	private GridView mGridMain;
	int value1=0;
	TextView tv;	
	
	@Override
	   public void onCreate(Bundle savedInstanceState) {
	       super.onCreate(savedInstanceState);	       	       
	       showMainList();	       
	}	
	
	public void showMainList(){			
	       setContentView(R.layout.main_menu);
	       value1=0;
	       /*tv=(TextView)findViewById(R.id.mywidget);
	       tv.setSelected(true);*/
	       mGridMain1 = (GridView)findViewById(R.id.gvMain1);
	       Resources res = getResources();
	       List<AppInfo> listAppInfo = new ArrayList<AppInfo>();
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_103), "Children Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_133), "Endowment Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_108), "MoneyBack Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_165), "Special Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_171), "Single Premium"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_2), "WholeLife Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_189), "Pension Plan"));
	       listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_903), "Health Plan"));
	       mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		   mGridMain1.setOnItemClickListener(mItemClickListener);
	       
	       /*mGridMain.setAdapter(new AppInfoAdapter(this, listAppInfo));
	       mGridMain.setOnItemClickListener(mItemClickListener); // add a ItemClickListener
*/	   }
	
	public void showChildrenList(){		
		value1=1;		
		setContentView(R.layout.main_menu);		
		/*tv=(TextView)findViewById(R.id.mywidget);
	    tv.setSelected(true);*/
		mGridMain1 = (GridView)findViewById(R.id.gvMain1);
	    Resources res = getResources();
	    List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_90), "90-EDU. ANN. END."));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_102), "102-JVN KISHORE"));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_103), "103-JVN CHHAYA"));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_159), "159-KOMAL JVN"));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_168), "168-JVN ANURAG"));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_184), "184-CHILD CAREER PLAN"));
	    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_185), "185-CHILD FUTURE PLAN"));	    
	    mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
	    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
	    mGridMain1.setAnimation(anim);
	    mGridMain1.setOnItemClickListener(mItemClickListener);  	
    }
	
	 public void showEndowmentList(){
		 value1=2;
		setContentView(R.layout.main_menu);
		/*tv=(TextView)findViewById(R.id.mywidget);
	    tv.setSelected(true);*/
		mGridMain1 = (GridView)findViewById(R.id.gvMain1);
		Resources res = getResources();
		List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_14), "14-ENDOWMENT"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_48), "48-LTD. PYMT END"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_88), "88-JVN MITRA"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_89), "89-JVN SATHI"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_91), "91-NEW JANARAKSHA"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_133), "133-JVN MITRA-TRIPLE CVR"));
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_149), "149-JVN ANAND"));		    
		mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
	    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
	    mGridMain1.setAnimation(anim);
	    mGridMain1.setOnItemClickListener(mItemClickListener);   
    }
	 
	 public void showHealthPlanList(){
		value1=3;
		setContentView(R.layout.main_menu);
		/*tv=(TextView)findViewById(R.id.mywidget);
	    tv.setSelected(true);*/
		mGridMain1 = (GridView)findViewById(R.id.gvMain1);
		Resources res = getResources();
		List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
		listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_903), "903-JVN Arogya"));	    
		mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
	    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
	    mGridMain1.setAnimation(anim);
	    mGridMain1.setOnItemClickListener(mItemClickListener);     
	}
	 
	 public void showMoneyBackList(){
		 value1=4;
		 setContentView(R.layout.main_menu);
		 /*tv=(TextView)findViewById(R.id.mywidget);
	       tv.setSelected(true);*/
		 mGridMain1 = (GridView)findViewById(R.id.gvMain1);
			Resources res = getResources();
			List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_75), "75-MONEY-BACK"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_93), "93-NEW MONEY-BACK"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_106), "106-JVN SURABHI-15YRS"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_107), "107-JVN SURABHI-20YRS"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_108), "108-JVN SURABHI-25YRS"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_178), "178-JVN TARANG"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_179), "179-NEW BIMA GOLD"));
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_192), "192-JVN BHARATI-I"));			    
			mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
		    mGridMain1.setAnimation(anim);
		    mGridMain1.setOnItemClickListener(mItemClickListener);  
	}
	 
	 public void showPensionList(){
		 value1=5;
		 	setContentView(R.layout.main_menu);
		 	/*tv=(TextView)findViewById(R.id.mywidget);
		       tv.setSelected(true)*/;
		       mGridMain1 = (GridView)findViewById(R.id.gvMain1);
			Resources res = getResources();
			List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_189), "189-JVN AKSHAY-VI"));		    
			mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
		    mGridMain1.setAnimation(anim);
		    mGridMain1.setOnItemClickListener(mItemClickListener);  
	    }
	 
	 public void showSinglePremium(){
		 value1=6;
		 setContentView(R.layout.main_menu);
		 /*tv=(TextView)findViewById(R.id.mywidget);
	       tv.setSelected(true);*/
	       mGridMain1 = (GridView)findViewById(R.id.gvMain1);
			Resources res = getResources();
			List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_171), "171-BIMA NIVESH-2005")); 
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_175), "175-BIMA BACHAT"));			
			mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
		    mGridMain1.setAnimation(anim);
		    mGridMain1.setOnItemClickListener(mItemClickListener);  
	    }
	    
	    public void showSpecialList(){
	    	value1=7;
	    	 setContentView(R.layout.main_menu);
	    	 /*tv=(TextView)findViewById(R.id.mywidget);
		       tv.setSelected(true);*/
	    	 mGridMain1 = (GridView)findViewById(R.id.gvMain1);
				Resources res = getResources();
				List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_162), "162-JVN SHREE-I"));
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_164), "164-ANMOL JVN-I"));
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_165), "165-JVN SARAL"));
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_167), "167-JVN PRAMUKH"));
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_186), "186-JVN AMRIT"));
				listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_190), "190-AMULYA JVN-I"));				    
				mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
			    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
			    mGridMain1.setAnimation(anim);
			    mGridMain1.setOnItemClickListener(mItemClickListener);     	
	    }    
	    
	    
	    public void showWholeLifeList(){
	    	value1=8;
	    	setContentView(R.layout.main_menu);
	    	/*tv=(TextView)findViewById(R.id.mywidget);
		       tv.setSelected(true);*/
	    	mGridMain1 = (GridView)findViewById(R.id.gvMain1);
			Resources res = getResources();
			List <AppInfo> listAppInfo = new ArrayList<AppInfo>();
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_2), "2-WHOLE LIFE WITH PROFIT")); 
			listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.plan_5), "5-LTD PAYMENT WHOLELIFE WITH PROFIT"));			
			mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    final Animation anim = AnimationUtils.loadAnimation(this, R.anim.right_slide_in);
		    mGridMain1.setAnimation(anim);
		    mGridMain1.setOnItemClickListener(mItemClickListener);  
		}
	    
	    
	    
	    
	   // our handle for listener
	   private OnItemClickListener mItemClickListener = new OnItemClickListener() {

		public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
			ViewHolder holder = (ViewHolder)view.getTag();			
			
			if(holder == null) {
				
				return;
			}else if(value1==0){ 
					if(pos==0){										
						showChildrenList();						
					}else if(pos==1){						
						showEndowmentList();						
					}else if(pos==2){
						showMoneyBackList();
						//showHealthPlanList();						
					}else if(pos==3){
						showSpecialList();
						//showMoneyBackList();						
					}else if(pos==4){
						showSinglePremium();
						//showPensionList();						
					}else if(pos==5){
						showWholeLifeList();
						//showSinglePremium();						
					}else if(pos==6){
						showPensionList();
						//showSpecialList();						
					}else if(pos==7){
						showHealthPlanList();	
						//showWholeLifeList();						
					}
			}else if(value1==1){				
				if(pos==0){					
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 90);
					Intent plan90Intent=new Intent(mmpc.this, validatePlans.class);
					plan90Intent.putExtras(b);
					startActivity(plan90Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
//					showChildrenList();
				}else if(pos==1){					
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 102);
					Intent plan102Intent=new Intent(mmpc.this, validatePlans.class);
					plan102Intent.putExtras(b);
					startActivity(plan102Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
//					showEndowmentList();
				}else if(pos==2){					
//					showHealthPlanList();
					Bundle b=new Bundle ();
					b.putInt("PlanNumber", 103);
					Intent plan103Intent=new Intent(mmpc.this, validatePlans.class);
					plan103Intent.putExtras(b);
					startActivity(plan103Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);					
				}else if(pos==3){					
//					showMoneyBackList();					
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 159);
					Intent plan159Intent=new Intent(mmpc.this, validatePlans.class);
					plan159Intent.putExtras(b);
					startActivity(plan159Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==4){					
//					showPensionList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 168);
					Intent plan168Intent=new Intent(mmpc.this, validatePlans.class);
					plan168Intent.putExtras(b);
					startActivity(plan168Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==5){					
//					showSinglePremium();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 184);
					Intent plan184Intent=new Intent(mmpc.this, validatePlans.class);
					plan184Intent.putExtras(b);
					startActivity(plan184Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==6){					
//					showSpecialList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 185);
					Intent plan185Intent=new Intent(mmpc.this, validatePlans.class);
					plan185Intent.putExtras(b);
					startActivity(plan185Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==2){				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 14);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){					
//					showSpecialList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 48);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);					
				}else if(pos==2){					
//					showEndowmentList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 88);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==3){					
//					showHealthPlanList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 89);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==4){					
//					showMoneyBackList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 91);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==5){					
//					showPensionList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 133);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==6){					
//					showSinglePremium();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 149);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==3){				
				if(pos==0){									
//					showChildrenList();
					Intent plan903Intent=new Intent(mmpc.this, validatePlan903.class);					
					startActivity(plan903Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==4){				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 75);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){					
//					showEndowmentList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 93);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==2){					
//					showHealthPlanList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 106);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==3){					
//					showMoneyBackList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 107);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==4){					
//					showPensionList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 108);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==5){					
//					showSinglePremium();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 178);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==6){					
//					showSpecialList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 179);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==7){					
//					showWholeLifeList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 192);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==5){				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 189);
					Intent plan14Intent=new Intent(mmpc.this, validatePlan189.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==6){				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 171);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){					
//					showEndowmentList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 175);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==7){ 				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();	
					b.putInt("PlanNumber", 162);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){					
//					showEndowmentList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 164);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==2){					
//					showHealthPlanList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 165);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans165.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==3){					
//					showMoneyBackList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 167);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==4){					
//					showPensionList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 186);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==5){					
//					showSinglePremium();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 190);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}else if(value1==8){				
				if(pos==0){									
//					showChildrenList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 2);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){					
//					showEndowmentList();
					Bundle b=new Bundle();
					b.putInt("PlanNumber", 5);
					Intent plan14Intent=new Intent(mmpc.this, validatePlans.class);
					plan14Intent.putExtras(b);
					startActivity(plan14Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}
			}	
		}
	};
	
    public boolean onCreateOptionsMenu(Menu menu) {
    	// TODO Auto-generated method stub
    	MenuInflater inflater=getMenuInflater();
    	inflater.inflate(R.menu.back, menu);    	
    	return true;    	
    }
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.Back){
    		//System.out.println("Exit Selected");
    		if(value1==0){
    			Intent backIntent=new Intent(mmpc.this, mainMenu.class);
    			startActivity(backIntent);
    		}else {
    			showMainList();
    		}
    	}    	
		return false;    	
    }
	
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		// TODO Auto-generated method stub
		if(keyCode==event.KEYCODE_BACK && event.getRepeatCount()==0){
			Log.d("Back Pressed","2 Back Key is pressed");
			if(value1==0){
    			Intent backIntent=new Intent(mmpc.this, mainMenu.class);
    			startActivity(backIntent);
    		}else {
    			showMainList();
    		}			
		}
		return false;
	}
}





	
	

	
	
