package ro3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import bp3.C6844g;
import com.google.firebase.FirebaseApp;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import uo3.C76121a;

/* compiled from: DeviceCacheManager.java */
/* renamed from: ro3.x */
/* loaded from: classes10.dex */
public class C65805x {

    /* renamed from: c */
    public static final C76121a f264269c = C76121a.m238306e();

    /* renamed from: d */
    public static C65805x f264270d;

    /* renamed from: a */
    public volatile SharedPreferences f264271a;

    /* renamed from: b */
    public final ExecutorService f264272b;

    public C65805x(ExecutorService executorService) {
        this.f264272b = executorService;
    }

    /* renamed from: a */
    public static /* synthetic */ void m206556a(C65805x c65805x, Context context) {
        if (c65805x.f264271a != null || context == null) {
            return;
        }
        c65805x.f264271a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: e */
    public static synchronized C65805x m206557e() {
        try {
            if (f264270d == null) {
                f264270d = new C65805x(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264270d;
    }

    /* renamed from: b */
    public C6844g<Boolean> m206558b(String str) {
        if (str == null) {
            f264269c.m238307a("Key is null when getting boolean value on device cache.");
            return C6844g.m29482a();
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return C6844g.m29482a();
            }
        }
        if (!this.f264271a.contains(str)) {
            return C6844g.m29482a();
        }
        try {
            return C6844g.m29484e(Boolean.valueOf(this.f264271a.getBoolean(str, false)));
        } catch (ClassCastException e14) {
            f264269c.m238308b("Key %s from sharedPreferences has type other than long: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: c */
    public C6844g<Double> m206559c(String str) {
        if (str == null) {
            f264269c.m238307a("Key is null when getting double value on device cache.");
            return C6844g.m29482a();
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return C6844g.m29482a();
            }
        }
        if (!this.f264271a.contains(str)) {
            return C6844g.m29482a();
        }
        try {
            try {
                return C6844g.m29484e(Double.valueOf(Double.longBitsToDouble(this.f264271a.getLong(str, 0L))));
            } catch (ClassCastException unused) {
                return C6844g.m29484e(Double.valueOf(Float.valueOf(this.f264271a.getFloat(str, 0.0f)).doubleValue()));
            }
        } catch (ClassCastException e14) {
            f264269c.m238308b("Key %s from sharedPreferences has type other than double: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: d */
    public final Context m206560d() {
        try {
            FirebaseApp.m53247m();
            return FirebaseApp.m53247m().m53256k();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public C6844g<Long> m206561f(String str) {
        if (str == null) {
            f264269c.m238307a("Key is null when getting long value on device cache.");
            return C6844g.m29482a();
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return C6844g.m29482a();
            }
        }
        if (!this.f264271a.contains(str)) {
            return C6844g.m29482a();
        }
        try {
            return C6844g.m29484e(Long.valueOf(this.f264271a.getLong(str, 0L)));
        } catch (ClassCastException e14) {
            f264269c.m238308b("Key %s from sharedPreferences has type other than long: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: g */
    public C6844g<String> m206562g(String str) {
        if (str == null) {
            f264269c.m238307a("Key is null when getting String value on device cache.");
            return C6844g.m29482a();
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return C6844g.m29482a();
            }
        }
        if (!this.f264271a.contains(str)) {
            return C6844g.m29482a();
        }
        try {
            return C6844g.m29484e(this.f264271a.getString(str, ""));
        } catch (ClassCastException e14) {
            f264269c.m238308b("Key %s from sharedPreferences has type other than String: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: h */
    public synchronized void m206563h(final Context context) {
        if (this.f264271a == null && context != null) {
            this.f264272b.execute(new Runnable() { // from class: ro3.w
                @Override // java.lang.Runnable
                public final void run() {
                    C65805x.m206556a(this.f264267d, context);
                }
            });
        }
    }

    /* renamed from: i */
    public boolean m206564i(String str, double d14) {
        if (str == null) {
            f264269c.m238307a("Key is null when setting double value on device cache.");
            return false;
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return false;
            }
        }
        this.f264271a.edit().putLong(str, Double.doubleToRawLongBits(d14)).apply();
        return true;
    }

    /* renamed from: j */
    public boolean m206565j(String str, long j14) {
        if (str == null) {
            f264269c.m238307a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return false;
            }
        }
        this.f264271a.edit().putLong(str, j14).apply();
        return true;
    }

    /* renamed from: k */
    public boolean m206566k(String str, String str2) {
        if (str == null) {
            f264269c.m238307a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f264271a.edit().remove(str).apply();
            return true;
        }
        this.f264271a.edit().putString(str, str2).apply();
        return true;
    }

    /* renamed from: l */
    public boolean m206567l(String str, boolean z14) {
        if (str == null) {
            f264269c.m238307a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f264271a == null) {
            m206563h(m206560d());
            if (this.f264271a == null) {
                return false;
            }
        }
        this.f264271a.edit().putBoolean(str, z14).apply();
        return true;
    }
}
