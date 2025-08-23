package com.expedia.bookings.universallogin;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.CookieParser;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginCookieInterceptor.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginCookieInterceptor;", "Lokhttp3/Interceptor;", "Lcom/expedia/bookings/utils/CookieParser;", "cookieParser", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "ulCookiesProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/utils/CookieParser;Lcom/expedia/bookings/universallogin/ULCookiesProvider;Lmr3/a;)V", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lcom/expedia/bookings/utils/CookieParser;", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "Lmr3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginCookieInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final CookieParser cookieParser;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    @NotNull
    private final ULCookiesProvider ulCookiesProvider;

    public UniversalLoginCookieInterceptor(@NotNull CookieParser cookieParser, @NotNull ULCookiesProvider ulCookiesProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator) {
        Intrinsics.checkNotNullParameter(cookieParser, "cookieParser");
        Intrinsics.checkNotNullParameter(ulCookiesProvider, "ulCookiesProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.cookieParser = cookieParser;
        this.ulCookiesProvider = ulCookiesProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (!TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator.get(), TnLMVTValue.SHOW_SMS_OTP_PART_3, false, 2, null) && !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator.get(), TnLMVTValue.UL_MIGRATION_TO_SHARED_UI_ANDROID, false, 2, null)) {
            return responseProceed;
        }
        HttpUrl httpUrlUrl = request.url();
        if (!responseProceed.headers("Set-Cookie").isEmpty()) {
            this.ulCookiesProvider.setCookies(this.cookieParser.parseAll(httpUrlUrl, responseProceed.headers()));
        }
        return responseProceed;
    }
}
