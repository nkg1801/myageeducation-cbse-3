package com.myAgeEducation.cbseClass3;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.io.IOException;
import java.util.Objects;

public class FirebaseManager {
    private final Context _context;

    FirebaseManager(Activity context)
    {
        _context = context;
        openDatabase();
    }

    private void openDatabase()
    {
        DatabaseHelper _databaseHelper = new DatabaseHelper(_context);
        try
        {
            _databaseHelper.createDataBase();
        }
        catch(IOException e)
        {
            Log.d("CBSE_ERROR_OPENDATABASE", Objects.requireNonNull(e.getMessage()));
        }

        _databaseHelper.openDataBase();
    }

    static void readAds(final FirebaseCallback firebaseCallback)
    {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = firebaseDatabase.getReference("ads");
        databaseReference.addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(@NonNull com.google.firebase.database.DataSnapshot snapshot) {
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
            public void onCancelled(@NonNull DatabaseError firebaseError) {
                Log.d("Exception: ", firebaseError.getMessage());
                firebaseCallback.onCallback("0");
            }
        });
    }
}
