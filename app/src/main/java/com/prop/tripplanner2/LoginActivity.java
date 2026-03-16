package com.prop.tripplanner2;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class LoginActivity extends AppCompatActivity {

    private TextView register;
    private EditText editTextEmail,editTextPassword;
    Connection conn;
    private Button signIn;
    String user,pass,user1,pass1;
    private ProgressBar progressBar;
    double latitude=0.0;
    double longitude=0.0;
    //String fromlat, fromlong;
    GPSTracker gpstracker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);




        editTextEmail=(EditText) findViewById(R.id.email);
        editTextPassword=(EditText) findViewById(R.id.password);

       // progressBar=(ProgressBar) findViewById(R.id.progressBar);


        signIn=(Button) findViewById(R.id.signIn);
        signIn.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                user=editTextEmail.getText().toString();
                pass=editTextPassword.getText().toString();
                SharedPreferences.Editor editor =getSharedPreferences("username", Context.MODE_PRIVATE).edit();
                editor.putString("username",user);
                editor.commit();
                editor.apply();
                Log.d("username",user);
                Log.d("password",pass);

                gpstracker = new GPSTracker(LoginActivity.this);

                if (gpstracker.canGetLocation()) {

                    latitude = gpstracker.getLatitude();
                    longitude = gpstracker.getLongitude();


                } else {
                    //showSettingsAlert();
                }

                //startActivity(new Intent(MainActivity.this,LoginActivity.class));
               // Get_Current_GeoPoints();

                //GPSTracker gpsTracker=new GPSTracker(getApplicationContext());

                //fromlat = String.valueOf(gpsTracker.latitude);
                //fromlong = String.valueOf(gpsTracker.longitude);

                new QuerySQL().execute(user,pass);

            }

        });


        register=(TextView) findViewById(R.id.register);
        register.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));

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

            pDialog = new ProgressDialog(LoginActivity.this);
            pDialog.setTitle("Authentication");
            pDialog.setMessage("Verifying your credentials...");
            pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(false);
            pDialog.show();
        }

        @Override
        protected Boolean doInBackground(String... args) {

            user1 = new String(args[0]);
            pass1 = new String(args[1]);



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

            String group1="nil";
            try {
                String COMANDOSQL="select * from userdetails where mobile='"+user1+"' && password='"+pass1+"'";
                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                if(rs.next()){

                    String COMANDOSQL1="select * from grouptable where username='"+user1+"'";
                    Statement statement1 = conn.createStatement();
                    ResultSet rs1 = statement1.executeQuery(COMANDOSQL1);
                    if(rs1.next()){
                        group1 = rs1.getString(1);
                        SharedPreferences.Editor editor1 =getSharedPreferences("group", Context.MODE_PRIVATE).edit();
                        editor1.putString("group",group1);
                        editor1.commit();
                        editor1.apply();
                    }
                   // gpstracker = new GPSTracker(LoginActivity.this);

                    //if (gpstracker.canGetLocation()) {

                      //  latitude = gpstracker.getLatitude();
                      //  longitude = gpstracker.getLongitude();


                    //} else {
                        //showSettingsAlert();
                   // }
                    //you can hard-code the lat & long if you have issues with getting it
                    //remove the below if-condition and use the following couple of lines
                    //double latitude = 37.422005;
                    //double longitude = -122.084095


                    String query = "update grouptable set latitude = ? , longitude = ? where username = ?";
                    PreparedStatement preparedStmt = conn.prepareStatement(query);
                    preparedStmt.setString(1, ""+latitude);
                    preparedStmt.setString(2, ""+longitude);
                    preparedStmt.setString(3, ""+user1);
                    preparedStmt.executeUpdate();

                    return true;
                }

                return false;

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

                    Intent intent=new Intent(LoginActivity.this, UserActivity.class);
                    //intent.putExtra("latitude", lati);
                    //intent.putExtra("longitude", longi);
                    //intent.putExtra("loginuser", user1);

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