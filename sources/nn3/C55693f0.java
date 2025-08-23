package nn3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import kn3.C40948g;
import on3.C57973b;

/* compiled from: DataCollectionArbiter.java */
/* renamed from: nn3.f0 */
/* loaded from: classes10.dex */
public class C55693f0 {

    /* renamed from: a */
    public final SharedPreferences f220747a;

    /* renamed from: b */
    public final FirebaseApp f220748b;

    /* renamed from: c */
    public final Object f220749c;

    /* renamed from: d */
    public TaskCompletionSource<Void> f220750d;

    /* renamed from: e */
    public boolean f220751e;

    /* renamed from: f */
    public boolean f220752f;

    /* renamed from: g */
    public Boolean f220753g;

    /* renamed from: h */
    public final TaskCompletionSource<Void> f220754h;

    public C55693f0(FirebaseApp firebaseApp) {
        Object obj = new Object();
        this.f220749c = obj;
        this.f220750d = new TaskCompletionSource<>();
        this.f220751e = false;
        this.f220752f = false;
        this.f220754h = new TaskCompletionSource<>();
        Context contextM53256k = firebaseApp.m53256k();
        this.f220748b = firebaseApp;
        this.f220747a = C55698i.m173748q(contextM53256k);
        Boolean boolM173704b = m173704b();
        this.f220753g = boolM173704b == null ? m173703a(contextM53256k) : boolM173704b;
        synchronized (obj) {
            try {
                if (m173706d()) {
                    this.f220750d.trySetResult(null);
                    this.f220751e = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public static Boolean m173701g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e14) {
            C40948g.m122788f().m122793e("Could not read data collection permission from manifest", e14);
            return null;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: i */
    public static void m173702i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    /* renamed from: a */
    public final Boolean m173703a(Context context) {
        Boolean boolM173701g = m173701g(context);
        if (boolM173701g == null) {
            this.f220752f = false;
            return null;
        }
        this.f220752f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM173701g));
    }

    /* renamed from: b */
    public final Boolean m173704b() {
        if (!this.f220747a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f220752f = false;
        return Boolean.valueOf(this.f220747a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    /* renamed from: c */
    public void m173705c(boolean z14) {
        if (!z14) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f220754h.trySetResult(null);
    }

    /* renamed from: d */
    public synchronized boolean m173706d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f220753g;
            zBooleanValue = bool != null ? bool.booleanValue() : m173707e();
            m173708f(zBooleanValue);
        } catch (Throwable th4) {
            throw th4;
        }
        return zBooleanValue;
    }

    /* renamed from: e */
    public final boolean m173707e() {
        try {
            return this.f220748b.m53261u();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public final void m173708f(boolean z14) {
        C40948g.m122788f().m122790b(String.format("Crashlytics automatic data collection %s by %s.", z14 ? "ENABLED" : Constants.AMENITY_STATE_DISABLED, this.f220753g == null ? "global Firebase setting" : this.f220752f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    /* renamed from: h */
    public synchronized void m173709h(Boolean bool) {
        if (bool != null) {
            try {
                this.f220752f = false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f220753g = bool != null ? bool : m173703a(this.f220748b.m53256k());
        m173702i(this.f220747a, bool);
        synchronized (this.f220749c) {
            try {
                if (m173706d()) {
                    if (!this.f220751e) {
                        this.f220750d.trySetResult(null);
                        this.f220751e = true;
                    }
                } else if (this.f220751e) {
                    this.f220750d = new TaskCompletionSource<>();
                    this.f220751e = false;
                }
            } finally {
            }
        }
    }

    /* renamed from: j */
    public Task<Void> m173710j() {
        Task<Void> task;
        synchronized (this.f220749c) {
            task = this.f220750d.getTask();
        }
        return task;
    }

    /* renamed from: k */
    public Task<Void> m173711k() {
        return C57973b.m181321b(this.f220754h.getTask(), m173710j());
    }
}
