package com.expedia.bookings.utils.exceptions;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApolloExceptionHandlerInterceptor.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0011\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/utils/exceptions/ApolloExceptionHandlerInterceptor;", "Lbb/a;", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "<init>", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "", "exception", "Lma/e;", "logAndCreateResponse", "(Lma/d;Ljava/lang/Throwable;)Lma/e;", "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lcom/expedia/bookings/services/NonFatalLogger;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ApolloExceptionHandlerInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    public ApolloExceptionHandlerInterceptor(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        this.nonFatalLogger = nonFatalLogger;
    }

    private final <D extends InterfaceC46502u0.a> C46469e<D> logAndCreateResponse(C46467d<D> request, Throwable exception) throws JSONException {
        this.nonFatalLogger.logException(exception);
        Log.m41490e("ApolloExceptionHandlerInterceptor", exception.getMessage() + ": " + exception + " - operation: " + request.m146376g().name());
        String strValueOf = exception instanceof ApolloHttpException ? String.valueOf(((ApolloHttpException) exception).getStatusCode()) : "";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exception", exception);
        jSONObject.put(GrowthMobileProviderImpl.MESSAGE, exception.getMessage());
        jSONObject.put(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, strValueOf);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C46469e.a(request.m146376g(), request.getRequestUuid()).m146413d(C41062e.m123518e(new Error.a(string).m146427a())).m146412c(null).m146416g(true).m146411b();
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            return chain.mo27580a(request);
        } catch (Exception e14) {
            return C5608k.m25661L(this.logAndCreateResponse(request, e14));
        }
    }
}
