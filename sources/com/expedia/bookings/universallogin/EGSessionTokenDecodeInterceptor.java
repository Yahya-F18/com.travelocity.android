package com.expedia.bookings.universallogin;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import mr3.InterfaceC53109a;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGSessionTokenDecodeInterceptor.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00120\u00112\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/EGSessionTokenDecodeInterceptor;", "Lokhttp3/Interceptor;", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lmr3/a;Lmr3/a;)V", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "", "logEvent", "(Lokhttp3/Request;)V", "", "getUpdatedCookieString", "(Lokhttp3/Request;)Ljava/lang/String;", "Lkotlin/Pair;", "", "getSessionTokenAndCookiesListFromRequestCookies", "(Lokhttp3/Request;)Lkotlin/Pair;", "", "shouldDecodeToken", "(Lokhttp3/Request;)Z", "requestString", "isStringUtf8Encoded", "(Ljava/lang/String;)Z", "requestToken", "decodeUtf8String", "(Ljava/lang/String;)Ljava/lang/String;", "extractSessionTokenFromRequest", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lmr3/a;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class EGSessionTokenDecodeInterceptor implements Interceptor {

    @NotNull
    private static final String COOKIE_HEADER = "Cookie";

    @NotNull
    private static final String EG_SESSIONTOKEN = "EG_SESSIONTOKEN";

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;
    public static final int $stable = 8;

    public EGSessionTokenDecodeInterceptor(@NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.tnLEvaluator = tnLEvaluator;
        this.systemEventLogger = systemEventLogger;
    }

    private final String decodeUtf8String(String requestToken) throws UnsupportedEncodingException {
        if (requestToken.length() == 0) {
            return requestToken;
        }
        try {
            String strDecode = URLDecoder.decode(requestToken, StandardCharsets.UTF_8.name());
            Intrinsics.m123812g(strDecode);
            return strDecode;
        } catch (Exception unused) {
            return requestToken;
        }
    }

    private final String extractSessionTokenFromRequest(Request request) {
        Pair<? extends String, ? extends String> next;
        String strM122971f;
        List listSplit$default;
        Object next2;
        List listSplit$default2;
        Iterator<Pair<? extends String, ? extends String>> it = request.headers().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(next.m122970e(), COOKIE_HEADER, true)) {
                break;
            }
        }
        Pair<? extends String, ? extends String> pair = next;
        if (pair != null && (strM122971f = pair.m122971f()) != null && (listSplit$default = StringsKt.split$default(strM122971f, new String[]{";"}, false, 0, 6, null)) != null) {
            Iterator it4 = listSplit$default.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (StringsKt.m130301U((String) next2, "EG_SESSIONTOKEN", false, 2, null)) {
                    break;
                }
            }
            String str = (String) next2;
            if (str != null && (listSplit$default2 = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null)) != null) {
                return (String) CollectionsKt.m123365x0(listSplit$default2, 1);
            }
        }
        return null;
    }

    private final Pair<String, List<String>> getSessionTokenAndCookiesListFromRequestCookies(Request request) {
        Pair<? extends String, ? extends String> next;
        Object next2;
        Iterator<Pair<? extends String, ? extends String>> it = request.headers().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(next.m122970e(), COOKIE_HEADER, true)) {
                break;
            }
        }
        Pair<? extends String, ? extends String> pair = next;
        if (pair == null) {
            return new Pair<>(null, null);
        }
        List listSplit$default = StringsKt.split$default(pair.m122971f(), new String[]{";"}, false, 0, 6, null);
        Iterator it4 = listSplit$default.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            if (StringsKt.m130301U((String) next2, "EG_SESSIONTOKEN", false, 2, null)) {
                break;
            }
        }
        String str = (String) next2;
        return str == null ? new Pair<>(null, null) : new Pair<>((String) CollectionsKt.m123365x0(StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null), 1), listSplit$default);
    }

    private final String getUpdatedCookieString(Request request) throws UnsupportedEncodingException {
        List<String> list;
        Pair<String, List<String>> sessionTokenAndCookiesListFromRequestCookies = getSessionTokenAndCookiesListFromRequestCookies(request);
        String strM122967a = sessionTokenAndCookiesListFromRequestCookies.m122967a();
        List<String> listM122968b = sessionTokenAndCookiesListFromRequestCookies.m122968b();
        if (strM122967a == null || strM122967a.length() == 0 || (list = listM122968b) == null || list.isEmpty()) {
            return null;
        }
        String strDecodeUtf8String = decodeUtf8String(strM122967a);
        StringBuilder sb4 = new StringBuilder();
        for (String str : listM122968b) {
            if (StringsKt.m130301U(str, "EG_SESSIONTOKEN", false, 2, null)) {
                sb4.append("EG_SESSIONTOKEN");
                sb4.append("=");
                sb4.append(strDecodeUtf8String);
            } else {
                sb4.append(str);
            }
            sb4.append(";");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean isStringUtf8Encoded(String requestString) {
        try {
            return !URLDecoder.decode(requestString, StandardCharsets.UTF_8.name()).equals(requestString);
        } catch (Exception unused) {
            return false;
        }
    }

    private final void logEvent(Request request) {
        if (TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnLEvaluator.get(), TnLMVTValue.LOG_EG_SESSION_TOKEN_ENCODING, false, 2, null)) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger.get(), new EGSessionTokenDecodeEvent(), C41076s.m123584f(TuplesKt.m122991a("url", request.url().getUrl())), null, 4, null);
        }
    }

    private final boolean shouldDecodeToken(Request request) {
        String strExtractSessionTokenFromRequest;
        if (!TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator.get(), TnLMVTValue.DECODE_EG_SESSION_TOKEN_FOR_OUTGOING_REQUESTS, false, 2, null) || (strExtractSessionTokenFromRequest = extractSessionTokenFromRequest(request)) == null || strExtractSessionTokenFromRequest.length() == 0) {
            return false;
        }
        return isStringUtf8Encoded(strExtractSessionTokenFromRequest);
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        String updatedCookieString;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (!shouldDecodeToken(request) || (updatedCookieString = getUpdatedCookieString(request)) == null) {
            return chain.proceed(request);
        }
        logEvent(request);
        return chain.proceed(request.newBuilder().header(COOKIE_HEADER, updatedCookieString).build());
    }
}
