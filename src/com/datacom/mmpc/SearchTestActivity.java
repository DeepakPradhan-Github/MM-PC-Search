package com.datacom.mmpc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;

public class SearchTestActivity extends Activity {
	
	AutoCompleteTextView textView ;
    /** Called when the activity is first created. */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.search_layout);

        textView = (AutoCompleteTextView) findViewById(R.id.autocomplete_country);
        String[] countries = getResources().getStringArray(R.array.countries_array);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.list_item, countries);
        //ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.list_item, COUNTRIES);
        textView.setAdapter(adapter);
        callSearchButton();
    }

    /*static final String[] COUNTRIES = new String[] {
    	  "plan90", "90", "Marriage/Education Annuity with profit plan",
    	  "plan102", "102", "Jeevan Kishore",
    	  "plan103", "103", "Jeevan Chhaya",
    	  "plan159", "159", "Komal Jeevan",
    	  "plan168", "168", "Jeevan Anurag",
    	  "plan184", "184", "Child Career Plan",
    	  "plan185", "185", "Child Future Plan"
    	};*/
    
    private void callSearchButton()
    {
        Button registerBtn = (Button)findViewById(R.id.searchBtn);
        registerBtn.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				String searchString = getFieldData(R.id.autocomplete_country);
 				
 				if( searchString.equalsIgnoreCase("plan90") || searchString.equalsIgnoreCase("90") || searchString.equalsIgnoreCase("Marriage/Education Annuity with profit plan") )
 				{
 					System.out.println("its plan 90...dude");
 					Bundle b=new Bundle();
					b.putInt("PlanNumber", 90);
					Intent plan90Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan90Intent.putExtras(b);
					startActivity(plan90Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 				else if( searchString.equalsIgnoreCase("plan102") || searchString.equalsIgnoreCase("102") || searchString.equalsIgnoreCase("Jeevan Kishore") )
 				{
 					Bundle b=new Bundle();
					b.putInt("PlanNumber", 102);
					Intent plan102Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan102Intent.putExtras(b);
					startActivity(plan102Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 				else if( searchString.equalsIgnoreCase("plan103") || searchString.equalsIgnoreCase("103") || searchString.equalsIgnoreCase("Jeevan Chhaya") )
 				{
 					Bundle b=new Bundle ();
					b.putInt("PlanNumber", 103);
					Intent plan103Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan103Intent.putExtras(b);
					startActivity(plan103Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 				else if( searchString.equalsIgnoreCase("plan159") || searchString.equalsIgnoreCase("159") || searchString.equalsIgnoreCase("Komal Jeevan") )
 				{
 					Bundle b=new Bundle();
					b.putInt("PlanNumber", 159);
					Intent plan159Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan159Intent.putExtras(b);
					startActivity(plan159Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 				else if( searchString.equalsIgnoreCase("plan168") || searchString.equalsIgnoreCase("168") || searchString.equalsIgnoreCase("Jeevan Anurag") )
 				{
 			    	Bundle b=new Bundle();
					b.putInt("PlanNumber", 168);
					Intent plan168Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan168Intent.putExtras(b);
					startActivity(plan168Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 				else if( searchString.equalsIgnoreCase("plan184") || searchString.equalsIgnoreCase("184") || searchString.equalsIgnoreCase("Child Career Plan") )
 				{
			    	Bundle b=new Bundle();
					b.putInt("PlanNumber", 184);
					Intent plan184Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan184Intent.putExtras(b);
					startActivity(plan184Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);;
 				}
 				else if( searchString.equalsIgnoreCase("plan185") || searchString.equalsIgnoreCase("185") || searchString.equalsIgnoreCase("Child Future Plan") )
 				{
 					Bundle b=new Bundle();
					b.putInt("PlanNumber", 185);
					Intent plan185Intent=new Intent(SearchTestActivity.this, validatePlans.class);
					plan185Intent.putExtras(b);
					startActivity(plan185Intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
 				}
 			}
 			catch(Exception e){
 				e.printStackTrace();
 			}
 		}
	 	}); 
    }
    
    public String getFieldData(int editTextId) {
		String fieldData="";
		try {
			EditText editField=(EditText)findViewById(editTextId);
			fieldData=editField.getText()+"";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldData;
	}
}