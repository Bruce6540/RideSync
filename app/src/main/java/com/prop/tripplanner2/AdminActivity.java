package com.prop.tripplanner2;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;

import java.sql.Connection;

public class AdminActivity extends Activity {

	Button adminbtn1,b,b1,b2,b3,b4,b5;
	String user1;
	Connection conn;
	TextView t1;
	String bmi2;
	private TextView  login;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.admin_main);
		
		//SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
		//user1=preferences1.getString("username",null);


		b1=(Button)findViewById(R.id.btn1);
		b2=(Button)findViewById(R.id.btn2);
		b3=(Button)findViewById(R.id.btn3);

		b1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent intent=new Intent(AdminActivity.this, AddMember.class);

				startActivity(intent);

			}

		});
		b3.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent intent=new Intent(AdminActivity.this, MainActivity.class);

				startActivity(intent);

			}

		});


		b2.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub


				//Intent intent=new Intent(AdminActivity.this,ViewBookedSlot.class);

				//startActivity(intent);

				Intent intent=new Intent(AdminActivity.this,Direction_A1.class);
				intent.putExtra("tolat", "8.7150");
				intent.putExtra("tolong", "77.7656");
				intent.putExtra("location", "location");
				intent.putExtra("fromlat", "8.1833");
				intent.putExtra("fromlong", "77.4119");
				startActivity(intent);

			}

		});
		
		b3.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
			
				Intent intent=new Intent(AdminActivity.this, MainActivity.class);
				
				startActivity(intent);
				
			}
			
		});
		
		
	}

	
}
