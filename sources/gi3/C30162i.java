package gi3;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import ei3.C24867i;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57576o;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import yh3.C85456c0;
import yh3.C85472o;

/* compiled from: AutomaticAnalyticsLogger.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\n \u001b*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001f¨\u0006!"}, m122960d2 = {"Lgi3/i;", "", "<init>", "()V", "", "d", "", "activityName", "", "timeSpentInSeconds", "e", "(Ljava/lang/String;J)V", "purchase", "skuDetails", "", "isSubscription", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lgi3/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lgi3/i$a;", "", "extraParameter", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lgi3/i$a;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Lyh3/c0;", "Lyh3/c0;", "internalAppEventsLogger", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.i */
/* loaded from: classes7.dex */
public final class C30162i {

    /* renamed from: a */
    @NotNull
    public static final C30162i f112676a = new C30162i();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C30162i.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C85456c0 internalAppEventsLogger = new C85456c0(C18749v.m49442l());

    /* compiled from: AutomaticAnalyticsLogger.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgi3/i$a;", "", "Ljava/math/BigDecimal;", "purchaseAmount", "Ljava/util/Currency;", "currency", "Landroid/os/Bundle;", "param", "<init>", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/math/BigDecimal;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/math/BigDecimal;", "setPurchaseAmount", "(Ljava/math/BigDecimal;)V", "b", "Ljava/util/Currency;", "()Ljava/util/Currency;", "setCurrency", "(Ljava/util/Currency;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "setParam", "(Landroid/os/Bundle;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: gi3.i$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public BigDecimal purchaseAmount;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Currency currency;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Bundle param;

        public a(@NotNull BigDecimal purchaseAmount, @NotNull Currency currency, @NotNull Bundle param) {
            Intrinsics.checkNotNullParameter(purchaseAmount, "purchaseAmount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(param, "param");
            this.purchaseAmount = purchaseAmount;
            this.currency = currency;
            this.param = param;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Bundle getParam() {
            return this.param;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final BigDecimal getPurchaseAmount() {
            return this.purchaseAmount;
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final boolean m90018c() {
        C57578p c57578pM180037f = C57583t.m180037f(C18749v.m49443m());
        return c57578pM180037f != null && C18749v.m49446p() && c57578pM180037f.getIAPAutomaticLoggingEnabled();
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m90019d() {
        Context contextM49442l = C18749v.m49442l();
        String strM49443m = C18749v.m49443m();
        if (C18749v.m49446p()) {
            if (contextM49442l instanceof Application) {
                C85472o.INSTANCE.m268573b((Application) contextM49442l, strM49443m);
            } else {
                Log.w(TAG, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m90020e(String activityName, long timeSpentInSeconds) {
        Context contextM49442l = C18749v.m49442l();
        C57578p c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
        if (c57578pM180042n == null || !c57578pM180042n.getAutomaticLoggingEnabled() || timeSpentInSeconds <= 0) {
            return;
        }
        C85456c0 c85456c0 = new C85456c0(contextM49442l);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", activityName);
        c85456c0.m268493c("fb_aa_time_spent_on_view", timeSpentInSeconds, bundle);
    }

    @JvmStatic
    /* renamed from: f */
    public static final void m90021f(@NotNull String purchase, @NotNull String skuDetails, boolean isSubscription) {
        a aVarM90022a;
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(skuDetails, "skuDetails");
        if (m90018c() && (aVarM90022a = f112676a.m90022a(purchase, skuDetails)) != null) {
            if (isSubscription) {
                C57576o c57576o = C57576o.f228872a;
                if (C57576o.m180006d("app_events_if_auto_log_subs", C18749v.m49443m(), false)) {
                    internalAppEventsLogger.m268499i(C24867i.f89170a.m73790m(skuDetails) ? "StartTrial" : "Subscribe", aVarM90022a.getPurchaseAmount(), aVarM90022a.getCurrency(), aVarM90022a.getParam());
                    return;
                }
            }
            internalAppEventsLogger.m268500j(aVarM90022a.getPurchaseAmount(), aVarM90022a.getCurrency(), aVarM90022a.getParam());
        }
    }

    /* renamed from: a */
    public final a m90022a(String purchase, String skuDetails) {
        return m90023b(purchase, skuDetails, new HashMap());
    }

    /* renamed from: b */
    public final a m90023b(String purchase, String skuDetails, Map<String, String> extraParameter) {
        try {
            JSONObject jSONObject = new JSONObject(purchase);
            JSONObject jSONObject2 = new JSONObject(skuDetails);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
            bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
            bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
            bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
            bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
            bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
            String strOptString = jSONObject2.optString("type");
            bundle.putCharSequence("fb_iap_product_type", strOptString);
            if (Intrinsics.m123810e(strOptString, "subs")) {
                bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
                Intrinsics.checkNotNullExpressionValue(introductoryPriceCycles, "introductoryPriceCycles");
                if (introductoryPriceCycles.length() != 0) {
                    bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                    bundle.putCharSequence("fb_intro_price_cycles", introductoryPriceCycles);
                }
            }
            for (Map.Entry<String, String> entry : extraParameter.entrySet()) {
                bundle.putCharSequence(entry.getKey(), entry.getValue());
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
            Intrinsics.checkNotNullExpressionValue(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
            return new a(bigDecimal, currency, bundle);
        } catch (JSONException e14) {
            Log.e(TAG, "Error parsing in-app subscription data.", e14);
            return null;
        }
    }
}
