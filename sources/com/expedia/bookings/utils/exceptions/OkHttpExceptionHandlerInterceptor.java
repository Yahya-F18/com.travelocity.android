package com.expedia.bookings.utils.exceptions;

import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OkHttpExceptionHandlerInterceptor.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J2\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/utils/exceptions/OkHttpExceptionHandlerInterceptor;", "Lokhttp3/Interceptor;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "<init>", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "logAndCreateResponse", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Request;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", "", "errorMessage", "", "createErrorResponse", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OkHttpExceptionHandlerInterceptor implements Interceptor {
    private static final int HTTP_BAD_GATEWAY = 502;
    private static final int HTTP_CLIENT_TIMEOUT = 408;

    @NotNull
    private final NonFatalLogger nonFatalLogger;
    public static final int $stable = 8;

    public OkHttpExceptionHandlerInterceptor(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        this.nonFatalLogger = nonFatalLogger;
    }

    private final Response createErrorResponse(Request request, Exception exception, int statusCode, String errorMessage) throws JSONException {
        String message;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", errorMessage);
        jSONObject.put(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, statusCode != HTTP_CLIENT_TIMEOUT ? statusCode != HTTP_BAD_GATEWAY ? "UNKNOWN_ERROR" : "NETWORK_ERROR" : Constants.NO_INTERNET_ERROR_CODE);
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "null";
        }
        jSONObject.put("details", message);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(statusCode).message(errorMessage).body(ResponseBody.INSTANCE.create(string, MediaType.INSTANCE.get(HttpConstants.ContentTypes.JSON))).build();
    }

    public static /* synthetic */ Response createErrorResponse$default(OkHttpExceptionHandlerInterceptor okHttpExceptionHandlerInterceptor, Request request, Exception exc, int i14, String str, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            str = "Unknown network error";
        }
        return okHttpExceptionHandlerInterceptor.createErrorResponse(request, exc, i14, str);
    }

    private final Response logAndCreateResponse(Request request, Exception exception, int statusCode, String errorMessage) {
        this.nonFatalLogger.logException(exception);
        Log.m41490e("ExceptionHandlerInterceptor", errorMessage + ": " + exception + " - url: " + request.url());
        return createErrorResponse(request, exception, statusCode, errorMessage);
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        OkHttpExceptionHandlerInterceptor okHttpExceptionHandlerInterceptor;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            Response responseProceed = chain.proceed(request);
            if (responseProceed.isSuccessful()) {
                return responseProceed;
            }
            responseProceed.close();
            okHttpExceptionHandlerInterceptor = this;
            try {
                return createErrorResponse$default(okHttpExceptionHandlerInterceptor, request, null, responseProceed.code(), null, 8, null);
            } catch (ConnectException e14) {
                e = e14;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_CLIENT_TIMEOUT, "Failed to connect to server");
            } catch (SocketTimeoutException e15) {
                e = e15;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_CLIENT_TIMEOUT, "Connection timed out");
            } catch (UnknownHostException e16) {
                e = e16;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_CLIENT_TIMEOUT, "No internet connection");
            } catch (SSLHandshakeException e17) {
                e = e17;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_BAD_GATEWAY, "SSL handshake failed");
            } catch (SSLProtocolException e18) {
                e = e18;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_BAD_GATEWAY, "SSL protocol error");
            } catch (StreamResetException e19) {
                e = e19;
                return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, e, HTTP_BAD_GATEWAY, "Connection reset");
            } catch (IOException e24) {
                e = e24;
                IOException iOException = e;
                String message = iOException.getMessage();
                if (message == null || !StringsKt.m130297S(message, "Canceled", true)) {
                    return okHttpExceptionHandlerInterceptor.logAndCreateResponse(request, iOException, HTTP_BAD_GATEWAY, "Network error");
                }
                Log.m41490e("ExceptionHandlerInterceptor", "Request canceled: " + request.url());
                return okHttpExceptionHandlerInterceptor.createErrorResponse(request, iOException, HTTP_BAD_GATEWAY, "Request canceled");
            }
        } catch (ConnectException e25) {
            e = e25;
            okHttpExceptionHandlerInterceptor = this;
        } catch (SocketTimeoutException e26) {
            e = e26;
            okHttpExceptionHandlerInterceptor = this;
        } catch (UnknownHostException e27) {
            e = e27;
            okHttpExceptionHandlerInterceptor = this;
        } catch (SSLHandshakeException e28) {
            e = e28;
            okHttpExceptionHandlerInterceptor = this;
        } catch (SSLProtocolException e29) {
            e = e29;
            okHttpExceptionHandlerInterceptor = this;
        } catch (StreamResetException e34) {
            e = e34;
            okHttpExceptionHandlerInterceptor = this;
        } catch (IOException e35) {
            e = e35;
            okHttpExceptionHandlerInterceptor = this;
        }
    }
}
