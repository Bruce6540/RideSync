package com.prop.tripplanner2;


import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserActivity extends Activity {

	Button adminbtn1,userbtn1,b1,b2,b3,b4,b5;
	String user1,groupmember="",grouplatitude="",grouplongitude="";
	Connection conn;
	TextView t1;
	String bmi2;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.user_main);
		
		SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
		user1=preferences1.getString("username",null);

		
		b1=(Button)findViewById(R.id.btn1);
		b2=(Button)findViewById(R.id.btn2);
		b3=(Button)findViewById(R.id.btn3);
		
		b1.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				new QuerySQL().execute();


				
			}
			
		});

		b2.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent intent=new Intent(UserActivity.this, Message.class);

				startActivity(intent);



			}

		});
		
		b3.setOnClickListener(new OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
			
				Intent intent=new Intent(UserActivity.this, LoginActivity.class);
				
				startActivity(intent);	
				
			}
			
		});
		
		
	}
	public class QuerySQL extends AsyncTask<String, Void, Boolean> {

		ProgressDialog pDialog ;
		Exception error;
		ResultSet rs;
		@Override
		protected void onPreExecute() {
			super.onPreExecute();

			pDialog = new ProgressDialog(UserActivity.this);
			pDialog.setTitle("Location");
			pDialog.setMessage("Group Location...");
			pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
			pDialog.setIndeterminate(false);
			pDialog.setCancelable(false);
			pDialog.show();
		}

		@Override
		protected Boolean doInBackground(String... args) {




			try {


				Class.forName("com.mysql.jdbc.Driver");
				conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/tripplanner","admin","cU5zYktH");
			} catch (SQLException se) {
				Log.e("ERRO1",se.getMessage());
			} catch (ClassNotFoundException e) {
				Log.e("ERRO2",e.getMessage());
			} catch (Exception e) {
				Log.e("ERRO3",e.getMessage());
			}

			String groupname="";
			try {
				String COMANDOSQL="select * from grouptable where username='"+user1+"'";
				Statement statement = conn.createStatement();
				rs = statement.executeQuery(COMANDOSQL);
				if(rs.next()){

					groupname=rs.getString(1);


				}

				String COMANDOSQL1="select * from grouptable where groupname='"+groupname+"'";
				Statement statement1 = conn.createStatement();
				ResultSet rs1 = statement1.executeQuery(COMANDOSQL1);
				while(rs1.next()){

					groupmember = groupmember+rs1.getString(2)+",";
					grouplatitude = grouplatitude+rs1.getString(3)+",";
					grouplongitude = grouplongitude+rs1.getString(4)+",";

				}

				return true;

				// Toast.makeText(getBaseContext(),
				// "Successfully Inserted.", Toast.LENGTH_LONG).show();
			} catch (Exception e) {
				error = e;
				return false;
//				Toast.makeText(getBaseContext(),"Successfully Registered...", Toast.LENGTH_LONG).show();
			}


		}

		@SuppressLint("NewApi")
		@Override
		protected void onPostExecute(Boolean result1) {
			pDialog.dismiss ( ) ;
			if(result1)
			{



//					System.out.println("ELSE(JSON) LOOP EXE");
				try {// try3 open

					Intent intent=new Intent(UserActivity.this,Direction_A.class);
					intent.putExtra("tolat", "8.7150");
					intent.putExtra("tolong", "77.7656");
					intent.putExtra("location", "location");
					intent.putExtra("fromlat", "8.1833");
					intent.putExtra("fromlong", "77.4119");

					intent.putExtra("groupmember",groupmember);
					intent.putExtra("grouplatitude",grouplatitude);
					intent.putExtra("grouplongitude", grouplongitude);
					startActivity(intent);

				} catch (Exception e1) {
					Toast.makeText(getBaseContext(), e1.toString(),
							Toast.LENGTH_LONG).show();

				}


			}else
			{
				if(error!=null)
				{
					Toast.makeText(getBaseContext(),error.getMessage().toString() ,Toast.LENGTH_LONG).show();
				}
				else
				{
					Toast.makeText(getBaseContext(),"Check your credentials!!!" ,Toast.LENGTH_LONG).show();
				}
			}
			super.onPostExecute(result1);
		}
	}



}
