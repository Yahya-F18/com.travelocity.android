package jp3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import bo3.C6798d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.FirebaseApp;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp3.InterfaceC41543b;
import lp3.C44546f;
import org.jetbrains.annotations.NotNull;
import zn3.InterfaceC88075a;

/* compiled from: SessionEvents.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Ljp3/a0;", "", "<init>", "()V", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Ljp3/y;", "sessionDetails", "Llp3/f;", "sessionsSettings", "", "Lkp3/b$a;", "Lkp3/b;", "subscribers", "", "firebaseInstallationId", "firebaseAuthenticationToken", "Ljp3/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/firebase/FirebaseApp;Ljp3/y;Llp3/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljp3/z;", "Ljp3/b;", "b", "(Lcom/google/firebase/FirebaseApp;)Ljp3/b;", "subscriber", "Ljp3/d;", "d", "(Lkp3/b;)Ljp3/d;", "Lzn3/a;", "Lzn3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzn3/a;", "SESSION_EVENT_ENCODER", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: jp3.a0 */
/* loaded from: classes10.dex */
public final class C37761a0 {

    /* renamed from: a */
    @NotNull
    public static final C37761a0 f145015a = new C37761a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC88075a SESSION_EVENT_ENCODER;

    static {
        InterfaceC88075a interfaceC88075aM29336i = new C6798d().m29337j(C37764c.f145043a).m29338k(true).m29336i();
        Intrinsics.checkNotNullExpressionValue(interfaceC88075aM29336i, "JsonDataEncoderBuilder()…lues(true)\n      .build()");
        SESSION_EVENT_ENCODER = interfaceC88075aM29336i;
    }

    @NotNull
    /* renamed from: a */
    public final SessionEvent m113087a(@NotNull FirebaseApp firebaseApp, @NotNull SessionDetails sessionDetails, @NotNull C44546f sessionsSettings, @NotNull Map<InterfaceC41543b.a, ? extends InterfaceC41543b> subscribers, @NotNull String firebaseInstallationId, @NotNull String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new SessionEvent(EnumC37776i.SESSION_START, new SessionInfo(sessionDetails.getSessionId(), sessionDetails.getFirstSessionId(), sessionDetails.getSessionIndex(), sessionDetails.getSessionStartTimestampUs(), new DataCollectionStatus(m113090d(subscribers.get(InterfaceC41543b.a.PERFORMANCE)), m113090d(subscribers.get(InterfaceC41543b.a.CRASHLYTICS)), sessionsSettings.m140162b()), firebaseInstallationId, firebaseAuthenticationToken), m113088b(firebaseApp));
    }

    @NotNull
    /* renamed from: b */
    public final ApplicationInfo m113088b(@NotNull FirebaseApp firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Context contextM53256k = firebaseApp.m53256k();
        Intrinsics.checkNotNullExpressionValue(contextM53256k, "firebaseApp.applicationContext");
        String packageName = contextM53256k.getPackageName();
        PackageInfo packageInfo = contextM53256k.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = String.valueOf(packageInfo.getLongVersionCode());
        String strM53351c = firebaseApp.m53258o().m53351c();
        Intrinsics.checkNotNullExpressionValue(strM53351c, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        EnumC37788t enumC37788t = EnumC37788t.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        C37790v c37790v = C37790v.f145148a;
        Context contextM53256k2 = firebaseApp.m53256k();
        Intrinsics.checkNotNullExpressionValue(contextM53256k2, "firebaseApp.applicationContext");
        ProcessDetails processDetailsM113161d = c37790v.m113161d(contextM53256k2);
        Context contextM53256k3 = firebaseApp.m53256k();
        Intrinsics.checkNotNullExpressionValue(contextM53256k3, "firebaseApp.applicationContext");
        return new ApplicationInfo(strM53351c, MODEL, "2.0.8", RELEASE, enumC37788t, new AndroidApplicationInfo(packageName, str2, strValueOf, MANUFACTURER, processDetailsM113161d, c37790v.m113160c(contextM53256k3)));
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC88075a m113089c() {
        return SESSION_EVENT_ENCODER;
    }

    /* renamed from: d */
    public final EnumC37766d m113090d(InterfaceC41543b subscriber) {
        return subscriber == null ? EnumC37766d.COLLECTION_SDK_NOT_INSTALLED : subscriber.mo130911a() ? EnumC37766d.COLLECTION_ENABLED : EnumC37766d.COLLECTION_DISABLED;
    }
}
