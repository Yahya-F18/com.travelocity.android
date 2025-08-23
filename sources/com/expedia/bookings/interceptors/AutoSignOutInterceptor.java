package com.expedia.bookings.interceptors;

import com.expedia.bookings.Apollo4MigrationInterceptorHelperKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.CookieParser;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mr3.InterfaceC53109a;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoSignOutInterceptor.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/AutoSignOutInterceptor;", "Lokhttp3/Interceptor;", "Lcom/expedia/bookings/utils/CookieParser;", "cookieParser", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/utils/CookieParser;Lmr3/a;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lmr3/a;Lmr3/a;)V", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "Lokhttp3/HttpUrl;", "url", "", "log", "(Ljava/lang/String;Lokhttp3/HttpUrl;)V", "Lcom/expedia/bookings/utils/CookieParser;", "Lmr3/a;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "", "authorizedOperations", "Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AutoSignOutInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final List<String> authorizedOperations;

    @NotNull
    private final CookieParser cookieParser;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    @NotNull
    private final InterfaceC53109a<IBaseUserStateManager> userStateManager;

    public AutoSignOutInterceptor(@NotNull CookieParser cookieParser, @NotNull InterfaceC53109a<IBaseUserStateManager> userStateManager, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(cookieParser, "cookieParser");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.cookieParser = cookieParser;
        this.userStateManager = userStateManager;
        this.pointOfSaleSource = pointOfSaleSource;
        this.tnLEvaluator = tnLEvaluator;
        this.systemEventLogger = systemEventLogger;
        this.authorizedOperations = C41062e.m123518e("OneKeyOnboarding");
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        Object obj = null;
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator.get(), TnLMVTValue.ONEKEYONBOARDING_AUTO_SIGN_OUT_ON_RECEIVING_EMPTY_SESSION_TOKEN, false, 2, null)) {
            HttpUrl httpUrlUrl = request.url();
            String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(request);
            if (operationNameOrThrow != null && !responseProceed.headers("Set-Cookie").isEmpty() && this.authorizedOperations.contains(operationNameOrThrow) && StringsKt.m130301U(httpUrlUrl.encodedPath(), "graphql", false, 2, null)) {
                String url = this.pointOfSaleSource.getPointOfSale().getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                if (StringsKt.m130301U(url, httpUrlUrl.host(), false, 2, null)) {
                    Iterator<T> it = this.cookieParser.parseAll(httpUrlUrl, responseProceed.headers()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Cookie cookie = (Cookie) next;
                        if (Intrinsics.m123810e(cookie.name(), "EG_SESSIONTOKEN") && cookie.value().length() == 0) {
                            obj = next;
                            break;
                        }
                    }
                    if (((Cookie) obj) != null) {
                        this.userStateManager.get().signOut("AutoSignOutInterceptor EG_SESSIONTOKEN Empty");
                        log(operationNameOrThrow, httpUrlUrl);
                    }
                }
            }
        }
        return responseProceed;
    }

    public final void log(@NotNull String operationName, @NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        Intrinsics.checkNotNullParameter(url, "url");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger.get(), new AutoSignOutEvent(), C41077t.m123594n(TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, operationName), TuplesKt.m122991a("url", url.getUrl())), null, 4, null);
    }
}
