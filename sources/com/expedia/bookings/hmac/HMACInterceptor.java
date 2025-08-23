package com.expedia.bookings.hmac;

import com.expedia.bookings.extensions.RequestExtensionsKt;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.CurrentDomainSource;
import com.expedia.bookings.utils.DateTimeSource;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import mr3.InterfaceC53109a;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: HMACInterceptor.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/hmac/HMACInterceptor;", "Lokhttp3/Interceptor;", "", "username", "storedKey", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/hmac/SaltSource;", "saltSource", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "currentDomainSource", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "eventLogger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/hmac/SaltSource;Lcom/expedia/bookings/utils/CurrentDomainSource;Lmr3/a;)V", "Lokhttp3/Request;", "originalRequest", "", "shouldNotSignRequest", "(Lokhttp3/Request;)Z", "getXDate", "()Ljava/lang/String;", "Lokhttp3/HttpUrl;", "url", "method", "date", "salt", "getAuthorizationHeaderValue", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "unObfuscateKey", "(Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Ljava/lang/String;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/hmac/SaltSource;", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "Lmr3/a;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HMACInterceptor implements Interceptor {

    @NotNull
    private final CurrentDomainSource currentDomainSource;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> eventLogger;

    @NotNull
    private final SaltSource saltSource;

    @NotNull
    private final String storedKey;

    @NotNull
    private final String username;

    public HMACInterceptor(@NotNull String username, @NotNull String storedKey, @NotNull DateTimeSource dateTimeSource, @NotNull SaltSource saltSource, @NotNull CurrentDomainSource currentDomainSource, @NotNull InterfaceC53109a<SystemEventLogger> eventLogger) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(storedKey, "storedKey");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(saltSource, "saltSource");
        Intrinsics.checkNotNullParameter(currentDomainSource, "currentDomainSource");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.username = username;
        this.storedKey = storedKey;
        this.dateTimeSource = dateTimeSource;
        this.saltSource = saltSource;
        this.currentDomainSource = currentDomainSource;
        this.eventLogger = eventLogger;
    }

    private final String getAuthorizationHeaderValue(HttpUrl url, String method, String date, String salt, String storedKey, String username) {
        String strEncodedPath = url.encodedPath();
        String strEncodedQuery = url.encodedQuery();
        if (strEncodedQuery != null) {
            strEncodedPath = ((Object) strEncodedPath) + "?" + strEncodedQuery;
        }
        String strTryCreateHmac = HMACUtil.INSTANCE.tryCreateHmac(unObfuscateKey(storedKey), (method + " " + ((Object) strEncodedPath) + " HTTP/1.1") + "\nx-date: " + date + "\nsalt: " + salt, this.eventLogger);
        if (StringsKt.m130339n0(strTryCreateHmac)) {
            return "";
        }
        return "hmac username=\"" + username + "\",algorithm=\"hmac-sha256\",headers=\"request-line x-date salt\",signature=\"" + strTryCreateHmac + "\"";
    }

    private final String getXDate() {
        String str = ZonedDateTime.ofInstant(this.dateTimeSource.instant(), ZoneId.of("GMT")).format(DateTimeFormatter.RFC_1123_DATE_TIME);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final boolean shouldNotSignRequest(Request originalRequest) {
        return !RequestExtensionsKt.destinedForExpediaDomain(originalRequest, this.currentDomainSource) || RequestExtensionsKt.destinedForMediaDomain(originalRequest);
    }

    private final String unObfuscateKey(String storedKey) {
        StringBuilder sb4 = new StringBuilder();
        String string = C41407m.m130427F1(storedKey).toString();
        int length = string.length();
        for (int i14 = 0; i14 < length; i14++) {
            sb4.append((char) (string.charAt(i14) ^ 28));
        }
        String string2 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (shouldNotSignRequest(request)) {
            return chain.proceed(request);
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        String xDate = getXDate();
        String strSalt = this.saltSource.salt(16);
        builderNewBuilder.addHeader(HttpConstants.Headers.AUTHORIZATION, getAuthorizationHeaderValue(request.url(), request.method(), xDate, strSalt, this.storedKey, this.username));
        builderNewBuilder.addHeader("x-date", xDate);
        builderNewBuilder.addHeader("salt", strSalt);
        return chain.proceed(builderNewBuilder.build());
    }
}
