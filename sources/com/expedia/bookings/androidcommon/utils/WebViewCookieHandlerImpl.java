package com.expedia.bookings.androidcommon.utils;

import android.webkit.CookieManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewCookieHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandlerImpl;", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "loadNativeAppCookieToCookieManagerIfEnabled", "", "checkNativeAppCookie", "", "setNativeAppCookie", "urlString", "", "nativeAppCookie", "addNativeAppCookieToBaseDomain", "url", CookieManagementEvent.COOKIE_VALUE, "dropSubdomain", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class WebViewCookieHandlerImpl implements WebViewCookieHandler {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public WebViewCookieHandlerImpl(@NotNull EndpointProviderInterface endPointProvider, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.endPointProvider = endPointProvider;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    public final void addNativeAppCookieToBaseDomain(@NotNull String url, @NotNull String cookieValue) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookieValue, "cookieValue");
        String strDropSubdomain = dropSubdomain(url);
        if (Intrinsics.m123810e(url, strDropSubdomain)) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.getDefault(), "%s=%s; domain=%s;", Arrays.copyOf(new Object[]{"nativeApp", cookieValue, strDropSubdomain}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        setNativeAppCookie(strDropSubdomain, str);
    }

    @NotNull
    public final String dropSubdomain(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List listSplit$default = StringsKt.split$default(url, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        return listSplit$default.size() <= 2 ? url : CollectionsKt.m123302E0(CollectionsKt.m123343m0(listSplit$default, 1), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewCookieHandler
    public void loadNativeAppCookieToCookieManagerIfEnabled(boolean checkNativeAppCookie) throws UnsupportedEncodingException {
        String str;
        boolean z14 = checkNativeAppCookie && this.productFlavourFeatureConfig.isHcomBrand();
        String strD0 = StringsKt.m130280D0(this.endPointProvider.getDomainUrl(), "www.");
        if (z14) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str2 = String.format(Locale.getDefault(), "os=%s", Arrays.copyOf(new Object[]{"Android"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = URLEncoder.encode(str2, StandardCharsets.UTF_8.toString()) + "%7C21480000";
            str = String.format(Locale.getDefault(), "%s=%s; domain=%s;", Arrays.copyOf(new Object[]{"nativeApp", str3, strD0}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            addNativeAppCookieToBaseDomain(strD0, str3);
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f160334a;
            str = String.format(Locale.getDefault(), "%s=%s; domain=%s; expires=%s;", Arrays.copyOf(new Object[]{"nativeApp", "", strD0, "Sat, 1 Jan 2000 12:00:00 UTC"}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        setNativeAppCookie(strD0, str);
    }

    public final void setNativeAppCookie(@NotNull String urlString, @NotNull String nativeAppCookie) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(nativeAppCookie, "nativeAppCookie");
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            if (cookieManager != null) {
                cookieManager.setCookie(urlString, nativeAppCookie);
            }
        } catch (Exception e14) {
            com.expedia.bookings.platformfeatures.Log.m41490e("CookieManager.getInstance()", e14.toString());
        }
    }
}
