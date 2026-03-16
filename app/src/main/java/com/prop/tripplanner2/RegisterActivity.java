package com.prop.tripplanner2;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class RegisterActivity extends AppCompatActivity{
    private TextView  login;
    private TextView registerUser;
    private EditText editTextFullName,editTextEmail,editTextPassword;
    private ProgressBar progressBar;
    private String name, mobilenumber, email, username,prof, password;
    Connection conn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        editTextFullName=(EditText) findViewById(R.id.fullName);
        editTextEmail=(EditText) findViewById(R.id.email);
        editTextPassword=(EditText) findViewById(R.id.password);

        progressBar=(ProgressBar) findViewById(R.id.progressBar);


        registerUser=(Button) findViewById(R.id.registerUser);
        registerUser.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                name = editTextFullName.getText().toString();

                email = editTextEmail.getText().toString();
                password = editTextPassword.getText().toString();

                try {
                    if(verify())
                    {
                        new QuerySQL().execute();
                    }


                } catch (Exception e) {
                    Log.e("ERRO",e.getMessage());
                }


            }
        });

        login=(TextView) findViewById(R.id.login);
        login.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(i);


            }
        });



    }

    public boolean verify()
    {
//		EditText name, userName, password, cpassword, email, phoneNumber;
        Boolean ret=true;
        if(editTextFullName.getText().toString().length()<1){editTextFullName.setError("Field Required");ret=false;}
        if(editTextPassword.getText().toString().length()<1){editTextPassword.setError("Field Required");ret=false;}

        if(editTextEmail.getText().toString().length()<10){editTextEmail.setError("Invalid Phone Number");ret=false;}
        if(editTextEmail.getText().toString().length()<1){editTextEmail.setError("Field Required");ret=false;}
        String expression = "^([0-9\\+]|\\(\\d{0,1}\\))[0-9\\-\\. ]{0,15}$";
        CharSequence inputString = editTextEmail.getText().toString();
        Pattern pattern = Pattern.compile(expression);
        Matcher matcher = pattern.matcher(inputString);
        if (matcher.matches())
        {

        }
        else
        {
            editTextEmail.setError("Invalid Number");ret=false;
        }

        return ret;
    }


    public class QuerySQL extends AsyncTask<String, Void, Boolean> {

        ProgressDialog pDialog ;
        Exception error;
        ResultSet rs;
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            pDialog = new ProgressDialog(RegisterActivity.this);
            pDialog.setTitle("Registration");
            pDialog.setMessage("Registering your credentials...");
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


            try {
                Statement statement = conn.createStatement();
                int success=statement.executeUpdate("insert into userdetails values('"+name+"','"+password+"','"+email+"')");

                if (success >= 1) {
                    // successfully created product

                    return true;
                    // closing this screen
//					finish();
                } else {
                    // failed to create product
                    return false;
                }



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

                Toast.makeText(getBaseContext(),"Successfully created your credentials." ,Toast.LENGTH_LONG).show();

//					System.out.println("ELSE(JSON) LOOP EXE");
                try {// try3 open

                    Intent i = new Intent(getApplicationContext(),
                            LoginActivity.class);
                    startActivity(i);

                } catch (Exception e1) {
                    Toast.makeText(getBaseContext(), e1.toString(),
                            Toast.LENGTH_LONG).show();

                }


            }else
            {
                if(error!=null)
                {
                    Toast.makeText(getApplicationContext(),error.toString() ,Toast.LENGTH_LONG).show();
                    Log.d("Error not null...", error.toString());
                }
                else
                {
                    Toast.makeText(getBaseContext(),"Not crreated your credentials!!!" ,Toast.LENGTH_LONG).show();
                }
            }
            super.onPostExecute(result1);
        }
    }



}