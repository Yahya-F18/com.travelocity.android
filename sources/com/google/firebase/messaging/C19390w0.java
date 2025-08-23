package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.expedia.bookings.utils.Constants;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

/* compiled from: Store.java */
/* renamed from: com.google.firebase.messaging.w0 */
/* loaded from: classes10.dex */
public class C19390w0 {

    /* renamed from: a */
    public final SharedPreferences f64037a;

    /* compiled from: Store.java */
    /* renamed from: com.google.firebase.messaging.w0$a */
    public static class a {

        /* renamed from: d */
        public static final long f64038d = TimeUnit.DAYS.toMillis(7);

        /* renamed from: a */
        public final String f64039a;

        /* renamed from: b */
        public final String f64040b;

        /* renamed from: c */
        public final long f64041c;

        public a(String str, String str2, long j14) {
            this.f64039a = str;
            this.f64040b = str2;
            this.f64041c = j14;
        }

        /* renamed from: a */
        public static String m53625a(String str, String str2, long j14) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put(Constants.APP_VERSION_COOKIE, str2);
                jSONObject.put("timestamp", j14);
                return jSONObject.toString();
            } catch (JSONException e14) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e14);
                return null;
            }
        }

        /* renamed from: c */
        public static a m53626c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString(Constants.APP_VERSION_COOKIE), jSONObject.getLong("timestamp"));
            } catch (JSONException e14) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e14);
                return null;
            }
        }

        /* renamed from: b */
        public boolean m53627b(String str) {
            return System.currentTimeMillis() > this.f64041c + f64038d || !str.equals(this.f64040b);
        }
    }

    public C19390w0(Context context) {
        this.f64037a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        m53618a(context, "com.google.android.gms.appid-no-backup");
    }

    /* renamed from: a */
    public final void m53618a(Context context, String str) {
        File file = new File(C0149a.getNoBackupFilesDir(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || m53623f()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            m53620c();
        } catch (IOException e14) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e14.getMessage());
            }
        }
    }

    /* renamed from: b */
    public final String m53619b(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    /* renamed from: c */
    public synchronized void m53620c() {
        this.f64037a.edit().clear().commit();
    }

    /* renamed from: d */
    public synchronized void m53621d(String str, String str2) {
        String strM53619b = m53619b(str, str2);
        SharedPreferences.Editor editorEdit = this.f64037a.edit();
        editorEdit.remove(strM53619b);
        editorEdit.commit();
    }

    /* renamed from: e */
    public synchronized a m53622e(String str, String str2) {
        return a.m53626c(this.f64037a.getString(m53619b(str, str2), null));
    }

    /* renamed from: f */
    public synchronized boolean m53623f() {
        return this.f64037a.getAll().isEmpty();
    }

    /* renamed from: g */
    public synchronized void m53624g(String str, String str2, String str3, String str4) {
        String strM53625a = a.m53625a(str3, str4, System.currentTimeMillis());
        if (strM53625a == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f64037a.edit();
        editorEdit.putString(m53619b(str, str2), strM53625a);
        editorEdit.commit();
    }
}
