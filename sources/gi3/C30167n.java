package gi3;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.expedia.cars.shared.CarResultsActivityKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.EnumC18603e0;
import com.qualtrics.digital.QualtricsSurveyExpression;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57549a0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import xi3.C83034a;
import yh3.C85456c0;
import yh3.C85472o;

/* compiled from: SessionLogger.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u001a*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001e¨\u0006 "}, m122960d2 = {"Lgi3/n;", "", "<init>", "()V", "", "activityName", "Lgi3/o;", "sourceApplicationInfo", "appId", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lgi3/o;Ljava/lang/String;Landroid/content/Context;)V", "Lgi3/m;", "sessionInfo", "e", "(Ljava/lang/String;Lgi3/m;Ljava/lang/String;)V", "", "timeBetweenSessions", "", "b", "(J)I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "", "[J", "INACTIVE_SECONDS_QUANTA", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.n */
/* loaded from: classes7.dex */
public final class C30167n {

    /* renamed from: a */
    @NotNull
    public static final C30167n f112700a = new C30167n();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C30167n.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final long[] INACTIVE_SECONDS_QUANTA = {300000, 900000, CarResultsActivityKt.INACTIVITY_TIME_MILLISECONDS, 3600000, 21600000, 43200000, NetworkManager.MAX_SERVER_RETRY, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, QualtricsSurveyExpression.TIME_BETWEEN_SURVEYS, 31536000000L};

    @JvmStatic
    /* renamed from: b */
    public static final int m90050b(long timeBetweenSessions) {
        if (C72602a.m228783d(C30167n.class)) {
            return 0;
        }
        int i14 = 0;
        while (true) {
            try {
                long[] jArr = INACTIVE_SECONDS_QUANTA;
                if (i14 >= jArr.length || jArr[i14] >= timeBetweenSessions) {
                    break;
                }
                i14++;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, C30167n.class);
                return 0;
            }
        }
        return i14;
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m90051c(@NotNull String activityName, C30168o sourceApplicationInfo, String appId, @NotNull Context context) {
        String string;
        if (C72602a.m228783d(C30167n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(context, "context");
            String str = "Unclassified";
            if (sourceApplicationInfo != null && (string = sourceApplicationInfo.toString()) != null) {
                str = string;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", str);
            bundle.putString("fb_mobile_pckg_fp", f112700a.m90053a(context));
            bundle.putString("fb_mobile_app_cert_hash", C83034a.m262161a(context));
            C85456c0.Companion companion = C85456c0.INSTANCE;
            C85456c0 c85456c0M268501a = companion.m268501a(activityName, appId, null);
            c85456c0M268501a.m268494d("fb_mobile_activate_app", bundle);
            if (companion.m268503c() != C85472o.b.EXPLICIT_ONLY) {
                c85456c0M268501a.m268491a();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C30167n.class);
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m90052e(@NotNull String activityName, C30166m sessionInfo, String appId) {
        long jLongValue;
        String string;
        if (C72602a.m228783d(C30167n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            if (sessionInfo == null) {
                return;
            }
            Long lM90036b = sessionInfo.m90036b();
            long jLongValue2 = 0;
            if (lM90036b == null) {
                Long sessionLastEventTime = sessionInfo.getSessionLastEventTime();
                jLongValue = 0 - (sessionLastEventTime == null ? 0L : sessionLastEventTime.longValue());
            } else {
                jLongValue = lM90036b.longValue();
            }
            if (jLongValue < 0) {
                f112700a.m90054d();
                jLongValue = 0;
            }
            long jM90040f = sessionInfo.m90040f();
            if (jM90040f < 0) {
                f112700a.m90054d();
                jM90040f = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", sessionInfo.getInterruptionCount());
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(m90050b(jLongValue))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str);
            C30168o sourceApplicationInfo = sessionInfo.getSourceApplicationInfo();
            String str2 = "Unclassified";
            if (sourceApplicationInfo != null && (string = sourceApplicationInfo.toString()) != null) {
                str2 = string;
            }
            bundle.putString("fb_mobile_launch_source", str2);
            Long sessionLastEventTime2 = sessionInfo.getSessionLastEventTime();
            if (sessionLastEventTime2 != null) {
                jLongValue2 = sessionLastEventTime2.longValue();
            }
            bundle.putLong("_logTime", jLongValue2 / 1000);
            C85456c0.INSTANCE.m268501a(activityName, appId, null).m268493c("fb_mobile_deactivate_app", jM90040f / 1000, bundle);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C30167n.class);
        }
    }

    /* renamed from: a */
    public final String m90053a(Context context) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String strM123821p = Intrinsics.m123821p("PCKGCHKSUM;", packageManager.getPackageInfo(context.getPackageName(), 0).versionName);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(strM123821p, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String strM90033c = C30165l.m90033c(context, null);
            if (strM90033c == null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "pm.getApplicationInfo(context.packageName, 0)");
                strM90033c = C30165l.m90032b(applicationInfo.sourceDir);
            }
            sharedPreferences.edit().putString(strM123821p, strM90033c).apply();
            return strM90033c;
        } catch (Exception unused) {
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final void m90054d() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57549a0.Companion companion = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
            String str = TAG;
            Intrinsics.m123812g(str);
            companion.m179790b(enumC18603e0, str, "Clock skew detected");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
