package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.C19323a;
import en3.InterfaceC25292a;
import java.util.concurrent.ExecutionException;
import mk3.AbstractC52411d;
import mk3.AbstractC52414g;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52417j;
import no3.C55787a;
import no3.C55788b;

/* compiled from: MessagingAnalytics.java */
/* renamed from: com.google.firebase.messaging.i0 */
/* loaded from: classes10.dex */
public class C19363i0 {
    /* renamed from: A */
    public static void m53501A(String str, Bundle bundle) {
        try {
            FirebaseApp.m53247m();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String strM53509d = m53509d(bundle);
            if (strM53509d != null) {
                bundle2.putString("_nmid", strM53509d);
            }
            String strM53510e = m53510e(bundle);
            if (strM53510e != null) {
                bundle2.putString("_nmn", strM53510e);
            }
            String strM53514i = m53514i(bundle);
            if (!TextUtils.isEmpty(strM53514i)) {
                bundle2.putString(PillElement.JSON_PROPERTY_LABEL, strM53514i);
            }
            String strM53512g = m53512g(bundle);
            if (!TextUtils.isEmpty(strM53512g)) {
                bundle2.putString("message_channel", strM53512g);
            }
            String strM53523r = m53523r(bundle);
            if (strM53523r != null) {
                bundle2.putString("_nt", strM53523r);
            }
            String strM53517l = m53517l(bundle);
            if (strM53517l != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(strM53517l));
                } catch (NumberFormatException e14) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e14);
                }
            }
            String strM53525t = m53525t(bundle);
            if (strM53525t != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strM53525t));
                } catch (NumberFormatException e15) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e15);
                }
            }
            String strM53519n = m53519n(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strM53519n);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            InterfaceC25292a interfaceC25292a = (InterfaceC25292a) FirebaseApp.m53247m().m53255j(InterfaceC25292a.class);
            if (interfaceC25292a != null) {
                interfaceC25292a.mo75059a(AppMeasurement.FCM_ORIGIN, str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* renamed from: B */
    public static void m53502B(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                return;
            }
            return;
        }
        InterfaceC25292a interfaceC25292a = (InterfaceC25292a) FirebaseApp.m53247m().m53255j(InterfaceC25292a.class);
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
        }
        if (interfaceC25292a == null) {
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
            return;
        }
        String string = bundle.getString("google.c.a.c_id");
        interfaceC25292a.mo75060b(AppMeasurement.FCM_ORIGIN, "_ln", string);
        Bundle bundle2 = new Bundle();
        bundle2.putString("source", "Firebase");
        bundle2.putString("medium", "notification");
        bundle2.putString("campaign", string);
        interfaceC25292a.mo75059a(AppMeasurement.FCM_ORIGIN, "_cmp", bundle2);
    }

    /* renamed from: C */
    public static boolean m53503C(Intent intent) {
        if (intent == null || m53526u(intent)) {
            return false;
        }
        return m53506a();
    }

    /* renamed from: D */
    public static boolean m53504D(Intent intent) {
        if (intent == null || m53526u(intent)) {
            return false;
        }
        return m53505E(intent.getExtras());
    }

    /* renamed from: E */
    public static boolean m53505E(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    /* renamed from: a */
    public static boolean m53506a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            FirebaseApp.m53247m();
            Context contextM53256k = FirebaseApp.m53247m().m53256k();
            SharedPreferences sharedPreferences = contextM53256k.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = contextM53256k.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextM53256k.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* renamed from: b */
    public static C55787a m53507b(C55787a.b bVar, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        C55787a.a aVarM174048j = C55787a.m174023p().m174052n(m53524s(extras)).m174043e(bVar).m174044f(m53511f(extras)).m174047i(m53520o()).m174050l(C55787a.d.ANDROID).m174046h(m53518m(extras)).m174048j(m53516k(extras));
        String strM53513h = m53513h(extras);
        if (strM53513h != null) {
            aVarM174048j.m174045g(strM53513h);
        }
        String strM53523r = m53523r(extras);
        if (strM53523r != null) {
            aVarM174048j.m174051m(strM53523r);
        }
        String strM53508c = m53508c(extras);
        if (strM53508c != null) {
            aVarM174048j.m174041c(strM53508c);
        }
        String strM53514i = m53514i(extras);
        if (strM53514i != null) {
            aVarM174048j.m174040b(strM53514i);
        }
        String strM53510e = m53510e(extras);
        if (strM53510e != null) {
            aVarM174048j.m174042d(strM53510e);
        }
        long jM53522q = m53522q(extras);
        if (jM53522q > 0) {
            aVarM174048j.m174049k(jM53522q);
        }
        return aVarM174048j.m174039a();
    }

    /* renamed from: c */
    public static String m53508c(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    /* renamed from: d */
    public static String m53509d(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    /* renamed from: e */
    public static String m53510e(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    @NonNull
    /* renamed from: f */
    public static String m53511f(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) Tasks.await(C19323a.m53321q(FirebaseApp.m53247m()).getId());
        } catch (InterruptedException | ExecutionException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: g */
    public static String m53512g(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    /* renamed from: h */
    public static String m53513h(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    /* renamed from: i */
    public static String m53514i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    @NonNull
    /* renamed from: j */
    public static int m53515j(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    /* renamed from: k */
    public static int m53516k(Bundle bundle) {
        int iM53521p = m53521p(bundle);
        if (iM53521p == 2) {
            return 5;
        }
        return iM53521p == 1 ? 10 : 0;
    }

    /* renamed from: l */
    public static String m53517l(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    @NonNull
    /* renamed from: m */
    public static C55787a.c m53518m(Bundle bundle) {
        return (bundle == null || !C19367k0.m53542t(bundle)) ? C55787a.c.DATA_MESSAGE : C55787a.c.DISPLAY_NOTIFICATION;
    }

    @NonNull
    /* renamed from: n */
    public static String m53519n(Bundle bundle) {
        return (bundle == null || !C19367k0.m53542t(bundle)) ? "data" : LayoutGridElement.JSON_PROPERTY_DISPLAY;
    }

    @NonNull
    /* renamed from: o */
    public static String m53520o() {
        return FirebaseApp.m53247m().m53256k().getPackageName();
    }

    @NonNull
    /* renamed from: p */
    public static int m53521p(Bundle bundle) {
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return m53515j(string);
    }

    /* renamed from: q */
    public static long m53522q(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException e14) {
                Log.w("FirebaseMessaging", "error parsing project number", e14);
            }
        }
        FirebaseApp firebaseAppM53247m = FirebaseApp.m53247m();
        String strM53352d = firebaseAppM53247m.m53258o().m53352d();
        if (strM53352d != null) {
            try {
                return Long.parseLong(strM53352d);
            } catch (NumberFormatException e15) {
                Log.w("FirebaseMessaging", "error parsing sender ID", e15);
            }
        }
        String strM53351c = firebaseAppM53247m.m53258o().m53351c();
        if (strM53351c.startsWith("1:")) {
            String[] strArrSplit = strM53351c.split(":");
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e16) {
                Log.w("FirebaseMessaging", "error parsing app ID", e16);
            }
        } else {
            try {
                return Long.parseLong(strM53351c);
            } catch (NumberFormatException e17) {
                Log.w("FirebaseMessaging", "error parsing app ID", e17);
            }
        }
        return 0L;
    }

    /* renamed from: r */
    public static String m53523r(Bundle bundle) {
        String string = bundle.getString(UrlParamsAndKeys.originKey);
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    @NonNull
    /* renamed from: s */
    public static int m53524s(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    /* renamed from: t */
    public static String m53525t(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    /* renamed from: u */
    public static boolean m53526u(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    /* renamed from: v */
    public static void m53527v(Intent intent) {
        m53501A("_nd", intent.getExtras());
    }

    /* renamed from: w */
    public static void m53528w(Intent intent) {
        m53501A("_nf", intent.getExtras());
    }

    /* renamed from: x */
    public static void m53529x(Bundle bundle) {
        m53502B(bundle);
        m53501A("_no", bundle);
    }

    /* renamed from: y */
    public static void m53530y(Intent intent) {
        if (m53504D(intent)) {
            m53501A("_nr", intent.getExtras());
        }
        if (m53503C(intent)) {
            m53531z(C55787a.b.MESSAGE_DELIVERED, intent, FirebaseMessaging.m53370v());
        }
    }

    /* renamed from: z */
    public static void m53531z(C55787a.b bVar, Intent intent, InterfaceC52417j interfaceC52417j) {
        if (interfaceC52417j == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        C55787a c55787aM53507b = m53507b(bVar, intent);
        if (c55787aM53507b == null) {
            return;
        }
        try {
            interfaceC52417j.mo164866a("FCM_CLIENT_EVENT_LOGGING", C55788b.class, C52410c.m164858b("proto"), new InterfaceC52415h() { // from class: com.google.firebase.messaging.h0
                @Override // mk3.InterfaceC52415h
                public final Object apply(Object obj) {
                    return ((C55788b) obj).m174058c();
                }
            }).mo164864a(AbstractC52411d.m164861g(C55788b.m174056b().m174060b(c55787aM53507b).m174059a(), AbstractC52414g.m164863b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException e14) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e14);
        }
    }
}
