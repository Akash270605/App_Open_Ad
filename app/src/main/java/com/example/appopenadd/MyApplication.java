package com.example.appopenadd;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.google.android.gms.ads.MobileAds;

public class MyApplication extends Application
        implements Application.ActivityLifecycleCallbacks,
        DefaultLifecycleObserver {

    private Activity currentActivity;
    private AppOpenManager appOpenManager;

    @Override
    public void onCreate() {
        super.onCreate();
        Toast.makeText(this, "MyApplication Started", Toast.LENGTH_SHORT).show();

        MobileAds.initialize(this);

        registerActivityLifecycleCallbacks(this);

        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);

        appOpenManager = new AppOpenManager(this);
    }

    @Override
    public void onStart(@NonNull LifecycleOwner owner) {
        if (currentActivity != null) {
            appOpenManager.showAdIfAvailable(currentActivity);
        }

    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {

        currentActivity = activity;

    }

    @Override public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {}
    @Override public void onActivityResumed(@NonNull Activity activity) {}
    @Override public void onActivityPaused(@NonNull Activity activity) {}
    @Override public void onActivityStopped(@NonNull Activity activity) {}
    @Override public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {}
    @Override public void onActivityDestroyed(@NonNull Activity activity) {}
}