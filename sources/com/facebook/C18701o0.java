package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57548a;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;
import yh3.C85456c0;

/* compiled from: UserSettingsManager.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J#\u0010\u0010\u001a\u00020\u00042\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u001c\u0010\u001e\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010+¨\u0006."}, m122960d2 = {"Lcom/facebook/o0;", "", "<init>", "()V", "", "k", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "d", "b", "e", "h", "", "Lcom/facebook/o0$a;", "userSettings", "i", "([Lcom/facebook/o0$a;)V", PhoneLaunchActivity.TAG, "userSetting", "p", "(Lcom/facebook/o0$a;)V", "n", "j", "m", "l", "o", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "isFetchingCodelessStatus", "Lcom/facebook/o0$a;", "autoInitEnabled", "autoLogAppEventsEnabled", "g", "advertiserIDCollectionEnabled", "codelessSetupEnabled", "monitorEnabled", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "userSettingPref", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.o0 */
/* loaded from: classes7.dex */
public final class C18701o0 {

    /* renamed from: a */
    @NotNull
    public static final C18701o0 f60885a = new C18701o0();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C18701o0.class.getName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean isInitialized = new AtomicBoolean(false);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean isFetchingCodelessStatus = new AtomicBoolean(false);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final a autoInitEnabled = new a(true, "com.facebook.sdk.AutoInitEnabled");

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final a autoLogAppEventsEnabled = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final a advertiserIDCollectionEnabled = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final a codelessSetupEnabled = new a(false, "auto_event_setup_enabled");

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final a monitorEnabled = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* renamed from: j, reason: from kotlin metadata */
    public static SharedPreferences userSettingPref;

    /* compiled from: UserSettingsManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\t\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0013\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/facebook/o0$a;", "", "", "defaultVal", "", Element.JSON_PROPERTY_KEY, "<init>", "(ZLjava/lang/String;)V", "e", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "setDefaultVal", "(Z)V", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "value", "", "J", "()J", PhoneLaunchActivity.TAG, "(J)V", "lastTS", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.o0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean defaultVal;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String key;

        /* renamed from: c, reason: from kotlin metadata */
        public Boolean value;

        /* renamed from: d, reason: from kotlin metadata */
        public long lastTS;

        public a(boolean z14, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.defaultVal = z14;
            this.key = key;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDefaultVal() {
            return this.defaultVal;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* renamed from: c, reason: from getter */
        public final long getLastTS() {
            return this.lastTS;
        }

        /* renamed from: d, reason: from getter */
        public final Boolean getValue() {
            return this.value;
        }

        /* renamed from: e */
        public final boolean m49324e() {
            Boolean bool = this.value;
            return bool == null ? this.defaultVal : bool.booleanValue();
        }

        /* renamed from: f */
        public final void m49325f(long j14) {
            this.lastTS = j14;
        }

        /* renamed from: g */
        public final void m49326g(Boolean bool) {
            this.value = bool;
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final boolean m49305b() {
        if (C72602a.m228783d(C18701o0.class)) {
            return false;
        }
        try {
            f60885a.m49312h();
            return advertiserIDCollectionEnabled.m49324e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final boolean m49306c() {
        if (C72602a.m228783d(C18701o0.class)) {
            return false;
        }
        try {
            f60885a.m49312h();
            return autoInitEnabled.m49324e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m49307d() {
        if (C72602a.m228783d(C18701o0.class)) {
            return false;
        }
        try {
            f60885a.m49312h();
            return autoLogAppEventsEnabled.m49324e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final boolean m49308e() {
        if (C72602a.m228783d(C18701o0.class)) {
            return false;
        }
        try {
            f60885a.m49312h();
            return codelessSetupEnabled.m49324e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
            return false;
        }
    }

    /* renamed from: g */
    public static final void m49309g(long j14) {
        if (C72602a.m228783d(C18701o0.class)) {
            return;
        }
        try {
            if (advertiserIDCollectionEnabled.m49324e()) {
                C57583t c57583t = C57583t.f228915a;
                C57578p c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
                if (c57578pM180042n != null && c57578pM180042n.getCodelessEventsEnabled()) {
                    C57548a c57548aM179775e = C57548a.INSTANCE.m179775e(C18749v.m49442l());
                    String strM179767h = (c57548aM179775e == null || c57548aM179775e.m179767h() == null) ? null : c57548aM179775e.m179767h();
                    if (strM179767h != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("advertiser_id", strM179767h);
                        bundle.putString("fields", "auto_event_setup_enabled");
                        GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(null, "app", null);
                        graphRequestM48786x.m48720H(bundle);
                        JSONObject graphObject = graphRequestM48786x.m48725k().getGraphObject();
                        if (graphObject != null) {
                            a aVar = codelessSetupEnabled;
                            aVar.m49326g(Boolean.valueOf(graphObject.optBoolean("auto_event_setup_enabled", false)));
                            aVar.m49325f(j14);
                            f60885a.m49319p(aVar);
                        }
                    }
                }
            }
            isFetchingCodelessStatus.set(false);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
        }
    }

    @JvmStatic
    /* renamed from: k */
    public static final void m49310k() {
        if (C72602a.m228783d(C18701o0.class)) {
            return;
        }
        try {
            Context contextM49442l = C18749v.m49442l();
            ApplicationInfo applicationInfo = contextM49442l.getPackageManager().getApplicationInfo(contextM49442l.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            C85456c0 c85456c0 = new C85456c0(contextM49442l);
            Bundle bundle2 = new Bundle();
            if (!C57569k0.m179911P()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                Log.w(TAG, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            c85456c0.m268494d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C18701o0.class);
        }
    }

    /* renamed from: f */
    public final void m49311f() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            a aVar = codelessSetupEnabled;
            m49317n(aVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.getValue() == null || jCurrentTimeMillis - aVar.getLastTS() >= 604800000) {
                aVar.m49326g(null);
                aVar.m49325f(0L);
                if (isFetchingCodelessStatus.compareAndSet(false, true)) {
                    C18749v.m49450t().execute(new Runnable() { // from class: com.facebook.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C18701o0.m49309g(jCurrentTimeMillis);
                        }
                    });
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m49312h() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C18749v.m49414F() && isInitialized.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
                userSettingPref = sharedPreferences;
                m49313i(autoLogAppEventsEnabled, advertiserIDCollectionEnabled, autoInitEnabled);
                m49311f();
                m49316m();
                m49315l();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: i */
    public final void m49313i(a... userSettings) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            int length = userSettings.length;
            int i14 = 0;
            while (i14 < length) {
                a aVar = userSettings[i14];
                i14++;
                if (aVar == codelessSetupEnabled) {
                    m49311f();
                } else if (aVar.getValue() == null) {
                    m49317n(aVar);
                    if (aVar.getValue() == null) {
                        m49314j(aVar);
                    }
                } else {
                    m49319p(aVar);
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: j */
    public final void m49314j(a userSetting) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m49318o();
            try {
                Context contextM49442l = C18749v.m49442l();
                ApplicationInfo applicationInfo = contextM49442l.getPackageManager().getApplicationInfo(contextM49442l.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(userSetting.getKey())) {
                    return;
                }
                userSetting.m49326g(Boolean.valueOf(applicationInfo.metaData.getBoolean(userSetting.getKey(), userSetting.getDefaultVal())));
            } catch (PackageManager.NameNotFoundException e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: l */
    public final void m49315l() {
        int i14;
        int i15;
        ApplicationInfo applicationInfo;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (isInitialized.get() && C18749v.m49414F()) {
                Context contextM49442l = C18749v.m49442l();
                int i16 = (autoInitEnabled.m49324e() ? 1 : 0) | ((autoLogAppEventsEnabled.m49324e() ? 1 : 0) << 1) | ((advertiserIDCollectionEnabled.m49324e() ? 1 : 0) << 2) | ((monitorEnabled.m49324e() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = userSettingPref;
                if (sharedPreferences == null) {
                    Intrinsics.m123828w("userSettingPref");
                    throw null;
                }
                int i17 = 0;
                int i18 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i18 != i16) {
                    SharedPreferences sharedPreferences2 = userSettingPref;
                    if (sharedPreferences2 == null) {
                        Intrinsics.m123828w("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i16).apply();
                    try {
                        applicationInfo = contextM49442l.getPackageManager().getApplicationInfo(contextM49442l.getPackageName(), 128);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                    } catch (PackageManager.NameNotFoundException unused) {
                        i14 = 0;
                    }
                    if (applicationInfo.metaData == null) {
                        i15 = 0;
                        C85456c0 c85456c0 = new C85456c0(contextM49442l);
                        Bundle bundle = new Bundle();
                        bundle.putInt("usage", i17);
                        bundle.putInt("initial", i15);
                        bundle.putInt("previous", i18);
                        bundle.putInt("current", i16);
                        c85456c0.m268492b(bundle);
                    }
                    String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                    boolean[] zArr = {true, true, true, true};
                    i14 = 0;
                    i15 = 0;
                    while (true) {
                        int i19 = i17 + 1;
                        try {
                            i14 |= (applicationInfo.metaData.containsKey(strArr[i17]) ? 1 : 0) << i17;
                            i15 |= (applicationInfo.metaData.getBoolean(strArr[i17], zArr[i17]) ? 1 : 0) << i17;
                            if (i19 > 3) {
                                break;
                            } else {
                                i17 = i19;
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                            i17 = i15;
                            i15 = i17;
                            i17 = i14;
                            C85456c0 c85456c02 = new C85456c0(contextM49442l);
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("usage", i17);
                            bundle2.putInt("initial", i15);
                            bundle2.putInt("previous", i18);
                            bundle2.putInt("current", i16);
                            c85456c02.m268492b(bundle2);
                        }
                    }
                    i17 = i14;
                    C85456c0 c85456c022 = new C85456c0(contextM49442l);
                    Bundle bundle22 = new Bundle();
                    bundle22.putInt("usage", i17);
                    bundle22.putInt("initial", i15);
                    bundle22.putInt("previous", i18);
                    bundle22.putInt("current", i16);
                    c85456c022.m268492b(bundle22);
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: m */
    public final void m49316m() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Context contextM49442l = C18749v.m49442l();
            ApplicationInfo applicationInfo = contextM49442l.getPackageManager().getApplicationInfo(contextM49442l.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled")) {
                    Log.w(TAG, "Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (!applicationInfo.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w(TAG, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (m49305b()) {
                    return;
                }
                Log.w(TAG, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: n */
    public final void m49317n(a userSetting) {
        String str = "";
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m49318o();
            try {
                SharedPreferences sharedPreferences = userSettingPref;
                if (sharedPreferences == null) {
                    Intrinsics.m123828w("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(userSetting.getKey(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    userSetting.m49326g(Boolean.valueOf(jSONObject.getBoolean("value")));
                    userSetting.m49325f(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: o */
    public final void m49318o() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (isInitialized.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: p */
    public final void m49319p(a userSetting) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m49318o();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", userSetting.getValue());
                jSONObject.put("last_timestamp", userSetting.getLastTS());
                SharedPreferences sharedPreferences = userSettingPref;
                if (sharedPreferences == null) {
                    Intrinsics.m123828w("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(userSetting.getKey(), jSONObject.toString()).apply();
                m49315l();
            } catch (Exception e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
