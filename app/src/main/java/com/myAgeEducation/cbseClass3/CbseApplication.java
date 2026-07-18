package com.myAgeEducation.cbseClass3;

import android.app.Application;

import com.firebase.client.Firebase;
import com.firebase.client.FirebaseApp;

public class CbseApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Firebase.setAndroidContext(this);
    }
}
