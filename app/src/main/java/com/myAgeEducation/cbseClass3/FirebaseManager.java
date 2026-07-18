package com.myAgeEducation.cbseClass3;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class FirebaseManager {
    private DatabaseHelper _databaseHelper;
    private Context _context;
    private String _contestRules;

    FirebaseManager(Activity context)
    {
        _context = context;
        openDatabase();
    }

    void getContestRules(final FirebaseCallback firebaseCallback)
    {
        Firebase.goOnline();
        Firebase ref = new Firebase(Util.ContestRoot + "/misc/contest_rules_version");
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if(snapshot.getValue() == null)
                {
                    return;
                }
                else
                {
                    String temp = snapshot.getValue(String.class);
                    int cloudContestRuleVersion = Integer.parseInt(temp);
                    int localVersion = _databaseHelper.getLocalContestRuleVersion();
                    if(cloudContestRuleVersion > localVersion)
                    {
                        // get the rules from cloud
                        Firebase ref1 = new Firebase(Util.ContestRoot + "/misc/contest_rules");
                        ref1.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(DataSnapshot snapshot) {
                                if(snapshot.getValue() != null)
                                {
                                    _contestRules = snapshot.getValue().toString();
                                }
                            }

                            @Override
                            public void onCancelled(FirebaseError firebaseError) {
                                Firebase.goOffline();
                                Log.d("CBSE_Exception: ", firebaseError.getMessage());
                            }
                        });
                    }
                    else
                    {
                        // get the rules from local database
                        _contestRules = _databaseHelper.getContestRules();
                    }
                }
                firebaseCallback.onCallback(_contestRules);
            }

            @Override
            public void onCancelled(FirebaseError firebaseError) {
                Firebase.goOffline();
                Log.d("CBSE_Exception: ", firebaseError.getMessage());
            }
        });
    }

    private void openDatabase()
    {
        _databaseHelper = new DatabaseHelper(_context);
        try
        {
            _databaseHelper.createDataBase();
        }
        catch(IOException e)
        {
            Log.d("CBSE_ERROR_OPENDATABASE", e.getMessage());
        }

        _databaseHelper.openDataBase();
    }

    /*static void updateGetMoreClicked(String appTitle)
    {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        String uuid = UUID.randomUUID().toString();
        String path = "getmore-clicked/cbse-3/" + appTitle + "/" + uuid + "/";
        DatabaseReference databaseReference = firebaseDatabase.getReference(path);
        databaseReference.setValue(uuid);
    }

    static void updateAdButtonClicked()
    {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        String uuid = UUID.randomUUID().toString();
        String temp = Util.AdDetail.getLink();
        temp = temp.replace(".", "");
        temp = temp.replace("/", "");
        temp = temp.replace(".", "");
        temp = temp.replace("https", "");
        temp = temp.replace("http", "");
        temp = temp.replace(":", "");
        String path = "chapters-ads-clicked/" + Util.SyllabusAndGrade + "/" + temp + "/" + uuid + "/";
        DatabaseReference databaseReference = firebaseDatabase.getReference(path);
        databaseReference.setValue(Util.getCurrentDateTime());
    }*/

    static void readAds(final FirebaseCallback firebaseCallback)
    {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = firebaseDatabase.getReference("ads");
        databaseReference.addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(com.google.firebase.database.DataSnapshot snapshot) {
                try{
                    Util.AdDetail = snapshot.getValue(Ads.class);
                    firebaseCallback.onCallback("1");
                }
                catch(Exception e)
                {
                    firebaseCallback.onCallback("0");
                }
            }
            @Override
            public void onCancelled(DatabaseError firebaseError) {
                Log.d("Exception: ", firebaseError.getMessage());
                firebaseCallback.onCallback("0");
            }
        });
    }
}
