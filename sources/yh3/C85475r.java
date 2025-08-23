package yh3;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18749v;
import com.facebook.EnumC18603e0;
import com.facebook.FacebookException;
import gi3.C30159f;
import gi3.C30162i;
import ii3.C34702c;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57549a0;
import oi3.C57569k0;
import oi3.C57570l;
import oi3.C57571l0;
import oi3.C57576o;
import oi3.C57583t;
import oi3.C57586w;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import ti3.C72602a;
import yh3.C85472o;
import yh3.C85475r;

/* compiled from: AppEventsLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 72\u00020\u0001:\u00010B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB'\b\u0010\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b!\u0010 J3\u0010$\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)J5\u0010*\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b*\u0010+J=\u0010.\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010#\u001a\u00020\"2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, m122960d2 = {"Lyh3/r;", "", "", "activityName", "applicationId", "Lcom/facebook/AccessToken;", "accessToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/AccessToken;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/AccessToken;)V", "eventName", "", "k", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "parameters", "m", "(Ljava/lang/String;Landroid/os/Bundle;)V", "", "valueToSum", "l", "(Ljava/lang/String;DLandroid/os/Bundle;)V", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "o", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/math/BigDecimal;", "purchaseAmount", "Ljava/util/Currency;", "currency", "r", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", "t", "", "isImplicitlyLogged", "s", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;Z)V", "j", "()V", "p", "(Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;)V", "q", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", "Ljava/util/UUID;", "currentSessionId", "n", "(Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;ZLjava/util/UUID;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "contextName", "Lyh3/a;", "b", "Lyh3/a;", "accessTokenAppId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.r */
/* loaded from: classes7.dex */
public final class C85475r {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final String f352800d;

    /* renamed from: e */
    public static ScheduledThreadPoolExecutor f352801e;

    /* renamed from: f */
    @NotNull
    public static C85472o.b f352802f;

    /* renamed from: g */
    @NotNull
    public static final Object f352803g;

    /* renamed from: h */
    public static String f352804h;

    /* renamed from: i */
    public static boolean f352805i;

    /* renamed from: j */
    public static String f352806j;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String contextName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C85451a accessTokenAppId;

    /* compiled from: AppEventsLoggerImpl.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0003J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\tJ\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u001f\u0010$\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0018R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u0010.\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010)R\u0014\u00100\u001a\u00020/8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010)R\u0014\u00103\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010)R\u0014\u00104\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010)R\u0018\u00105\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010)R\u0014\u0010?\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lyh3/r$a;", "", "<init>", "()V", "Lyh3/o$b;", "j", "()Lyh3/o$b;", "", "l", "()Ljava/lang/String;", "Landroid/app/Application;", "application", "applicationId", "", PhoneLaunchActivity.TAG, "(Landroid/app/Application;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "m", "(Landroid/content/Context;Ljava/lang/String;)V", "s", "k", "referrer", "t", "(Ljava/lang/String;)V", "g", "Ljava/util/concurrent/Executor;", "h", "()Ljava/util/concurrent/Executor;", "i", "(Landroid/content/Context;)Ljava/lang/String;", "o", "Lyh3/d;", "event", "Lyh3/a;", "accessTokenAppId", "q", "(Lyh3/d;Lyh3/a;)V", GrowthMobileProviderImpl.MESSAGE, "r", "ACCOUNT_KIT_EVENT_NAME_PREFIX", "Ljava/lang/String;", "APP_EVENTS_KILLSWITCH", "APP_EVENT_NAME_PUSH_OPENED", "APP_EVENT_PREFERENCES", "APP_EVENT_PUSH_PARAMETER_ACTION", "APP_EVENT_PUSH_PARAMETER_CAMPAIGN", "", "APP_SUPPORTS_ATTRIBUTION_ID_RECHECK_PERIOD_IN_SECONDS", "I", "PUSH_PAYLOAD_CAMPAIGN_KEY", "PUSH_PAYLOAD_KEY", "TAG", "anonymousAppDeviceGUID", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "backgroundExecutor", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "flushBehaviorField", "Lyh3/o$b;", "", "isActivateAppEventRequested", "Z", "pushNotificationsRegistrationIdField", "staticLock", "Ljava/lang/Object;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: yh3.r$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: AppEventsLoggerImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"yh3/r$a$a", "Loi3/w$a;", "", "s", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: yh3.r$a$a, reason: collision with other inner class name */
        public static final class C90339a implements C57586w.a {
            @Override // oi3.C57586w.a
            /* renamed from: a */
            public void mo180057a(String s14) {
                C85475r.INSTANCE.m268620t(s14);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: n */
        public static final void m268606n(Context context, C85475r logger) throws ClassNotFoundException {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i14 = 0;
            int i15 = 0;
            while (true) {
                int i16 = i14 + 1;
                String str = strArr[i14];
                String str2 = strArr2[i14];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i15 |= 1 << i14;
                } catch (ClassNotFoundException unused) {
                }
                if (i16 > 10) {
                    break;
                } else {
                    i14 = i16;
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i15) {
                sharedPreferences.edit().putInt("kitsBitmask", i15).apply();
                logger.m268596p("fb_sdk_initialize", null, bundle);
            }
        }

        /* renamed from: p */
        public static final void m268607p() {
            HashSet hashSet = new HashSet();
            Iterator<C85451a> it = C85470m.m268559p().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getApplicationId());
            }
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                C57583t.m180042n((String) it4.next(), true);
            }
        }

        @JvmStatic
        /* renamed from: f */
        public final void m268608f(@NotNull Application application, String applicationId) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (!C18749v.m49414F()) {
                throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
            }
            C85455c.m268488d();
            C85464g0.m268537e();
            if (applicationId == null) {
                applicationId = C18749v.m49443m();
            }
            C18749v.m49418K(application, applicationId);
            C30159f.m90003x(application, applicationId);
        }

        /* renamed from: g */
        public final void m268609g() {
            if (m268612j() != C85472o.b.EXPLICIT_ONLY) {
                C85470m c85470m = C85470m.f352782a;
                C85470m.m268555l(EnumC85483z.EAGER_FLUSHING_EVENT);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: h */
        public final Executor m268610h() {
            if (C85475r.m268582b() == null) {
                m268616o();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM268582b = C85475r.m268582b();
            if (scheduledThreadPoolExecutorM268582b != null) {
                return scheduledThreadPoolExecutorM268582b;
            }
            throw new IllegalStateException("Required value was null.");
        }

        @JvmStatic
        @NotNull
        /* renamed from: i */
        public final String m268611i(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C85475r.m268581a() == null) {
                synchronized (C85475r.m268585e()) {
                    try {
                        if (C85475r.m268581a() == null) {
                            C85475r.m268588h(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                            if (C85475r.m268581a() == null) {
                                UUID uuidRandomUUID = UUID.randomUUID();
                                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
                                C85475r.m268588h(Intrinsics.m123821p("XZ", uuidRandomUUID));
                                context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", C85475r.m268581a()).apply();
                            }
                        }
                        Unit unit = Unit.f159932a;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            String strM268581a = C85475r.m268581a();
            if (strM268581a != null) {
                return strM268581a;
            }
            throw new IllegalStateException("Required value was null.");
        }

        @JvmStatic
        @NotNull
        /* renamed from: j */
        public final C85472o.b m268612j() {
            C85472o.b bVarM268583c;
            synchronized (C85475r.m268585e()) {
                bVarM268583c = C85475r.m268583c();
            }
            return bVarM268583c;
        }

        @JvmStatic
        /* renamed from: k */
        public final String m268613k() {
            C57586w c57586w = C57586w.f228933a;
            C57586w.m180053d(new C90339a());
            return C18749v.m49442l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        @JvmStatic
        /* renamed from: l */
        public final String m268614l() {
            String strM268584d;
            synchronized (C85475r.m268585e()) {
                strM268584d = C85475r.m268584d();
            }
            return strM268584d;
        }

        @JvmStatic
        /* renamed from: m */
        public final void m268615m(@NotNull final Context context, String applicationId) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C18749v.m49446p()) {
                final C85475r c85475r = new C85475r(context, applicationId, (AccessToken) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM268582b = C85475r.m268582b();
                if (scheduledThreadPoolExecutorM268582b == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorM268582b.execute(new Runnable() { // from class: yh3.q
                    @Override // java.lang.Runnable
                    public final void run() throws ClassNotFoundException {
                        C85475r.Companion.m268606n(context, c85475r);
                    }
                });
            }
        }

        /* renamed from: o */
        public final void m268616o() {
            synchronized (C85475r.m268585e()) {
                if (C85475r.m268582b() != null) {
                    return;
                }
                C85475r.m268589i(new ScheduledThreadPoolExecutor(1));
                Unit unit = Unit.f159932a;
                Runnable runnable = new Runnable() { // from class: yh3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        C85475r.Companion.m268607p();
                    }
                };
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM268582b = C85475r.m268582b();
                if (scheduledThreadPoolExecutorM268582b == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorM268582b.scheduleAtFixedRate(runnable, 0L, 86400L, TimeUnit.SECONDS);
            }
        }

        /* renamed from: q */
        public final void m268617q(C85457d event, C85451a accessTokenAppId) {
            C85470m.m268550g(accessTokenAppId, event);
            C57570l c57570l = C57570l.f228827a;
            if (C57570l.m179982g(C57570l.b.OnDevicePostInstallEventProcessing) && C34702c.m103420d()) {
                C34702c.m103421e(accessTokenAppId.getApplicationId(), event);
            }
            if (event.getIsImplicit() || C85475r.m268586f()) {
                return;
            }
            if (Intrinsics.m123810e(event.getName(), "fb_mobile_activate_app")) {
                C85475r.m268587g(true);
            } else {
                C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        /* renamed from: r */
        public final void m268618r(String message) {
            C57549a0.INSTANCE.m179790b(EnumC18603e0.DEVELOPER_ERRORS, "AppEvents", message);
        }

        @JvmStatic
        /* renamed from: s */
        public final void m268619s() {
            C85470m.m268562s();
        }

        @JvmStatic
        /* renamed from: t */
        public final void m268620t(String referrer) {
            SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (referrer != null) {
                sharedPreferences.edit().putString("install_referrer", referrer).apply();
            }
        }

        public Companion() {
        }
    }

    static {
        String canonicalName = C85475r.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f352800d = canonicalName;
        f352802f = C85472o.b.AUTO;
        f352803g = new Object();
    }

    public C85475r(@NotNull String activityName, String str, AccessToken accessToken) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        C57571l0.m180003l();
        this.contextName = activityName;
        accessToken = accessToken == null ? AccessToken.INSTANCE.m48650e() : accessToken;
        if (accessToken == null || accessToken.m48641q() || !(str == null || Intrinsics.m123810e(str, accessToken.getApplicationId()))) {
            if (str == null) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                str = C57569k0.m179905F(C18749v.m49442l());
            }
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.accessTokenAppId = new C85451a(null, str);
        } else {
            this.accessTokenAppId = new C85451a(accessToken);
        }
        INSTANCE.m268616o();
    }

    /* renamed from: a */
    public static final /* synthetic */ String m268581a() {
        if (C72602a.m228783d(C85475r.class)) {
            return null;
        }
        try {
            return f352804h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return null;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ ScheduledThreadPoolExecutor m268582b() {
        if (C72602a.m228783d(C85475r.class)) {
            return null;
        }
        try {
            return f352801e;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ C85472o.b m268583c() {
        if (C72602a.m228783d(C85475r.class)) {
            return null;
        }
        try {
            return f352802f;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return null;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ String m268584d() {
        if (C72602a.m228783d(C85475r.class)) {
            return null;
        }
        try {
            return f352806j;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return null;
        }
    }

    /* renamed from: e */
    public static final /* synthetic */ Object m268585e() {
        if (C72602a.m228783d(C85475r.class)) {
            return null;
        }
        try {
            return f352803g;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return null;
        }
    }

    /* renamed from: f */
    public static final /* synthetic */ boolean m268586f() {
        if (C72602a.m228783d(C85475r.class)) {
            return false;
        }
        try {
            return f352805i;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
            return false;
        }
    }

    /* renamed from: g */
    public static final /* synthetic */ void m268587g(boolean z14) {
        if (C72602a.m228783d(C85475r.class)) {
            return;
        }
        try {
            f352805i = z14;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
        }
    }

    /* renamed from: h */
    public static final /* synthetic */ void m268588h(String str) {
        if (C72602a.m228783d(C85475r.class)) {
            return;
        }
        try {
            f352804h = str;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
        }
    }

    /* renamed from: i */
    public static final /* synthetic */ void m268589i(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (C72602a.m228783d(C85475r.class)) {
            return;
        }
        try {
            f352801e = scheduledThreadPoolExecutor;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85475r.class);
        }
    }

    /* renamed from: j */
    public final void m268590j() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C85470m c85470m = C85470m.f352782a;
            C85470m.m268555l(EnumC85483z.EXPLICIT);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: k */
    public final void m268591k(String eventName) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m268593m(eventName, null);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: l */
    public final void m268592l(String eventName, double valueToSum, Bundle parameters) {
        C85475r c85475r;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            c85475r = this;
            try {
                c85475r.m268594n(eventName, Double.valueOf(valueToSum), parameters, false, C30159f.m89995m());
            } catch (Throwable th4) {
                th = th4;
                C72602a.m228781b(th, c85475r);
            }
        } catch (Throwable th5) {
            th = th5;
            c85475r = this;
        }
    }

    /* renamed from: m */
    public final void m268593m(String eventName, Bundle parameters) {
        C85475r c85475r;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            c85475r = this;
            try {
                c85475r.m268594n(eventName, null, parameters, false, C30159f.m89995m());
            } catch (Throwable th4) {
                th = th4;
                C72602a.m228781b(th, c85475r);
            }
        } catch (Throwable th5) {
            th = th5;
            c85475r = this;
        }
    }

    /* renamed from: n */
    public final void m268594n(String eventName, Double valueToSum, Bundle parameters, boolean isImplicitlyLogged, UUID currentSessionId) {
        if (C72602a.m228783d(this) || eventName == null) {
            return;
        }
        try {
            if (eventName.length() == 0) {
                return;
            }
            C57576o c57576o = C57576o.f228872a;
            if (C57576o.m180006d("app_events_killswitch", C18749v.m49443m(), false)) {
                C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", eventName);
                return;
            }
            try {
                try {
                    INSTANCE.m268617q(new C85457d(this.contextName, eventName, valueToSum, parameters, isImplicitlyLogged, C30159f.m89996o(), currentSessionId), this.accessTokenAppId);
                } catch (JSONException e14) {
                    C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e14.toString());
                }
            } catch (FacebookException e15) {
                C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "AppEvents", "Invalid app event: %s", e15.toString());
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: o */
    public final void m268595o(String eventName, String buttonText) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", buttonText);
            m268593m(eventName, bundle);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: p */
    public final void m268596p(String eventName, Double valueToSum, Bundle parameters) {
        C85475r c85475r;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            c85475r = this;
            try {
                c85475r.m268594n(eventName, valueToSum, parameters, true, C30159f.m89995m());
            } catch (Throwable th4) {
                th = th4;
                C72602a.m228781b(th, c85475r);
            }
        } catch (Throwable th5) {
            th = th5;
            c85475r = this;
        }
    }

    /* renamed from: q */
    public final void m268597q(String eventName, BigDecimal purchaseAmount, Currency currency, Bundle parameters) {
        Throwable th4;
        C85475r c85475r;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (purchaseAmount == null || currency == null) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179928e0(f352800d, "purchaseAmount and currency cannot be null");
                return;
            }
            if (parameters == null) {
                try {
                    parameters = new Bundle();
                } catch (Throwable th5) {
                    th4 = th5;
                    c85475r = this;
                    C72602a.m228781b(th4, c85475r);
                }
            }
            Bundle bundle = parameters;
            try {
                bundle.putString("fb_currency", currency.getCurrencyCode());
                m268594n(eventName, Double.valueOf(purchaseAmount.doubleValue()), bundle, true, C30159f.m89995m());
            } catch (Throwable th6) {
                th = th6;
                c85475r = this;
                th4 = th;
                C72602a.m228781b(th4, c85475r);
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* renamed from: r */
    public final void m268598r(BigDecimal purchaseAmount, Currency currency, Bundle parameters) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C30162i.m90018c()) {
                Log.w(f352800d, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
            }
            m268599s(purchaseAmount, currency, parameters, false);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: s */
    public final void m268599s(BigDecimal purchaseAmount, Currency currency, Bundle parameters, boolean isImplicitlyLogged) {
        Throwable th4;
        C85475r c85475r;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (purchaseAmount == null) {
                INSTANCE.m268618r("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                INSTANCE.m268618r("currency cannot be null");
                return;
            }
            if (parameters == null) {
                parameters = new Bundle();
            }
            Bundle bundle = parameters;
            try {
                bundle.putString("fb_currency", currency.getCurrencyCode());
                c85475r = this;
                try {
                    c85475r.m268594n("fb_mobile_purchase", Double.valueOf(purchaseAmount.doubleValue()), bundle, isImplicitlyLogged, C30159f.m89995m());
                    INSTANCE.m268609g();
                } catch (Throwable th5) {
                    th = th5;
                    th4 = th;
                    C72602a.m228781b(th4, c85475r);
                }
            } catch (Throwable th6) {
                th = th6;
                c85475r = this;
            }
        } catch (Throwable th7) {
            th4 = th7;
            c85475r = this;
        }
    }

    /* renamed from: t */
    public final void m268600t(BigDecimal purchaseAmount, Currency currency, Bundle parameters) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m268599s(purchaseAmount, currency, parameters, true);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    public C85475r(Context context, String str, AccessToken accessToken) {
        this(C57569k0.m179951t(context), str, accessToken);
    }
}
