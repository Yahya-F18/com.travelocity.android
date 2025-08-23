package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.GraphRequest;
import com.facebook.Profile;
import com.facebook.internal.BoltsMeasurementEventListener;
import gi3.C30159f;
import gi3.C30161h;
import ii3.C34702c;
import io.ably.lib.transport.Defaults;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import oi3.C57548a;
import oi3.C57555d0;
import oi3.C57561g0;
import oi3.C57569k0;
import oi3.C57570l;
import oi3.C57571l0;
import oi3.C57583t;
import oi3.C57589z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62458g;
import ti3.C72602a;
import yh3.C85472o;
import yh3.C85482y;

/* compiled from: FacebookSdk.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002o?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u0015H\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u000eH\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u000eH\u0003¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u000eH\u0007¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010-\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0015H\u0007¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\u000eH\u0007¢\u0006\u0004\b0\u0010\u0010J\u0017\u00101\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u000eH\u0007¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b3\u0010\u0010J\u000f\u00104\u001a\u00020\u000eH\u0007¢\u0006\u0004\b4\u0010\u0010J\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b6\u00102J\u000f\u00107\u001a\u00020\nH\u0007¢\u0006\u0004\b7\u0010\fJ\u000f\u00108\u001a\u00020\nH\u0007¢\u0006\u0004\b8\u0010\fJ\u000f\u00109\u001a\u00020\nH\u0007¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\nH\u0007¢\u0006\u0004\b:\u0010\fJ\u000f\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b<\u0010=R\u001c\u0010A\u001a\n >*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020 0Bj\b\u0012\u0004\u0012\u00020 `C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010(\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010@R\u0018\u0010L\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010@R\u0018\u0010N\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010@R\u0018\u0010Q\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010VR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010VR\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010[R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010]R\u0016\u0010^\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010`R\u0016\u0010b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010@R\u0016\u0010c\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b<\u0010VR\u0016\u0010d\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b4\u0010VR\u0016\u0010e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b9\u0010VR\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0016\u0010i\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010@R\u0016\u0010j\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0016\u0010m\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010lR\u0016\u0010n\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010V¨\u0006p"}, m122960d2 = {"Lcom/facebook/v;", "", "<init>", "()V", "Ljava/util/concurrent/Executor;", "t", "()Ljava/util/concurrent/Executor;", "", "A", "()J", "", "D", "()Z", "G", "", "w", "()Ljava/lang/String;", "E", "u", Defaults.ABLY_VERSION_PARAM, "y", "Landroid/content/Context;", "applicationContext", "", "M", "(Landroid/content/Context;)V", "Lcom/facebook/v$b;", "callback", "N", "(Landroid/content/Context;Lcom/facebook/v$b;)V", "F", "j", "Lcom/facebook/e0;", "behavior", "H", "(Lcom/facebook/e0;)Z", "x", "l", "()Landroid/content/Context;", "context", "applicationId", "K", "(Landroid/content/Context;Ljava/lang/String;)V", "J", "B", "z", "(Landroid/content/Context;)Z", "I", "m", "V", "(Ljava/lang/String;)V", "n", "r", "clientToken", "W", "o", "p", "s", "k", "", "q", "()I", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/HashSet;", "loggingBehaviors", "d", "Ljava/util/concurrent/Executor;", "executor", "e", PhoneLaunchActivity.TAG, "applicationName", "g", "appClientToken", "h", "Ljava/lang/Boolean;", "codelessDebugLogEnabled", "Ljava/util/concurrent/atomic/AtomicLong;", "i", "Ljava/util/concurrent/atomic/AtomicLong;", "onProgressThreshold", "Z", "isDebugEnabledField", "isLegacyTokenUpgradeSupported", "Loi3/z;", "Ljava/io/File;", "Loi3/z;", "cacheDir", "Landroid/content/Context;", "callbackRequestCodeOffset", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "LOCK", "graphApiVersion", "hasCustomTabsPrefetching", "ignoreAppSwitchToLoggedOut", "bypassAppSwitch", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sdkInitialized", "instagramDomain", "facebookDomain", "Lcom/facebook/v$a;", "Lcom/facebook/v$a;", "graphRequestCreator", "isFullyInitialized", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.v */
/* loaded from: classes7.dex */
public final class C18749v {

    /* renamed from: d, reason: from kotlin metadata */
    public static Executor executor;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile String applicationId;

    /* renamed from: f, reason: from kotlin metadata */
    public static volatile String applicationName;

    /* renamed from: g, reason: from kotlin metadata */
    public static volatile String appClientToken;

    /* renamed from: h, reason: from kotlin metadata */
    public static volatile Boolean codelessDebugLogEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    public static volatile boolean isDebugEnabledField;

    /* renamed from: k, reason: from kotlin metadata */
    public static boolean isLegacyTokenUpgradeSupported;

    /* renamed from: l, reason: from kotlin metadata */
    public static C57589z<File> cacheDir;

    /* renamed from: m, reason: from kotlin metadata */
    public static Context applicationContext;

    /* renamed from: q, reason: from kotlin metadata */
    @JvmField
    public static boolean hasCustomTabsPrefetching;

    /* renamed from: r, reason: from kotlin metadata */
    @JvmField
    public static boolean ignoreAppSwitchToLoggedOut;

    /* renamed from: s, reason: from kotlin metadata */
    @JvmField
    public static boolean bypassAppSwitch;

    /* renamed from: x, reason: from kotlin metadata */
    public static boolean isFullyInitialized;

    /* renamed from: a */
    @NotNull
    public static final C18749v f61004a = new C18749v();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C18749v.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashSet<EnumC18603e0> loggingBehaviors = C41081x.m123630f(EnumC18603e0.DEVELOPER_ERRORS);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static AtomicLong onProgressThreshold = new AtomicLong(65536);

    /* renamed from: n, reason: from kotlin metadata */
    public static int callbackRequestCodeOffset = 64206;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final ReentrantLock LOCK = new ReentrantLock();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static String graphApiVersion = C57561g0.m179866a();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean sdkInitialized = new AtomicBoolean(false);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static volatile String instagramDomain = "instagram.com";

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static volatile String facebookDomain = "facebook.com";

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static a graphRequestCreator = new a() { // from class: com.facebook.l
        @Override // com.facebook.C18749v.a
        /* renamed from: a */
        public final GraphRequest mo49003a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.InterfaceC18579b interfaceC18579b) {
            return C18749v.m49411C(accessToken, str, jSONObject, interfaceC18579b);
        }
    };

    /* compiled from: FacebookSdk.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bá\u0080\u0001\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/facebook/v$a;", "", "Lcom/facebook/AccessToken;", "accessToken", "", "publishUrl", "Lorg/json/JSONObject;", "publishParams", "Lcom/facebook/GraphRequest$b;", "callback", "Lcom/facebook/GraphRequest;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/AccessToken;Ljava/lang/String;Lorg/json/JSONObject;Lcom/facebook/GraphRequest$b;)Lcom/facebook/GraphRequest;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.v$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        GraphRequest mo49003a(AccessToken accessToken, String publishUrl, JSONObject publishParams, GraphRequest.InterfaceC18579b callback);
    }

    /* compiled from: FacebookSdk.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/facebook/v$b;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.v$b */
    public interface b {
        /* renamed from: a */
        void m49458a();
    }

    @JvmStatic
    /* renamed from: A */
    public static final long m49409A() {
        C57571l0.m180003l();
        return onProgressThreshold.get();
    }

    @JvmStatic
    @NotNull
    /* renamed from: B */
    public static final String m49410B() {
        return "15.1.0";
    }

    /* renamed from: C */
    public static final GraphRequest m49411C(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.InterfaceC18579b interfaceC18579b) {
        return GraphRequest.INSTANCE.m48755A(accessToken, str, jSONObject, interfaceC18579b);
    }

    @JvmStatic
    /* renamed from: D */
    public static final boolean m49412D() {
        return isDebugEnabledField;
    }

    @JvmStatic
    /* renamed from: E */
    public static final synchronized boolean m49413E() {
        return isFullyInitialized;
    }

    @JvmStatic
    /* renamed from: F */
    public static final boolean m49414F() {
        return sdkInitialized.get();
    }

    @JvmStatic
    /* renamed from: G */
    public static final boolean m49415G() {
        return isLegacyTokenUpgradeSupported;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @kotlin.jvm.JvmStatic
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m49416H(@org.jetbrains.annotations.NotNull com.facebook.EnumC18603e0 r2) {
        /*
            java.lang.String r0 = "behavior"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.HashSet<com.facebook.e0> r0 = com.facebook.C18749v.loggingBehaviors
            monitor-enter(r0)
            boolean r1 = m49412D()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r2 = r0.contains(r2)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L18
            r2 = 1
            goto L19
        L16:
            r2 = move-exception
            goto L1b
        L18:
            r2 = 0
        L19:
            monitor-exit(r0)
            return r2
        L1b:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.C18749v.m49416H(com.facebook.e0):boolean");
    }

    @JvmStatic
    /* renamed from: I */
    public static final void m49417I(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (applicationId == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (C41405k.m130413P(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        applicationId = strSubstring;
                    } else {
                        applicationId = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (applicationName == null) {
                applicationName = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (appClientToken == null) {
                appClientToken = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (callbackRequestCodeOffset == 64206) {
                callbackRequestCodeOffset = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (codelessDebugLogEnabled == null) {
                codelessDebugLogEnabled = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @JvmStatic
    /* renamed from: K */
    public static final void m49418K(@NotNull Context context, @NotNull final String applicationId2) {
        if (C72602a.m228783d(C18749v.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId2, "applicationId");
            final Context applicationContext2 = context.getApplicationContext();
            m49450t().execute(new Runnable() { // from class: com.facebook.u
                @Override // java.lang.Runnable
                public final void run() {
                    C18749v.m49419L(applicationContext2, applicationId2);
                }
            });
            C57570l c57570l = C57570l.f228827a;
            if (C57570l.m179982g(C57570l.b.OnDeviceEventProcessing) && C34702c.m103420d()) {
                C34702c.m103423g(applicationId2, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18749v.class);
        }
    }

    /* renamed from: L */
    public static final void m49419L(Context applicationContext2, String applicationId2) {
        Intrinsics.checkNotNullParameter(applicationId2, "$applicationId");
        C18749v c18749v = f61004a;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        c18749v.m49457J(applicationContext2, applicationId2);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: M */
    public static final synchronized void m49420M(@NotNull Context applicationContext2) {
        Intrinsics.checkNotNullParameter(applicationContext2, "applicationContext");
        m49421N(applicationContext2, null);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: N */
    public static final synchronized void m49421N(@NotNull Context applicationContext2, final b callback) {
        Intrinsics.checkNotNullParameter(applicationContext2, "applicationContext");
        AtomicBoolean atomicBoolean = sdkInitialized;
        if (atomicBoolean.get()) {
            if (callback != null) {
                callback.m49458a();
            }
            return;
        }
        C57571l0.m179996e(applicationContext2, false);
        C57571l0.m179997f(applicationContext2, false);
        Context applicationContext3 = applicationContext2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "applicationContext.applicationContext");
        applicationContext = applicationContext3;
        C85472o.INSTANCE.m268574c(applicationContext2);
        Context context = applicationContext;
        if (context == null) {
            Intrinsics.m123828w("applicationContext");
            throw null;
        }
        m49417I(context);
        String str = applicationId;
        if (str == null || str.length() == 0) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = appClientToken;
        if (str2 == null || str2.length() == 0) {
            throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        atomicBoolean.set(true);
        if (m49445o()) {
            m49440j();
        }
        Context context2 = applicationContext;
        if (context2 == null) {
            Intrinsics.m123828w("applicationContext");
            throw null;
        }
        if ((context2 instanceof Application) && C18701o0.m49307d()) {
            C30159f c30159f = C30159f.f112658a;
            Context context3 = applicationContext;
            if (context3 == null) {
                Intrinsics.m123828w("applicationContext");
                throw null;
            }
            C30159f.m90003x((Application) context3, applicationId);
        }
        C57583t.m180038g();
        C57555d0.m179832z();
        BoltsMeasurementEventListener.Companion c18619a = BoltsMeasurementEventListener.INSTANCE;
        Context context4 = applicationContext;
        if (context4 == null) {
            Intrinsics.m123828w("applicationContext");
            throw null;
        }
        c18619a.m48944a(context4);
        cacheDir = new C57589z<>(new Callable() { // from class: com.facebook.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C18749v.m49422O();
            }
        });
        C57570l c57570l = C57570l.f228827a;
        C57570l.m179979a(C57570l.b.Instrument, new C57570l.a() { // from class: com.facebook.n
            @Override // oi3.C57570l.a
            /* renamed from: a */
            public final void mo49002a(boolean z14) {
                C18749v.m49423P(z14);
            }
        });
        C57570l.m179979a(C57570l.b.AppEvents, new C57570l.a() { // from class: com.facebook.o
            @Override // oi3.C57570l.a
            /* renamed from: a */
            public final void mo49002a(boolean z14) {
                C18749v.m49424Q(z14);
            }
        });
        C57570l.m179979a(C57570l.b.ChromeCustomTabsPrefetching, new C57570l.a() { // from class: com.facebook.p
            @Override // oi3.C57570l.a
            /* renamed from: a */
            public final void mo49002a(boolean z14) {
                C18749v.m49425R(z14);
            }
        });
        C57570l.m179979a(C57570l.b.IgnoreAppSwitchToLoggedOut, new C57570l.a() { // from class: com.facebook.q
            @Override // oi3.C57570l.a
            /* renamed from: a */
            public final void mo49002a(boolean z14) {
                C18749v.m49426S(z14);
            }
        });
        C57570l.m179979a(C57570l.b.BypassAppSwitch, new C57570l.a() { // from class: com.facebook.s
            @Override // oi3.C57570l.a
            /* renamed from: a */
            public final void mo49002a(boolean z14) {
                C18749v.m49427T(z14);
            }
        });
        m49450t().execute(new FutureTask(new Callable(callback) { // from class: com.facebook.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C18749v.m49428U(null);
            }
        }));
    }

    /* renamed from: O */
    public static final File m49422O() {
        Context context = applicationContext;
        if (context != null) {
            return context.getCacheDir();
        }
        Intrinsics.m123828w("applicationContext");
        throw null;
    }

    /* renamed from: P */
    public static final void m49423P(boolean z14) {
        if (z14) {
            C62458g.m194563d();
        }
    }

    /* renamed from: Q */
    public static final void m49424Q(boolean z14) {
        if (z14) {
            C85482y.m268621a();
        }
    }

    /* renamed from: R */
    public static final void m49425R(boolean z14) {
        if (z14) {
            hasCustomTabsPrefetching = true;
        }
    }

    /* renamed from: S */
    public static final void m49426S(boolean z14) {
        if (z14) {
            ignoreAppSwitchToLoggedOut = true;
        }
    }

    /* renamed from: T */
    public static final void m49427T(boolean z14) {
        if (z14) {
            bypassAppSwitch = true;
        }
    }

    /* renamed from: U */
    public static final Void m49428U(b bVar) {
        C18604f.INSTANCE.m48891e().m48879j();
        C18607g0.INSTANCE.m48917a().m48913d();
        if (AccessToken.INSTANCE.m48652g()) {
            Profile.Companion c18587b = Profile.INSTANCE;
            if (c18587b.m48806b() == null) {
                c18587b.m48805a();
            }
        }
        if (bVar != null) {
            bVar.m49458a();
        }
        C85472o.Companion aVar = C85472o.INSTANCE;
        aVar.m268577f(m49442l(), applicationId);
        C18701o0.m49310k();
        Context applicationContext2 = m49442l().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext().applicationContext");
        aVar.m268578g(applicationContext2).m268568a();
        return null;
    }

    @JvmStatic
    /* renamed from: V */
    public static final void m49429V(@NotNull String applicationId2) {
        Intrinsics.checkNotNullParameter(applicationId2, "applicationId");
        C57571l0.m179998g(applicationId2, "applicationId");
        applicationId = applicationId2;
    }

    @JvmStatic
    /* renamed from: W */
    public static final void m49430W(String clientToken) {
        appClientToken = clientToken;
    }

    @JvmStatic
    /* renamed from: j */
    public static final void m49440j() {
        isFullyInitialized = true;
    }

    @JvmStatic
    /* renamed from: k */
    public static final boolean m49441k() {
        return C18701o0.m49305b();
    }

    @JvmStatic
    @NotNull
    /* renamed from: l */
    public static final Context m49442l() {
        C57571l0.m180003l();
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        Intrinsics.m123828w("applicationContext");
        throw null;
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final String m49443m() {
        C57571l0.m180003l();
        String str = applicationId;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    @JvmStatic
    /* renamed from: n */
    public static final String m49444n() {
        C57571l0.m180003l();
        return applicationName;
    }

    @JvmStatic
    /* renamed from: o */
    public static final boolean m49445o() {
        return C18701o0.m49306c();
    }

    @JvmStatic
    /* renamed from: p */
    public static final boolean m49446p() {
        return C18701o0.m49307d();
    }

    @JvmStatic
    /* renamed from: q */
    public static final int m49447q() {
        C57571l0.m180003l();
        return callbackRequestCodeOffset;
    }

    @JvmStatic
    @NotNull
    /* renamed from: r */
    public static final String m49448r() {
        C57571l0.m180003l();
        String str = appClientToken;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    @JvmStatic
    /* renamed from: s */
    public static final boolean m49449s() {
        return C18701o0.m49308e();
    }

    @JvmStatic
    @NotNull
    /* renamed from: t */
    public static final Executor m49450t() {
        ReentrantLock reentrantLock = LOCK;
        reentrantLock.lock();
        try {
            if (executor == null) {
                executor = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.f159932a;
            reentrantLock.unlock();
            Executor executor2 = executor;
            if (executor2 != null) {
                return executor2;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th4) {
            reentrantLock.unlock();
            throw th4;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: u */
    public static final String m49451u() {
        return facebookDomain;
    }

    @JvmStatic
    @NotNull
    /* renamed from: v */
    public static final String m49452v() {
        return "fb.gg";
    }

    @JvmStatic
    @NotNull
    /* renamed from: w */
    public static final String m49453w() {
        C57569k0 c57569k0 = C57569k0.f228819a;
        String str = TAG;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{graphApiVersion}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        C57569k0.m179928e0(str, str2);
        return graphApiVersion;
    }

    @JvmStatic
    @NotNull
    /* renamed from: x */
    public static final String m49454x() {
        AccessToken accessTokenM48650e = AccessToken.INSTANCE.m48650e();
        return C57569k0.m179900B(accessTokenM48650e != null ? accessTokenM48650e.getGraphDomain() : null);
    }

    @JvmStatic
    @NotNull
    /* renamed from: y */
    public static final String m49455y() {
        return instagramDomain;
    }

    @JvmStatic
    /* renamed from: z */
    public static final boolean m49456z(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C57571l0.m180003l();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    /* renamed from: J */
    public final void m49457J(Context context, String applicationId2) {
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                C57548a c57548aM179775e = C57548a.INSTANCE.m179775e(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String strM123821p = Intrinsics.m123821p(applicationId2, "ping");
                long j14 = sharedPreferences.getLong(strM123821p, 0L);
                try {
                    C30161h c30161h = C30161h.f112671a;
                    JSONObject jSONObjectM90016a = C30161h.m90016a(C30161h.a.MOBILE_INSTALL_EVENT, c57548aM179775e, C85472o.INSTANCE.m268574c(context), m49456z(context), context);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                    String str = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId2}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    GraphRequest graphRequestMo49003a = graphRequestCreator.mo49003a(null, str, jSONObjectM90016a, null);
                    if (j14 == 0 && graphRequestMo49003a.m48725k().getError() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(strM123821p, System.currentTimeMillis());
                        editorEdit.apply();
                    }
                } catch (JSONException e14) {
                    throw new FacebookException("An error occurred while publishing install.", e14);
                }
            } catch (Exception e15) {
                C57569k0.m179926d0("Facebook-publish", e15);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
