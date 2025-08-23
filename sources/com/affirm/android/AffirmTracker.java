package com.affirm.android;

import android.os.Build;
import androidx.annotation.NonNull;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.Checkout;
import com.expedia.bookings.utils.BranchConstants;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.p063eg.clickstream.serde.Key;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes12.dex */
final class AffirmTracker {
    private static final AtomicInteger localLogCounter = new AtomicInteger();

    public enum TrackingEvent {
        CHECKOUT_CREATION_FAIL("Checkout creation failed"),
        CHECKOUT_CREATION_SUCCESS("Checkout creation success"),
        CHECKOUT_WEBVIEW_CLICK("Checkout webView click"),
        CHECKOUT_WEBVIEW_START("Checkout webView start"),
        CHECKOUT_WEBVIEW_SUCCESS("Checkout webView success"),
        CHECKOUT_WEBVIEW_FAIL("Checkout WebView failed"),
        VCN_CHECKOUT_CREATION_CLICK("Vcn Checkout creation click"),
        VCN_CHECKOUT_CREATION_START("Vcn Checkout creation start"),
        VCN_CHECKOUT_CREATION_FAIL("Vcn Checkout creation failed"),
        VCN_CHECKOUT_CREATION_SUCCESS("Vcn Checkout creation success"),
        VCN_CHECKOUT_WEBVIEW_SUCCESS("Vcn Checkout webView success"),
        VCN_CHECKOUT_WEBVIEW_FAIL("Vcn Checkout webView failed"),
        PREQUAL_WEBVIEW_FAIL("Prequal webView failed"),
        PRODUCT_WEBVIEW_FAIL("Product webView failed"),
        SITE_WEBVIEW_FAIL("Site webView failed"),
        NETWORK_ERROR("network error");

        private final String mName;

        TrackingEvent(String str) {
            this.mName = str;
        }
    }

    public enum TrackingLevel {
        INFO("info"),
        WARNING("warning"),
        ERROR("error");

        private final String level;

        TrackingLevel(String str) {
            this.level = str;
        }

        public String getLevel() {
            return this.level;
        }
    }

    private AffirmTracker() {
    }

    @NonNull
    public static C19435m addTrackingData(@NonNull String str, C19435m c19435m, @NonNull TrackingLevel trackingLevel) {
        C19427e c19427e = new C19427e();
        try {
            C19435m c19435m2 = c19435m == null ? new C19435m() : (C19435m) c19427e.m53906l(c19427e.m53918y(c19435m, C19435m.class), C19435m.class);
            fillTrackingData(str, c19435m2, trackingLevel);
            return c19435m2;
        } catch (JsonIOException | JsonSyntaxException unused) {
            return new C19435m();
        }
    }

    public static C19435m createTrackingCheckout(@NonNull Checkout checkout, String str, int i14, boolean z14) {
        C19435m c19435mM53956k = new C19436n().m53979a(AffirmPlugins.get().gson().m53917x(checkout)).m53956k();
        C19435m c19435m = new C19435m();
        c19435m.m53972u("checkout", c19435mM53956k);
        c19435m.m53962A("caas", str);
        c19435m.m53975y("cardAuthWindow", Integer.valueOf(i14));
        c19435m.m53973v("useVCN", Boolean.valueOf(z14));
        return c19435m;
    }

    public static C19435m createTrackingException(@NonNull AffirmException affirmException) {
        C19435m c19435m = new C19435m();
        c19435m.m53962A("error", affirmException.toString());
        return c19435m;
    }

    @NonNull
    public static C19435m createTrackingNetworkJsonObj(@NonNull Request request, Response response) {
        C19435m c19435m = new C19435m();
        c19435m.m53962A("url", request.url().getUrl());
        c19435m.m53962A("method", request.method());
        if (response == null) {
            c19435m.m53972u("status_code", null);
            c19435m.m53972u("X-Affirm-Request-Id", null);
            return c19435m;
        }
        Headers headers = response.headers();
        c19435m.m53975y("status_code", Integer.valueOf(response.code()));
        c19435m.m53962A("X-Affirm-Request-Id", headers.get("X-Affirm-Request-Id"));
        c19435m.m53962A("x-amz-cf-id", headers.get("x-amz-cf-id"));
        c19435m.m53962A("x-affirm-using-cdn", headers.get("x-affirm-using-cdn"));
        c19435m.m53962A("x-cache", headers.get("x-cache"));
        return c19435m;
    }

    public static void fillTrackingData(@NonNull String str, @NonNull C19435m c19435m, @NonNull TrackingLevel trackingLevel) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c19435m.m53975y("local_log_counter", Integer.valueOf(localLogCounter.getAndIncrement()));
        c19435m.m53975y("ts", Long.valueOf(jCurrentTimeMillis));
        c19435m.m53962A("app_id", "Android SDK");
        c19435m.m53962A("release", BuildConfig.VERSION_NAME);
        c19435m.m53975y("android_sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        c19435m.m53962A("device_name", Build.MODEL);
        c19435m.m53962A("merchant_key", AffirmPlugins.get().publicKey());
        c19435m.m53962A("environment", AffirmPlugins.get().environmentName().toLowerCase(Locale.getDefault()));
        c19435m.m53962A(Key.EVENT_NAME, str);
        c19435m.m53962A(BranchConstants.BRANCH_EVENT_LEVEL, trackingLevel.getLevel());
    }

    public static void track(@NonNull TrackingEvent trackingEvent, @NonNull TrackingLevel trackingLevel, C19435m c19435m) {
        new TrackerRequest(addTrackingData(trackingEvent.mName, c19435m, trackingLevel)).create();
    }
}
