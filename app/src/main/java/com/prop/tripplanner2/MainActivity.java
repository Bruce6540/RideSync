package com.prop.tripplanner2;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class MainActivity extends Activity {

	Button adminbtn1,userbtn1,b1,b2,b3;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		b1=(Button)findViewById(R.id.btn1);
		b2=(Button)findViewById(R.id.btn2);
		
		
		b1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				
				Intent intent=new Intent(MainActivity.this,AdminLoginActivity.class);
				
				startActivity(intent);	
				
			}
			
		});
		
		b2.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				
				Intent intent=new Intent(MainActivity.this,LoginActivity.class);
				
				startActivity(intent);	
				
			}
			
		});
		
		

			
	}


}
