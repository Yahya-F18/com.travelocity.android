package io.branch.referral;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import androidx.annotation.NonNull;
import as3.C5380a;
import as3.C5382c;
import bs3.InstallReferrerResult;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import ds3.C23112e;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* compiled from: SystemObserver.java */
/* renamed from: io.branch.referral.m0 */
/* loaded from: classes11.dex */
public abstract class AbstractC35143m0 {

    /* renamed from: a */
    public String f133831a = null;

    /* renamed from: b */
    public int f133832b = 0;

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$a */
    public class a implements Continuation<AdvertisingIdClient.Info> {

        /* renamed from: d */
        public final /* synthetic */ e f133833d;

        public a(e eVar) {
            this.f133833d = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj != null) {
                try {
                    try {
                        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
                        boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                        String id4 = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                        AbstractC35143m0.this.m105156J(zIsLimitAdTrackingEnabled ? 1 : 0);
                        AbstractC35143m0.this.m105155I(id4);
                    } catch (Exception e14) {
                        C35134i.m105068b("Error in continuation: " + e14);
                        e eVar = this.f133833d;
                        if (eVar != null) {
                            eVar.mo104958a();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th4) {
                    e eVar2 = this.f133833d;
                    if (eVar2 != null) {
                        eVar2.mo104958a();
                    }
                    throw th4;
                }
            }
            e eVar3 = this.f133833d;
            if (eVar3 != null) {
                eVar3.mo104958a();
            }
        }
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$b */
    public class b implements Continuation<AdvertisingIdClient.Info> {

        /* renamed from: d */
        public final /* synthetic */ e f133835d;

        public b(e eVar) {
            this.f133835d = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            if (obj != null) {
                try {
                    try {
                        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
                        boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                        String id4 = !zIsLimitAdTrackingEnabled ? info.getId() : null;
                        AbstractC35143m0.this.m105156J(zIsLimitAdTrackingEnabled ? 1 : 0);
                        AbstractC35143m0.this.m105155I(id4);
                    } catch (Exception e14) {
                        C35134i.m105068b("Error in continuation: " + e14);
                        e eVar = this.f133835d;
                        if (eVar != null) {
                            eVar.mo104958a();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th4) {
                    e eVar2 = this.f133835d;
                    if (eVar2 != null) {
                        eVar2.mo104958a();
                    }
                    throw th4;
                }
            }
            e eVar3 = this.f133835d;
            if (eVar3 != null) {
                eVar3.mo104958a();
            }
        }
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$c */
    public class c implements Continuation<Pair<? extends Integer, ? extends String>> {

        /* renamed from: d */
        public final /* synthetic */ e f133837d;

        public c(e eVar) {
            this.f133837d = eVar;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NonNull Object obj) {
            if (obj != null) {
                try {
                    try {
                        Pair pair = (Pair) obj;
                        AbstractC35143m0.this.m105156J(((Integer) pair.m122967a()).intValue());
                        if (((Integer) pair.m122967a()).intValue() == 0) {
                            AbstractC35143m0.this.m105155I((String) pair.m122968b());
                        } else {
                            AbstractC35143m0.this.m105155I((String) pair.m122968b());
                        }
                    } catch (Exception e14) {
                        C35134i.m105068b("Error in continuation: " + e14);
                        e eVar = this.f133837d;
                        if (eVar != null) {
                            eVar.mo104958a();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th4) {
                    e eVar2 = this.f133837d;
                    if (eVar2 != null) {
                        eVar2.mo104958a();
                    }
                    throw th4;
                }
            }
            e eVar3 = this.f133837d;
            if (eVar3 != null) {
                eVar3.mo104958a();
            }
        }
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$d */
    public class d implements Continuation<InstallReferrerResult> {

        /* renamed from: d */
        public final /* synthetic */ Context f133839d;

        public d(Context context) {
            this.f133839d = context;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NonNull Object obj) {
            if (obj != null) {
                InstallReferrerResult installReferrerResult = (InstallReferrerResult) obj;
                C35118a.m104774b(this.f133839d, installReferrerResult.getLatestRawReferrer(), installReferrerResult.getLatestClickTimestamp(), installReferrerResult.getLatestInstallTimestamp(), installReferrerResult.getAppStore(), Boolean.valueOf(installReferrerResult.getIsClickThrough()));
            }
        }
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$e */
    public interface e {
        /* renamed from: a */
        void mo104958a();
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$f */
    public interface f {
        /* renamed from: a */
        void mo104957a();
    }

    /* compiled from: SystemObserver.java */
    /* renamed from: io.branch.referral.m0$g */
    public static class g {

        /* renamed from: a */
        public String f133841a;

        /* renamed from: b */
        public boolean f133842b;

        @SuppressLint({"HardwareIds"})
        public g(Context context, boolean z14) {
            this.f133842b = !z14;
            this.f133841a = "bnc_no_value";
            String string = (context == null || z14 || !TextUtils.isEmpty(C35163z.m105258d().m105264f().m105161e())) ? null : Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                if (z14) {
                    string = UUID.randomUUID().toString();
                } else {
                    String strM104809K = C35121b0.m104788z(context).m104809K();
                    if (TextUtils.isEmpty(strM104809K) || strM104809K.equals("bnc_no_value")) {
                        strM104809K = UUID.randomUUID().toString();
                        C35121b0.m104788z(context).m104800F0(strM104809K);
                    }
                    string = strM104809K;
                }
                this.f133842b = false;
            }
            this.f133841a = string;
        }

        /* renamed from: a */
        public String m105163a() {
            return this.f133841a;
        }

        /* renamed from: b */
        public boolean m105164b() {
            return this.f133842b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            g gVar = (g) obj;
            return this.f133841a.equals(gVar.f133841a) && this.f133842b == gVar.f133842b;
        }

        public int hashCode() {
            int i14 = ((this.f133842b ? 1 : 0) + 1) * 31;
            String str = this.f133841a;
            return i14 + (str == null ? 0 : str.hashCode());
        }
    }

    /* renamed from: A */
    public static g m105127A(Context context, boolean z14) {
        return new g(context, z14);
    }

    /* renamed from: B */
    public static boolean m105128B(Context context) {
        return "wifi".equalsIgnoreCase(m105139k(context));
    }

    /* renamed from: C */
    public static boolean m105129C() {
        return m105150w().equalsIgnoreCase("amazon");
    }

    /* renamed from: D */
    public static boolean m105130D(@NonNull Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            int i14 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
            Object objInvoke = GoogleApiAvailability.class.getDeclaredMethod("isGooglePlayServicesAvailable", Context.class).invoke(GoogleApiAvailability.class.getDeclaredMethod("getInstance", null).invoke(null, null), context);
            if (objInvoke instanceof Integer) {
                if (((Integer) objInvoke).intValue() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: E */
    public static boolean m105131E() {
        return m105150w().equalsIgnoreCase("huawei");
    }

    /* renamed from: F */
    public static boolean m105132F(@NonNull Context context) {
        return m105131E() && !m105130D(context);
    }

    /* renamed from: G */
    public static boolean m105133G(Context context) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()) == null) {
                    return false;
                }
                return !packageManager.queryIntentActivities(r3, 65536).isEmpty();
            } catch (Exception e14) {
                C35134i.m105068b("Caught Exception, error obtaining PackageInfo " + e14.getMessage());
            }
        }
        return false;
    }

    /* renamed from: f */
    public static int m105134f() {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: g */
    public static String m105135g(Context context) {
        String strM104838h = C35121b0.m104788z(context).m104838h();
        if (!TextUtils.isEmpty(strM104838h) && !strM104838h.equals("bnc_no_value")) {
            return strM104838h;
        }
        String string = UUID.randomUUID().toString();
        C35121b0.m104788z(context).m104843j0(string);
        return string;
    }

    /* renamed from: h */
    public static String m105136h(Context context) {
        String str;
        if (context != null) {
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e14) {
                C35134i.m105068b("Caught Exception, error obtaining AppVersion " + e14.getMessage());
            }
        } else {
            str = "";
        }
        return TextUtils.isEmpty(str) ? "bnc_no_value" : str;
    }

    /* renamed from: i */
    public static String m105137i() {
        return System.getProperty("os.arch");
    }

    /* renamed from: j */
    public static String m105138j(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(ULScreensKt.PHONE);
        if (telephonyManager == null) {
            return null;
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (TextUtils.isEmpty(networkOperatorName)) {
            return null;
        }
        return networkOperatorName;
    }

    /* renamed from: k */
    public static String m105139k(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        return activeNetworkInfo.getType() == 1 ? "wifi" : "mobile";
    }

    /* renamed from: l */
    public static String m105140l() {
        return Build.DISPLAY;
    }

    /* renamed from: m */
    public static long m105141m(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception, error obtaining FirstInstallTime " + e14.getMessage());
            return 0L;
        }
    }

    /* renamed from: n */
    public static String m105142n() {
        return Locale.getDefault().getCountry();
    }

    /* renamed from: o */
    public static String m105143o() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: q */
    public static long m105144q(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception, error obtaining LastUpdateTime " + e14.getMessage());
            return 0L;
        }
    }

    /* renamed from: r */
    public static String m105145r() {
        String str = "";
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                Iterator it4 = Collections.list(((NetworkInterface) it.next()).getInetAddresses()).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        InetAddress inetAddress = (InetAddress) it4.next();
                        if (!inetAddress.isLoopbackAddress()) {
                            String hostAddress = inetAddress.getHostAddress();
                            if (hostAddress.indexOf(58) < 0) {
                                str = hostAddress;
                                break;
                            }
                        }
                    }
                }
            }
            return str;
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception " + e14.getMessage());
            return str;
        }
    }

    /* renamed from: s */
    public static String m105146s() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }

    /* renamed from: t */
    public static String m105147t(Context context) {
        return m105129C() ? context == null ? m105151x().contains("AFT") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE" : context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") ? "AMAZON_FIRE_TV" : "AMAZON_FIRE" : "Android";
    }

    /* renamed from: u */
    public static String m105148u() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: v */
    public static String m105149v(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception, error obtaining PackageName " + e14.getMessage());
            return "";
        }
    }

    /* renamed from: w */
    public static String m105150w() {
        return Build.MANUFACTURER;
    }

    /* renamed from: x */
    public static String m105151x() {
        return Build.MODEL;
    }

    /* renamed from: y */
    public static DisplayMetrics m105152y(Context context) {
        DisplayManager displayManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = null;
        if (context != null && (displayManager = (DisplayManager) context.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY)) != null) {
            display = displayManager.getDisplay(0);
        }
        if (display != null) {
            display.getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    /* renamed from: z */
    public static String m105153z(Context context) {
        UiModeManager uiModeManager;
        if (context != null) {
            try {
                uiModeManager = (UiModeManager) context.getSystemService("uimode");
            } catch (Exception e14) {
                C35134i.m105068b("Caught Exception " + e14.getMessage());
            }
        } else {
            uiModeManager = null;
        }
        if (uiModeManager != null) {
            switch (uiModeManager.getCurrentModeType()) {
                case 1:
                    return "UI_MODE_TYPE_NORMAL";
                case 2:
                    return "UI_MODE_TYPE_DESK";
                case 3:
                    return "UI_MODE_TYPE_CAR";
                case 4:
                    return "UI_MODE_TYPE_TELEVISION";
                case 5:
                    return "UI_MODE_TYPE_APPLIANCE";
                case 6:
                    return "UI_MODE_TYPE_WATCH";
            }
        }
        return "UI_MODE_TYPE_UNDEFINED";
    }

    /* renamed from: H */
    public final void m105154H(Context context, e eVar) {
        C35134i.m105076l("setFireAdId");
        C5380a.m25057a(context, new c(eVar));
    }

    /* renamed from: I */
    public void m105155I(String str) {
        this.f133831a = str;
    }

    /* renamed from: J */
    public void m105156J(int i14) {
        this.f133832b = i14;
    }

    /* renamed from: a */
    public void m105157a(Context context, e eVar) {
        if (m105129C()) {
            m105154H(context, eVar);
        } else if (m105132F(context)) {
            m105159c(context, eVar);
        } else {
            m105158b(context, eVar);
        }
    }

    /* renamed from: b */
    public final void m105158b(Context context, e eVar) {
        if (C23112e.m67671a("com.google.android.gms.ads.identifier.AdvertisingIdClient")) {
            C5380a.m25058b(context, new b(eVar));
            return;
        }
        if (eVar != null) {
            eVar.mo104958a();
        }
        C35134i.m105076l("Play Store advertising service not found. If not expected, import com.google.android.gms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    /* renamed from: c */
    public final void m105159c(Context context, e eVar) {
        if (C23112e.m67671a("com.huawei.hms.ads.identifier.AdvertisingIdClient")) {
            C5380a.m25059c(context, new a(eVar));
            return;
        }
        if (eVar != null) {
            eVar.mo104958a();
        }
        C35134i.m105076l("Huawei advertising service not found. If not expected, import com.huawei.hms.ads.identifier.AdvertisingIdClient into your gradle dependencies");
    }

    /* renamed from: d */
    public void m105160d(Context context, f fVar) {
        try {
            try {
                C5382c.m25064b(context, new d(context));
                if (fVar != null) {
                    fVar.mo104957a();
                }
            } catch (Exception e14) {
                C35134i.m105068b("Caught Exception " + e14.getMessage());
                if (fVar != null) {
                    fVar.mo104957a();
                }
            }
        } catch (Throwable th4) {
            if (fVar != null) {
                fVar.mo104957a();
            }
            throw th4;
        }
    }

    /* renamed from: e */
    public String m105161e() {
        return this.f133831a;
    }

    /* renamed from: p */
    public int m105162p() {
        return this.f133832b;
    }
}
