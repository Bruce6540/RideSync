package com.prop.tripplanner2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.AdapterView.OnItemClickListener;

public class Templates extends Activity {
	ListView listView;
	String recvname = "";
	String mobile = "";
	String sendername = "";
	Connection conn;
	EditText edmessage;
	Button sendmsg;
	HashMap<String, String> usersList1 = null;
	ArrayList<HashMap<String, String>> usersList2 = new ArrayList<HashMap<String, String>>();

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_templates);

		listView = (ListView) findViewById(R.id.listView1);

		new MessageDisp().execute();

	}

	private void doExit() {

		Intent itt = new Intent(getApplicationContext(), Message.class);
		startActivity(itt);
	}

	@Override
	public void onBackPressed() {

		doExit();
	}

	public class MessageDisp extends AsyncTask<String, Void, Boolean> {

		ProgressDialog pDialog;
		Exception error;

		ResultSet rs;

		@Override
		protected void onPreExecute() {
			super.onPreExecute();

			pDialog = new ProgressDialog(Templates.this);
			pDialog.setTitle("Message Display");
			pDialog.setMessage("Get Message...");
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
				Log.e("ERRO1", se.getMessage());
			} catch (ClassNotFoundException e) {
				Log.e("ERRO2", e.getMessage());
			} catch (Exception e) {
				Log.e("ERRO3", e.getMessage());
			}

			try {
				String COMANDOSQL = "select * from template";
				Statement statement = conn.createStatement();
				rs = statement.executeQuery(COMANDOSQL);
				if (rs.next()) {
					do {
						usersList1 = new HashMap<String, String>();

						usersList1.put("message", rs.getString("messages"));
						Log.d("message", usersList1.toString());
						usersList2.add(usersList1);

					} while (rs.next());
					return true;
				} else {
					return false;
				}

				// Toast.makeText(getBaseContext(),
				// "Successfully Inserted.", Toast.LENGTH_LONG).show();
			} catch (Exception e) {
				error = e;
				return false;
				// Toast.makeText(getBaseContext(),"Successfully Registered...",
				// Toast.LENGTH_LONG).show();
			}

		}

		@SuppressLint("NewApi")
		@Override
		protected void onPostExecute(Boolean result1) {
			pDialog.dismiss();
			if (result1) {

				// System.out.println("ELSE(JSON) LOOP EXE");
				try {// try3 open

					listView.setAdapter(new TemplateAdapter(Templates.this,
							usersList2));
					listView.setOnItemClickListener(new OnItemClickListener() {

						public void onItemClick(AdapterView<?> parent, View v,
								int position, long id) {
							Intent intent = new Intent(Templates.this,
									Message.class);

							intent.putExtra("templatemsg",
									usersList2.get(position).get("message"));

							startActivity(intent);
						}
					});

				} catch (Exception e1) {
					Toast.makeText(getBaseContext(), e1.toString(),
							Toast.LENGTH_LONG).show();

				}

			} else {
				if (error != null) {
					Toast.makeText(getBaseContext(),
							error.getMessage().toString(), Toast.LENGTH_LONG)
							.show();
				} else {
					Toast.makeText(getBaseContext(), "No Message!!!",
							Toast.LENGTH_LONG).show();
				}
			}
			super.onPostExecute(result1);
		}
	}

}
