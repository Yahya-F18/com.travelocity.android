package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.C3743m;
import com.expedia.cars.utils.CarConstants;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.maps.model.PinConfig;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import p005a3.C0149a;

/* compiled from: CommonNotificationBuilder.java */
/* renamed from: com.google.firebase.messaging.c */
/* loaded from: classes10.dex */
public final class C19344c {

    /* renamed from: a */
    public static final AtomicInteger f63946a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* compiled from: CommonNotificationBuilder.java */
    /* renamed from: com.google.firebase.messaging.c$a */
    public static class a {

        /* renamed from: a */
        public final C3743m.e f63947a;

        /* renamed from: b */
        public final String f63948b;

        /* renamed from: c */
        public final int f63949c;

        public a(C3743m.e eVar, String str, int i14) {
            this.f63947a = eVar;
            this.f63948b = str;
            this.f63949c = i14;
        }
    }

    /* renamed from: a */
    public static PendingIntent m53436a(Context context, C19367k0 c19367k0, String str, PackageManager packageManager) {
        Intent intentM53441f = m53441f(str, c19367k0, packageManager);
        if (intentM53441f == null) {
            return null;
        }
        intentM53441f.addFlags(67108864);
        intentM53441f.putExtras(c19367k0.m53565y());
        if (m53452q(c19367k0)) {
            intentM53441f.putExtra("gcm.n.analytics_data", c19367k0.m53564x());
        }
        return PendingIntent.getActivity(context, m53442g(), intentM53441f, m53447l(1073741824));
    }

    /* renamed from: b */
    public static PendingIntent m53437b(Context context, Context context2, C19367k0 c19367k0) {
        if (m53452q(c19367k0)) {
            return m53438c(context, context2, new Intent(CloudMessagingReceiver.IntentActionKeys.NOTIFICATION_DISMISS).putExtras(c19367k0.m53564x()));
        }
        return null;
    }

    /* renamed from: c */
    public static PendingIntent m53438c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, m53442g(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra(CloudMessagingReceiver.IntentKeys.WRAPPED_INTENT, intent), m53447l(1073741824));
    }

    /* renamed from: d */
    public static a m53439d(Context context, Context context2, C19367k0 c19367k0, String str, Bundle bundle) throws JSONException {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        C3743m.e eVar = new C3743m.e(context2, str);
        String strM53558n = c19367k0.m53558n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM53558n)) {
            eVar.m16325l(strM53558n);
        }
        String strM53558n2 = c19367k0.m53558n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM53558n2)) {
            eVar.m16324k(strM53558n2);
            eVar.m16310A(new C3743m.c().m16306h(strM53558n2));
        }
        eVar.m16338y(m53448m(packageManager, resources, packageName, c19367k0.m53560p("gcm.n.icon"), bundle));
        Uri uriM53449n = m53449n(packageName, c19367k0, resources);
        if (uriM53449n != null) {
            eVar.m16339z(uriM53449n);
        }
        eVar.m16323j(m53436a(context, c19367k0, packageName, packageManager));
        PendingIntent pendingIntentM53437b = m53437b(context, context2, c19367k0);
        if (pendingIntentM53437b != null) {
            eVar.m16327n(pendingIntentM53437b);
        }
        Integer numM53443h = m53443h(context2, c19367k0.m53560p("gcm.n.color"), bundle);
        if (numM53443h != null) {
            eVar.m16321h(numM53443h.intValue());
        }
        eVar.m16318e(!c19367k0.m53546a("gcm.n.sticky"));
        eVar.m16332s(c19367k0.m53546a("gcm.n.local_only"));
        String strM53560p = c19367k0.m53560p("gcm.n.ticker");
        if (strM53560p != null) {
            eVar.m16311B(strM53560p);
        }
        Integer numM53557m = c19367k0.m53557m();
        if (numM53557m != null) {
            eVar.m16335v(numM53557m.intValue());
        }
        Integer numM53562r = c19367k0.m53562r();
        if (numM53562r != null) {
            eVar.m16313D(numM53562r.intValue());
        }
        Integer numM53556l = c19367k0.m53556l();
        if (numM53556l != null) {
            eVar.m16333t(numM53556l.intValue());
        }
        Long lM53554j = c19367k0.m53554j("gcm.n.event_time");
        if (lM53554j != null) {
            eVar.m16336w(true);
            eVar.m16314E(lM53554j.longValue());
        }
        long[] jArrM53561q = c19367k0.m53561q();
        if (jArrM53561q != null) {
            eVar.m16312C(jArrM53561q);
        }
        int[] iArrM53549e = c19367k0.m53549e();
        if (iArrM53549e != null) {
            eVar.m16331r(iArrM53549e[0], iArrM53549e[1], iArrM53549e[2]);
        }
        eVar.m16326m(m53444i(c19367k0));
        return new a(eVar, m53450o(c19367k0), 0);
    }

    /* renamed from: e */
    public static a m53440e(Context context, C19367k0 c19367k0) throws PackageManager.NameNotFoundException {
        Bundle bundleM53445j = m53445j(context.getPackageManager(), context.getPackageName());
        return m53439d(context, context, c19367k0, m53446k(context, c19367k0.m53555k(), bundleM53445j), bundleM53445j);
    }

    /* renamed from: f */
    public static Intent m53441f(String str, C19367k0 c19367k0, PackageManager packageManager) {
        String strM53560p = c19367k0.m53560p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strM53560p)) {
            Intent intent = new Intent(strM53560p);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriM53550f = c19367k0.m53550f();
        if (uriM53550f != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriM53550f);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    /* renamed from: g */
    public static int m53442g() {
        return f63946a.incrementAndGet();
    }

    /* renamed from: h */
    public static Integer m53443h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i14 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i14 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(C0149a.getColor(context, i14));
        } catch (Resources.NotFoundException unused2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: i */
    public static int m53444i(C19367k0 c19367k0) {
        boolean zM53546a = c19367k0.m53546a("gcm.n.default_sound");
        ?? r04 = zM53546a;
        if (c19367k0.m53546a("gcm.n.default_vibrate_timings")) {
            r04 = (zM53546a ? 1 : 0) | 2;
        }
        return c19367k0.m53546a("gcm.n.default_light_settings") ? r04 | 4 : r04;
    }

    /* renamed from: j */
    public static Bundle m53445j(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (PackageManager.NameNotFoundException e14) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e14);
        }
        return Bundle.EMPTY;
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: k */
    public static String m53446k(Context context, String str, Bundle bundle) {
        String string;
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static int m53447l(int i14) {
        return i14 | 67108864;
    }

    /* renamed from: m */
    public static int m53448m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, CarConstants.KEY_DRAWABLE, str);
            if (identifier != 0 && m53451p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && m53451p(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i14 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i14 == 0 || !m53451p(resources, i14)) {
            try {
                i14 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e14) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e14);
            }
        }
        return (i14 == 0 || !m53451p(resources, i14)) ? android.R.drawable.sym_def_app_icon : i14;
    }

    /* renamed from: n */
    public static Uri m53449n(String str, C19367k0 c19367k0, Resources resources) {
        String strM53559o = c19367k0.m53559o();
        if (TextUtils.isEmpty(strM53559o)) {
            return null;
        }
        if ("default".equals(strM53559o) || resources.getIdentifier(strM53559o, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strM53559o);
    }

    /* renamed from: o */
    public static String m53450o(C19367k0 c19367k0) {
        String strM53560p = c19367k0.m53560p("gcm.n.tag");
        if (!TextUtils.isEmpty(strM53560p)) {
            return strM53560p;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: p */
    public static boolean m53451p(Resources resources, int i14) {
        return true;
    }

    /* renamed from: q */
    public static boolean m53452q(@NonNull C19367k0 c19367k0) {
        return c19367k0.m53546a("google.c.a.e");
    }
}
