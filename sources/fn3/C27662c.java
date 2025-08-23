package fn3;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjk;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjr;
import com.google.android.gms.measurement.internal.zzlx;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import en3.InterfaceC25292a;
import nm3.AbstractC55507l0;
import nm3.AbstractC55519p0;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: fn3.c */
/* loaded from: classes10.dex */
public final class C27662c {

    /* renamed from: a */
    public static final AbstractC55519p0<String> f101973a = AbstractC55519p0.m172975J("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* renamed from: b */
    public static final AbstractC55507l0<String> f101974b = AbstractC55507l0.m172893F("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c */
    public static final AbstractC55507l0<String> f101975c = AbstractC55507l0.m172891D("auto", "app", "am");

    /* renamed from: d */
    public static final AbstractC55507l0<String> f101976d = AbstractC55507l0.m172890C(NotificationMessage.NOTIF_KEY_REQUEST_ID, "_dbg");

    /* renamed from: e */
    public static final AbstractC55507l0<String> f101977e = new AbstractC55507l0.a().m172908i(zzjr.zza).m172908i(zzjr.zzb).m172910k();

    /* renamed from: f */
    public static final AbstractC55507l0<String> f101978f = AbstractC55507l0.m172890C("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: a */
    public static Bundle m82237a(InterfaceC25292a.c cVar) {
        Bundle bundle = new Bundle();
        String str = cVar.f91180a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = cVar.f91181b;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = cVar.f91182c;
        if (obj != null) {
            zzjk.zza(bundle, obj);
        }
        String str3 = cVar.f91183d;
        if (str3 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str3);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, cVar.f91184e);
        String str4 = cVar.f91185f;
        if (str4 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, str4);
        }
        Bundle bundle2 = cVar.f91186g;
        if (bundle2 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, bundle2);
        }
        String str5 = cVar.f91187h;
        if (str5 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, str5);
        }
        Bundle bundle3 = cVar.f91188i;
        if (bundle3 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, bundle3);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, cVar.f91189j);
        String str6 = cVar.f91190k;
        if (str6 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str6);
        }
        Bundle bundle4 = cVar.f91191l;
        if (bundle4 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle4);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, cVar.f91192m);
        bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, cVar.f91193n);
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, cVar.f91194o);
        return bundle;
    }

    /* renamed from: b */
    public static InterfaceC25292a.c m82238b(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        InterfaceC25292a.c cVar = new InterfaceC25292a.c();
        cVar.f91180a = (String) Preconditions.checkNotNull((String) zzjk.zza(bundle, "origin", String.class, null));
        cVar.f91181b = (String) Preconditions.checkNotNull((String) zzjk.zza(bundle, "name", String.class, null));
        cVar.f91182c = zzjk.zza(bundle, "value", Object.class, null);
        cVar.f91183d = (String) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        cVar.f91184e = ((Long) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L)).longValue();
        cVar.f91185f = (String) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        cVar.f91186g = (Bundle) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        cVar.f91187h = (String) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        cVar.f91188i = (Bundle) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        cVar.f91189j = ((Long) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L)).longValue();
        cVar.f91190k = (String) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        cVar.f91191l = (Bundle) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        cVar.f91193n = ((Boolean) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
        cVar.f91192m = ((Long) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.class, 0L)).longValue();
        cVar.f91194o = ((Long) zzjk.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.class, 0L)).longValue();
        return cVar;
    }

    /* renamed from: c */
    public static String m82239c(String str) {
        String strZza = zzjp.zza(str);
        return strZza != null ? strZza : str;
    }

    /* renamed from: d */
    public static void m82240d(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong(NotificationMessage.NOTIF_KEY_REQUEST_ID, 1L);
        }
    }

    /* renamed from: e */
    public static boolean m82241e(String str, Bundle bundle) {
        if (f101974b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        AbstractC55507l0<String> abstractC55507l0 = f101976d;
        int size = abstractC55507l0.size();
        int i14 = 0;
        while (i14 < size) {
            String str2 = abstractC55507l0.get(i14);
            i14++;
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m82242f(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(AppMeasurement.FIAM_ORIGIN);
        }
        if (f101977e.contains(str2)) {
            return false;
        }
        AbstractC55507l0<String> abstractC55507l0 = f101978f;
        int size = abstractC55507l0.size();
        int i14 = 0;
        while (i14 < size) {
            String str3 = abstractC55507l0.get(i14);
            i14++;
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m82243g(InterfaceC25292a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.f91180a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = cVar.f91182c;
        if ((obj != null && zzlx.zza(obj) == null) || !m82246j(str) || !m82242f(str, cVar.f91181b)) {
            return false;
        }
        String str2 = cVar.f91190k;
        if (str2 != null && (!m82241e(str2, cVar.f91191l) || !m82244h(str, cVar.f91190k, cVar.f91191l))) {
            return false;
        }
        String str3 = cVar.f91187h;
        if (str3 != null && (!m82241e(str3, cVar.f91188i) || !m82244h(str, cVar.f91187h, cVar.f91188i))) {
            return false;
        }
        String str4 = cVar.f91185f;
        if (str4 != null) {
            return m82241e(str4, cVar.f91186g) && m82244h(str, cVar.f91185f, cVar.f91186g);
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m82244h(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m82246j(str) || bundle == null) {
            return false;
        }
        AbstractC55507l0<String> abstractC55507l0 = f101976d;
        int size = abstractC55507l0.size();
        int i14 = 0;
        while (i14 < size) {
            String str3 = abstractC55507l0.get(i14);
            i14++;
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        str.getClass();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    /* renamed from: i */
    public static boolean m82245i(String str) {
        return !f101973a.contains(str);
    }

    /* renamed from: j */
    public static boolean m82246j(String str) {
        return !f101975c.contains(str);
    }
}
