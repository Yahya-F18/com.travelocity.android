package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.AffirmClient;
import com.affirm.android.AffirmHttpRequest;
import com.affirm.android.AffirmTracker;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.CheckoutResponse;
import com.affirm.android.model.Merchant;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.money.Money;

/* loaded from: classes12.dex */
class CheckoutRequest implements AffirmRequest {
    private final String caas;
    private final int cardAuthWindow;

    @NonNull
    private final Checkout checkout;
    private Call checkoutCall;
    private final InnerCheckoutCallback checkoutCallback;
    private final C19427e gson;
    private final C19436n jsonParser;
    private final Money money;
    private final OkHttpClient okHttpClient;
    private final boolean useVCN;

    public class AffirmCheckoutRequest implements AffirmClient.AffirmApiRequest {
        public AffirmCheckoutRequest() {
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public C19435m body() {
            Integer numValueOf = CheckoutRequest.this.cardAuthWindow >= 0 ? Integer.valueOf(CheckoutRequest.this.cardAuthWindow) : null;
            C19435m toJsonObject = CheckoutRequest.this.parseToJsonObject(CheckoutRequest.this.useVCN ? Merchant.builder().setPublicApiKey(AffirmPlugins.get().publicKey()).setUseVcn(Boolean.TRUE).setName(AffirmPlugins.get().merchantName()).setCaas(CheckoutRequest.this.caas).setCardAuthWindow(numValueOf).build() : Merchant.builder().setPublicApiKey(AffirmPlugins.get().publicKey()).setConfirmationUrl("affirm://checkout/confirmed").setCancelUrl("affirm://checkout/cancelled").setName(AffirmPlugins.get().merchantName()).setCaas(CheckoutRequest.this.caas).setCardAuthWindow(numValueOf).build());
            toJsonObject.m53962A("user_confirmation_url_action", "GET");
            CheckoutRequest checkoutRequest = CheckoutRequest.this;
            C19435m toJsonObject2 = checkoutRequest.parseToJsonObject(checkoutRequest.checkout);
            if (CheckoutRequest.this.money != null) {
                toJsonObject2.m53975y("total", Integer.valueOf(AffirmUtils.decimalDollarsToIntegerCents(CheckoutRequest.this.money.m182435i())));
            }
            toJsonObject2.m53972u("merchant", toJsonObject);
            toJsonObject2.m53962A("api_version", "v2");
            C19435m c19435m = new C19435m();
            c19435m.m53962A(C20314k.a.f69542n, AffirmPlugins.get().locale());
            toJsonObject2.m53972u("meta", c19435m);
            C19435m c19435mM53967F = toJsonObject2.m53967F(Key.METADATA);
            if (c19435mM53967F == null) {
                c19435mM53967F = new C19435m();
            }
            c19435mM53967F.m53962A("platform_type", "Affirm Android SDK");
            c19435mM53967F.m53962A("platform_affirm", BuildConfig.VERSION_NAME);
            C19435m c19435m2 = new C19435m();
            c19435m2.m53972u("checkout", toJsonObject2);
            return c19435m2;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public Map<String, String> headers() {
            HashMap map = new HashMap();
            map.put("affirm-locale", AffirmPlugins.get().locale());
            map.put("country-code", AffirmPlugins.get().countryCode());
            return map;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public AffirmHttpRequest.Method method() {
            return AffirmHttpRequest.Method.POST;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public String url() {
            return AffirmHttpClient.getProtocol() + AffirmPlugins.get().checkoutUrl() + "/api/v2/checkout/";
        }
    }

    public CheckoutRequest(@NonNull Checkout checkout, InnerCheckoutCallback innerCheckoutCallback, String str, Money money, boolean z14, int i14) {
        this(null, checkout, innerCheckoutCallback, str, money, z14, i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorResponse(@NonNull AffirmException affirmException) {
        AffirmLog.m34692e(affirmException.toString());
        InnerCheckoutCallback innerCheckoutCallback = this.checkoutCallback;
        if (innerCheckoutCallback != null) {
            innerCheckoutCallback.onError(affirmException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C19435m parseToJsonObject(Object obj) {
        return this.jsonParser.m53979a(this.gson.m53917x(obj)).m53956k();
    }

    private void trackCheckout(AffirmCheckoutRequest affirmCheckoutRequest) {
        C19435m c19435mBody = affirmCheckoutRequest.body();
        if (c19435mBody == null) {
            c19435mBody = new C19435m();
        }
        c19435mBody.m53973v("useVCN", Boolean.valueOf(this.useVCN));
        if (this.useVCN) {
            AffirmTracker.track(AffirmTracker.TrackingEvent.VCN_CHECKOUT_CREATION_START, AffirmTracker.TrackingLevel.INFO, c19435mBody);
        } else {
            AffirmTracker.track(AffirmTracker.TrackingEvent.CHECKOUT_WEBVIEW_START, AffirmTracker.TrackingLevel.INFO, c19435mBody);
        }
    }

    @Override // com.affirm.android.AffirmRequest
    public void cancel() {
        Call call = this.checkoutCall;
        if (call != null) {
            call.cancel();
            this.checkoutCall = null;
        }
    }

    @Override // com.affirm.android.AffirmRequest
    public void create() {
        Call call = this.checkoutCall;
        if (call != null) {
            call.cancel();
        }
        AffirmCheckoutRequest affirmCheckoutRequest = new AffirmCheckoutRequest();
        trackCheckout(affirmCheckoutRequest);
        this.checkoutCall = AffirmClient.send(this.okHttpClient, affirmCheckoutRequest, new AffirmClient.AffirmListener<CheckoutResponse>() { // from class: com.affirm.android.CheckoutRequest.1
            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onFailure(AffirmException affirmException) {
                CheckoutRequest.this.handleErrorResponse(affirmException);
            }

            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onSuccess(CheckoutResponse checkoutResponse) {
                if (CheckoutRequest.this.checkoutCallback != null) {
                    CheckoutRequest.this.checkoutCallback.onSuccess(checkoutResponse);
                }
            }
        });
    }

    public CheckoutRequest(OkHttpClient okHttpClient, @NonNull Checkout checkout, InnerCheckoutCallback innerCheckoutCallback, String str, Money money, boolean z14, int i14) {
        this.jsonParser = new C19436n();
        this.gson = AffirmPlugins.get().gson();
        this.okHttpClient = okHttpClient;
        this.checkout = checkout;
        this.money = money;
        this.checkoutCallback = innerCheckoutCallback;
        this.caas = str;
        this.useVCN = z14;
        this.cardAuthWindow = i14;
    }
}
