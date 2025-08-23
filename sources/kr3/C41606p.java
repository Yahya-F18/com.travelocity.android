package kr3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: DeviceManagerImpl.java */
/* renamed from: kr3.p */
/* loaded from: classes11.dex */
public final class C41606p implements InterfaceC41605o {

    /* renamed from: e */
    public static InterfaceC41605o f165387e;

    /* renamed from: a */
    public final Context f165388a;

    /* renamed from: b */
    public final C41612v f165389b;

    /* renamed from: c */
    public InterfaceC41611u<Long> f165390c = new a();

    /* renamed from: d */
    public InterfaceC41611u<Date> f165391d = new b();

    /* compiled from: DeviceManagerImpl.java */
    /* renamed from: kr3.p$a */
    public class a implements InterfaceC41611u<Long> {
        public a() {
        }

        @Override // kr3.InterfaceC41611u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long get() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* compiled from: DeviceManagerImpl.java */
    /* renamed from: kr3.p$b */
    public class b implements InterfaceC41611u<Date> {
        public b() {
        }

        @Override // kr3.InterfaceC41611u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Date get() {
            return new Date();
        }
    }

    public C41606p(Context context, C41612v c41612v) {
        this.f165388a = context;
        this.f165389b = c41612v;
    }

    /* renamed from: g */
    public static InterfaceC41605o m131150g(Context context) {
        if (f165387e == null) {
            f165387e = new C41606p(context, new C41612v(context));
        }
        return f165387e;
    }

    @Override // kr3.InterfaceC41605o
    /* renamed from: a */
    public Map<String, String> mo131147a() {
        HashMap map = new HashMap();
        map.put(C20314k.a.f69533e, Calendar.getInstance().getTimeZone().getID());
        map.put("os", "android");
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("device", String.format("%s %s", Build.MANUFACTURER, Build.MODEL));
        map.put("screen", m131158l());
        map.put("source", "button-merchant");
        Locale locale = Locale.getDefault();
        map.put("country", locale.getCountry());
        map.put("language", locale.getLanguage());
        return map;
    }

    @Override // kr3.InterfaceC41605o
    /* renamed from: b */
    public String mo131148b() {
        return this.f165389b.m131182b();
    }

    @Override // kr3.InterfaceC41605o
    /* renamed from: c */
    public boolean mo131149c() {
        PackageInfo packageInfoM131155i = m131155i();
        return packageInfoM131155i != null && packageInfoM131155i.firstInstallTime + TimeUnit.HOURS.toMillis(12L) < this.f165390c.get().longValue();
    }

    /* renamed from: d */
    public final String m131151d() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: e */
    public final String m131152e() {
        return Build.MANUFACTURER;
    }

    /* renamed from: f */
    public final String m131153f() {
        return Build.MODEL;
    }

    @Override // kr3.InterfaceC41605o
    public String getUserAgent() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("com.usebutton.merchant/");
        sb4.append(m131160n());
        sb4.append('+');
        sb4.append(m131159m());
        sb4.append(' ');
        sb4.append("(Android ");
        sb4.append(m131151d());
        sb4.append("; ");
        sb4.append(m131152e());
        sb4.append(' ');
        sb4.append(m131153f());
        sb4.append("; ");
        sb4.append(m131156j());
        sb4.append('/');
        sb4.append(m131162p());
        sb4.append('+');
        sb4.append(m131161o());
        sb4.append("; ");
        sb4.append(String.format(Locale.US, "Scale/%.1f; ", Float.valueOf(m131157k())));
        Locale localeM131154h = m131154h();
        sb4.append(localeM131154h.getLanguage());
        sb4.append('_');
        sb4.append(localeM131154h.getCountry().toLowerCase());
        sb4.append(')');
        return sb4.toString();
    }

    /* renamed from: h */
    public final Locale m131154h() {
        return Locale.getDefault();
    }

    /* renamed from: i */
    public final PackageInfo m131155i() {
        try {
            return this.f165388a.getPackageManager().getPackageInfo(this.f165388a.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public final String m131156j() {
        PackageInfo packageInfoM131155i = m131155i();
        if (packageInfoM131155i != null) {
            return packageInfoM131155i.packageName;
        }
        return null;
    }

    /* renamed from: k */
    public final float m131157k() {
        return this.f165388a.getResources().getDisplayMetrics().density;
    }

    /* renamed from: l */
    public String m131158l() {
        WindowManager windowManager = (WindowManager) this.f165388a.getSystemService("window");
        if (windowManager == null) {
            return "unknown";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return String.format(Locale.US, "%dx%d", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
    }

    /* renamed from: m */
    public final int m131159m() {
        return 1;
    }

    /* renamed from: n */
    public final String m131160n() {
        return "1.6.1";
    }

    /* renamed from: o */
    public final int m131161o() {
        PackageInfo packageInfoM131155i = m131155i();
        if (packageInfoM131155i != null) {
            return packageInfoM131155i.versionCode;
        }
        return -1;
    }

    /* renamed from: p */
    public final String m131162p() {
        PackageInfo packageInfoM131155i = m131155i();
        if (packageInfoM131155i != null) {
            return packageInfoM131155i.versionName;
        }
        return null;
    }
}
