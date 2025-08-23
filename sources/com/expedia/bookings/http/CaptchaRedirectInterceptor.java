package com.expedia.bookings.http;

import android.content.Context;
import com.expedia.analytics.tracking.uisPrime.UisPrimeConstantsKt;
import com.expedia.bookings.captcha.AndroidFileReadWriteTools;
import com.expedia.bookings.captcha.CaptchaWebViewActivity;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mr3.InterfaceC53109a;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: CaptchaRedirectInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;", "Lokhttp3/Interceptor;", "Lcom/expedia/bookings/http/CaptchaWebViewActivityLauncher;", "captchaWebViewActivityLauncher", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/http/CaptchaWebViewActivityLauncher;Landroid/content/Context;Lcom/expedia/bookings/services/NonFatalLogger;Lmr3/a;)V", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "", "showCaptcha", "(Lokhttp3/Request;)V", "", "shouldExcludePath", "(Lokhttp3/Request;)Z", "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "showResponseBody", "(Lokhttp3/Request;Lokhttp3/Response;)V", "shouldUseArkoseCaptcha", "()Z", "", "arkoseUrl", "(Lokhttp3/Request;)Ljava/lang/String;", "host", "convertHostIfNeeded", "(Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lcom/expedia/bookings/http/CaptchaWebViewActivityLauncher;", "Landroid/content/Context;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lmr3/a;", "", "arkoseCaptchaAllowList", "Ljava/util/List;", "defaultCaptchaAllowList", "excludedSubDomains", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CaptchaRedirectInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final List<String> arkoseCaptchaAllowList;

    @NotNull
    private final CaptchaWebViewActivityLauncher captchaWebViewActivityLauncher;

    @NotNull
    private final Context context;

    @NotNull
    private final List<String> defaultCaptchaAllowList;

    @NotNull
    private final List<String> excludedSubDomains;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    public CaptchaRedirectInterceptor(@NotNull CaptchaWebViewActivityLauncher captchaWebViewActivityLauncher, @NotNull Context context, @NotNull NonFatalLogger nonFatalLogger, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator) {
        Intrinsics.checkNotNullParameter(captchaWebViewActivityLauncher, "captchaWebViewActivityLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.captchaWebViewActivityLauncher = captchaWebViewActivityLauncher;
        this.context = context;
        this.nonFatalLogger = nonFatalLogger;
        this.tnLEvaluator = tnLEvaluator;
        this.arkoseCaptchaAllowList = C41063f.m123530q("api/user/sign-in", "api/user/profile", "api/bucketing/", "api/config/feature");
        this.defaultCaptchaAllowList = C41063f.m123530q("/m/api/report/systemEvent", UisPrimeConstantsKt.UIS_PRIME_ENDPOINT, "/api/bucketing/", "/expediaglobaldev", "/sponsoredcontent/events", "/targeting-service/v3/adinfo", "/cl/", "/graphql");
        this.excludedSubDomains = C41062e.m123518e("apim");
    }

    private final String arkoseUrl(Request request) {
        return request.url().scheme() + "://" + convertHostIfNeeded(request.url().host()) + "/botOrNot/arkose-challenge";
    }

    private final String convertHostIfNeeded(String host) {
        List listSplit$default = StringsKt.split$default(host, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        return CollectionsKt.m123339k0(this.excludedSubDomains, CollectionsKt.firstOrNull(listSplit$default)) ? CollectionsKt.m123302E0(CollectionsKt.m123338j1(listSplit$default, listSplit$default.size() - 1), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null) : host;
    }

    private final boolean shouldExcludePath(Request request) {
        if (!shouldUseArkoseCaptcha()) {
            return this.defaultCaptchaAllowList.contains(request.url().encodedPath());
        }
        List<String> list = this.arkoseCaptchaAllowList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.m130301U(request.url().encodedPath(), (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldUseArkoseCaptcha() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator.get(), TnLMVTValue.ARKOSE_CAPTCHA_WEBVIEW, false, 2, null);
    }

    private final void showCaptcha(Request request) {
        CaptchaWebViewActivityLauncher captchaWebViewActivityLauncher = this.captchaWebViewActivityLauncher;
        captchaWebViewActivityLauncher.startCaptchaWebViewActivity(captchaWebViewActivityLauncher.getCaptchaIntent(arkoseUrl(request)));
    }

    private final void showResponseBody(Request request, Response response) {
        Request request2;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        HttpUrl httpUrlUrl = request.url();
        builder.scheme(httpUrlUrl.scheme());
        builder.host(httpUrlUrl.host());
        Response responseNetworkResponse = response.networkResponse();
        String strValueOf = String.valueOf((responseNetworkResponse == null || (request2 = responseNetworkResponse.request()) == null) ? null : request2.url());
        String url = builder.build().getUrl();
        ResponseBody responseBodyBody = response.body();
        byte[] bArrBytes = responseBodyBody != null ? responseBodyBody.bytes() : null;
        if (bArrBytes != null) {
            this.nonFatalLogger.logException(new Exception("CaptchaRedirectInterceptor: " + httpUrlUrl.encodedPath()));
            String str = new String(bArrBytes, Charsets.UTF_8);
            if (str.length() > 0) {
                this.context.startActivity(new CaptchaWebViewActivity.IntentBuilder(this.context, strValueOf, str, url, new AndroidFileReadWriteTools(this.context)).getIntent());
            }
        }
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (shouldExcludePath(request) || responseProceed.code() != 429) {
            return responseProceed;
        }
        if (shouldUseArkoseCaptcha()) {
            showCaptcha(request);
            return responseProceed;
        }
        showResponseBody(request, responseProceed);
        return responseProceed;
    }
}
