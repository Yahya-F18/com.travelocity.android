package com.expedia.bookings.interceptors;

import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.appstatus.AppStatusProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineRequestHeaderApolloInterceptor.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;", "Lbb/a;", "Lcom/expedia/appstatus/AppStatusProvider;", "appStatusProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/appstatus/AppStatusProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lcom/expedia/appstatus/AppStatusProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OfflineRequestHeaderApolloInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final AppStatusProvider appStatusProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public OfflineRequestHeaderApolloInterceptor(@NotNull AppStatusProvider appStatusProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(appStatusProvider, "appStatusProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.appStatusProvider = appStatusProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C46467d.a<D> aVarM146381l = request.m146381l();
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ANALYTICS_HEADER_REQUEST_MODE, false, 2, null) && this.appStatusProvider.isAppInBackground()) {
            aVarM146381l.m146384c("x-request-mode", "background");
        }
        return chain.mo27580a(aVarM146381l.m146385d());
    }
}
