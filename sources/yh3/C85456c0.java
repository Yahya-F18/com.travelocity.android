package yh3;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18749v;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yh3.C85472o;

/* compiled from: InternalAppEventsLogger.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001,B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bB%\b\u0016\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0004\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b!\u0010\"J5\u0010#\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b)\u0010\u0015J\u0015\u0010*\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0013¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010.¨\u0006/"}, m122960d2 = {"Lyh3/c0;", "", "Lyh3/r;", "loggerImpl", "<init>", "(Lyh3/r;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "", "applicationId", "(Landroid/content/Context;Ljava/lang/String;)V", "activityName", "Lcom/facebook/AccessToken;", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/AccessToken;)V", "eventName", "Landroid/os/Bundle;", "parameters", "", "d", "(Ljava/lang/String;Landroid/os/Bundle;)V", "", "valueToSum", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;DLandroid/os/Bundle;)V", "Ljava/math/BigDecimal;", "purchaseAmount", "Ljava/util/Currency;", "currency", "j", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "e", "(Ljava/lang/String;Ljava/lang/String;)V", "i", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)V", "h", "(Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;)V", "g", "b", "(Landroid/os/Bundle;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lyh3/r;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.c0 */
/* loaded from: classes7.dex */
public final class C85456c0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C85475r loggerImpl;

    /* compiled from: InternalAppEventsLogger.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lyh3/c0$a;", "", "<init>", "()V", "Lyh3/o$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyh3/o$b;", "Ljava/util/concurrent/Executor;", "b", "()Ljava/util/concurrent/Executor;", "", "d", "()Ljava/lang/String;", "", "ud", "", "e", "(Ljava/util/Map;)V", "activityName", "applicationId", "Lcom/facebook/AccessToken;", "accessToken", "Lyh3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/AccessToken;)Lyh3/c0;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: yh3.c0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C85456c0 m268501a(@NotNull String activityName, String applicationId, AccessToken accessToken) {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            return new C85456c0(activityName, applicationId, accessToken);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final Executor m268502b() {
            return C85475r.INSTANCE.m268610h();
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final C85472o.b m268503c() {
            return C85475r.INSTANCE.m268612j();
        }

        @JvmStatic
        /* renamed from: d */
        public final String m268504d() {
            return C85475r.INSTANCE.m268614l();
        }

        @JvmStatic
        /* renamed from: e */
        public final void m268505e(@NotNull Map<String, String> ud4) {
            Intrinsics.checkNotNullParameter(ud4, "ud");
            C85464g0.m268538g(ud4);
        }

        public Companion() {
        }
    }

    public C85456c0(@NotNull C85475r loggerImpl) {
        Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        this.loggerImpl = loggerImpl;
    }

    /* renamed from: a */
    public final void m268491a() {
        this.loggerImpl.m268590j();
    }

    /* renamed from: b */
    public final void m268492b(@NotNull Bundle parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || C18749v.m49446p()) {
            this.loggerImpl.m268596p("fb_sdk_settings_changed", null, parameters);
        }
    }

    /* renamed from: c */
    public final void m268493c(String eventName, double valueToSum, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268592l(eventName, valueToSum, parameters);
        }
    }

    /* renamed from: d */
    public final void m268494d(String eventName, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268593m(eventName, parameters);
        }
    }

    /* renamed from: e */
    public final void m268495e(String eventName, String buttonText) {
        this.loggerImpl.m268595o(eventName, buttonText);
    }

    /* renamed from: f */
    public final void m268496f(String eventName) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268596p(eventName, null, null);
        }
    }

    /* renamed from: g */
    public final void m268497g(String eventName, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268596p(eventName, null, parameters);
        }
    }

    /* renamed from: h */
    public final void m268498h(String eventName, Double valueToSum, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268596p(eventName, valueToSum, parameters);
        }
    }

    /* renamed from: i */
    public final void m268499i(String eventName, BigDecimal purchaseAmount, Currency currency, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268597q(eventName, purchaseAmount, currency, parameters);
        }
    }

    /* renamed from: j */
    public final void m268500j(BigDecimal purchaseAmount, Currency currency, Bundle parameters) {
        if (C18749v.m49446p()) {
            this.loggerImpl.m268600t(purchaseAmount, currency, parameters);
        }
    }

    public C85456c0(Context context) {
        this(new C85475r(context, (String) null, (AccessToken) null));
    }

    public C85456c0(Context context, String str) {
        this(new C85475r(context, str, (AccessToken) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C85456c0(@NotNull String activityName, String str, AccessToken accessToken) {
        this(new C85475r(activityName, str, accessToken));
        Intrinsics.checkNotNullParameter(activityName, "activityName");
    }
}
