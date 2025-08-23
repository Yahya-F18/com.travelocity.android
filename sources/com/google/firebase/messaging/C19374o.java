package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: FcmLifecycleCallbacks.java */
/* renamed from: com.google.firebase.messaging.o */
/* loaded from: classes10.dex */
public class C19374o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final Queue<String> f64007d = new ArrayDeque(10);

    /* renamed from: a */
    public final void m53589a(Intent intent) {
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String strM53513h = C19363i0.m53513h(extras);
                if (!TextUtils.isEmpty(strM53513h)) {
                    if (this.f64007d.contains(strM53513h)) {
                        return;
                    } else {
                        this.f64007d.add(strM53513h);
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException e14) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e14);
        }
        if (C19363i0.m53505E(bundle)) {
            C19363i0.m53529x(bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @SuppressLint({"ThreadPoolCreation"})
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        m53589a(intent);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
