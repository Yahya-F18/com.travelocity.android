package bi3;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import bi3.C6617m;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import gi3.C30160g;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57548a;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: CodelessManager.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010+¨\u0006-"}, m122960d2 = {"Lbi3/e;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "l", "(Landroid/app/Activity;)V", "k", "j", PhoneLaunchActivity.TAG, "e", "", "g", "()Ljava/lang/String;", "", "h", "()Z", "appIndexingEnabled", "n", "(Z)V", "applicationId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "i", "Lbi3/m;", "b", "Lbi3/m;", "viewIndexingTrigger", "Landroid/hardware/SensorManager;", "Landroid/hardware/SensorManager;", "sensorManager", "Lbi3/l;", "d", "Lbi3/l;", "viewIndexer", "Ljava/lang/String;", "deviceSessionID", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCodelessEnabled", "isAppIndexingEnabled", "Z", "isCheckingSession", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: bi3.e */
/* loaded from: classes7.dex */
public final class C6609e {

    /* renamed from: c, reason: from kotlin metadata */
    public static SensorManager sensorManager;

    /* renamed from: d, reason: from kotlin metadata */
    public static C6616l viewIndexer;

    /* renamed from: e, reason: from kotlin metadata */
    public static String deviceSessionID;

    /* renamed from: h, reason: from kotlin metadata */
    public static volatile boolean isCheckingSession;

    /* renamed from: a */
    @NotNull
    public static final C6609e f34727a = new C6609e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C6617m viewIndexingTrigger = new C6617m();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean isCodelessEnabled = new AtomicBoolean(true);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean isAppIndexingEnabled = new AtomicBoolean(false);

    /* renamed from: d */
    public static final void m28702d(String str) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            C57548a c57548aM179775e = C57548a.INSTANCE.m179775e(C18749v.m49442l());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((c57548aM179775e == null ? null : c57548aM179775e.m179767h()) != null) {
                jSONArray.put(c57548aM179775e.m179767h());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(C30160g.m90014f() ? "1" : "0");
            Locale localeM179958y = C57569k0.m179958y();
            jSONArray.put(localeM179958y.getLanguage() + '_' + ((Object) localeM179958y.getCountry()));
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", m28705g());
            bundle.putString("extinfo", string);
            GraphRequest.Companion companion = GraphRequest.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            boolean z14 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
            JSONObject graphObject = companion.m48756B(null, str3, bundle, null).m48725k().getGraphObject();
            AtomicBoolean atomicBoolean = isAppIndexingEnabled;
            if (graphObject == null || !graphObject.optBoolean("is_app_indexing_enabled", false)) {
                z14 = false;
            }
            atomicBoolean.set(z14);
            if (atomicBoolean.get()) {
                C6616l c6616l = viewIndexer;
                if (c6616l != null) {
                    c6616l.m28748h();
                }
            } else {
                deviceSessionID = null;
            }
            isCheckingSession = false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m28703e() {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            isCodelessEnabled.set(false);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final void m28704f() {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            isCodelessEnabled.set(true);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: g */
    public static final String m28705g() {
        if (C72602a.m228783d(C6609e.class)) {
            return null;
        }
        try {
            if (deviceSessionID == null) {
                deviceSessionID = UUID.randomUUID().toString();
            }
            String str = deviceSessionID;
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: h */
    public static final boolean m28706h() {
        if (C72602a.m228783d(C6609e.class)) {
            return false;
        }
        try {
            return isAppIndexingEnabled.get();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: j */
    public static final void m28707j(@NotNull Activity activity) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C6611g.INSTANCE.m28724a().m28720f(activity);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    /* renamed from: k */
    public static final void m28708k(@NotNull Activity activity) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (isCodelessEnabled.get()) {
                C6611g.INSTANCE.m28724a().m28722h(activity);
                C6616l c6616l = viewIndexer;
                if (c6616l != null) {
                    c6616l.m28750l();
                }
                SensorManager sensorManager2 = sensorManager;
                if (sensorManager2 == null) {
                    return;
                }
                sensorManager2.unregisterListener(viewIndexingTrigger);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    /* renamed from: l */
    public static final void m28709l(@NotNull Activity activity) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (isCodelessEnabled.get()) {
                C6611g.INSTANCE.m28724a().m28719e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strM49443m = C18749v.m49443m();
                final C57578p c57578pM180037f = C57583t.m180037f(strM49443m);
                if (Intrinsics.m123810e(c57578pM180037f == null ? null : Boolean.valueOf(c57578pM180037f.getCodelessEventsEnabled()), Boolean.TRUE) || f34727a.m28713i()) {
                    SensorManager sensorManager2 = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager2 == null) {
                        return;
                    }
                    sensorManager = sensorManager2;
                    Sensor defaultSensor = sensorManager2.getDefaultSensor(1);
                    C6616l c6616l = new C6616l(activity);
                    viewIndexer = c6616l;
                    C6617m c6617m = viewIndexingTrigger;
                    c6617m.m28755a(new C6617m.b() { // from class: bi3.c
                        @Override // bi3.C6617m.b
                        /* renamed from: a */
                        public final void mo28699a() {
                            C6609e.m28710m(c57578pM180037f, strM49443m);
                        }
                    });
                    sensorManager2.registerListener(c6617m, defaultSensor, 2);
                    if (c57578pM180037f != null && c57578pM180037f.getCodelessEventsEnabled()) {
                        c6616l.m28748h();
                    }
                }
                C6609e c6609e = f34727a;
                if (!c6609e.m28713i() || isAppIndexingEnabled.get()) {
                    return;
                }
                c6609e.m28712c(strM49443m);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    /* renamed from: m */
    public static final void m28710m(C57578p c57578p, String appId) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(appId, "$appId");
            boolean z14 = c57578p != null && c57578p.getCodelessEventsEnabled();
            boolean zM49449s = C18749v.m49449s();
            if (z14 && zM49449s) {
                f34727a.m28712c(appId);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    @JvmStatic
    /* renamed from: n */
    public static final void m28711n(boolean appIndexingEnabled) {
        if (C72602a.m228783d(C6609e.class)) {
            return;
        }
        try {
            isAppIndexingEnabled.set(appIndexingEnabled);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6609e.class);
        }
    }

    /* renamed from: c */
    public final void m28712c(final String applicationId) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (isCheckingSession) {
                return;
            }
            isCheckingSession = true;
            C18749v.m49450t().execute(new Runnable() { // from class: bi3.d
                @Override // java.lang.Runnable
                public final void run() {
                    C6609e.m28702d(applicationId);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: i */
    public final boolean m28713i() {
        C72602a.m228783d(this);
        return false;
    }
}
