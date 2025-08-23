package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.util.Calendar;
import p005a3.C0152d;

/* compiled from: TwilightManager.java */
/* renamed from: androidx.appcompat.app.x */
/* loaded from: classes.dex */
public class C1582x {

    /* renamed from: d */
    public static C1582x f7597d;

    /* renamed from: a */
    public final Context f7598a;

    /* renamed from: b */
    public final LocationManager f7599b;

    /* renamed from: c */
    public final a f7600c = new a();

    /* compiled from: TwilightManager.java */
    /* renamed from: androidx.appcompat.app.x$a */
    public static class a {

        /* renamed from: a */
        public boolean f7601a;

        /* renamed from: b */
        public long f7602b;
    }

    public C1582x(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f7598a = context;
        this.f7599b = locationManager;
    }

    /* renamed from: a */
    public static C1582x m5102a(@NonNull Context context) {
        if (f7597d == null) {
            Context applicationContext = context.getApplicationContext();
            f7597d = new C1582x(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f7597d;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public final Location m5103b() {
        Location locationM5104c = C0152d.m397b(this.f7598a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m5104c("network") : null;
        Location locationM5104c2 = C0152d.m397b(this.f7598a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m5104c("gps") : null;
        return (locationM5104c2 == null || locationM5104c == null) ? locationM5104c2 != null ? locationM5104c2 : locationM5104c : locationM5104c2.getTime() > locationM5104c.getTime() ? locationM5104c2 : locationM5104c;
    }

    /* renamed from: c */
    public final Location m5104c(String str) {
        try {
            if (this.f7599b.isProviderEnabled(str)) {
                return this.f7599b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e14) {
            Log.d("TwilightManager", "Failed to get last known location", e14);
            return null;
        }
    }

    /* renamed from: d */
    public boolean m5105d() {
        a aVar = this.f7600c;
        if (m5106e()) {
            return aVar.f7601a;
        }
        Location locationM5103b = m5103b();
        if (locationM5103b != null) {
            m5107f(locationM5103b);
            return aVar.f7601a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i14 = Calendar.getInstance().get(11);
        return i14 < 6 || i14 >= 22;
    }

    /* renamed from: e */
    public final boolean m5106e() {
        return this.f7600c.f7602b > System.currentTimeMillis();
    }

    /* renamed from: f */
    public final void m5107f(@NonNull Location location) {
        long j14;
        a aVar = this.f7600c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1581w c1581wM5100b = C1581w.m5100b();
        c1581wM5100b.m5101a(jCurrentTimeMillis - NetworkManager.MAX_SERVER_RETRY, location.getLatitude(), location.getLongitude());
        c1581wM5100b.m5101a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z14 = c1581wM5100b.f7596c == 1;
        long j15 = c1581wM5100b.f7595b;
        long j16 = c1581wM5100b.f7594a;
        c1581wM5100b.m5101a(jCurrentTimeMillis + NetworkManager.MAX_SERVER_RETRY, location.getLatitude(), location.getLongitude());
        long j17 = c1581wM5100b.f7595b;
        if (j15 == -1 || j16 == -1) {
            j14 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j16) {
                j15 = j17;
            } else if (jCurrentTimeMillis > j15) {
                j15 = j16;
            }
            j14 = j15 + 60000;
        }
        aVar.f7601a = z14;
        aVar.f7602b = j14;
    }
}
