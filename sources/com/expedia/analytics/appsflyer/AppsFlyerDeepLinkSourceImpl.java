package com.expedia.analytics.appsflyer;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerDeepLinkSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSourceImpl;", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "deepLinkValue", "", "updateState", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Law3/d0;", "_deeplinkFlow", "Law3/d0;", "Law3/i0;", "deeplinkFlow", "Law3/i0;", "getDeeplinkFlow", "()Law3/i0;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppsFlyerDeepLinkSourceImpl implements AppsFlyerDeepLinkSource {

    @NotNull
    private final InterfaceC5595d0<String> _deeplinkFlow;

    @NotNull
    private final InterfaceC5605i0<String> deeplinkFlow;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public AppsFlyerDeepLinkSourceImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._deeplinkFlow = interfaceC5595d0M25715b;
        this.deeplinkFlow = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    @Override // com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource
    @NotNull
    public InterfaceC5605i0<String> getDeeplinkFlow() {
        return this.deeplinkFlow;
    }

    @Override // com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource
    public void updateState(String deepLinkValue) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.APPS_FLYER_POC, false, 2, null)) {
            this._deeplinkFlow.mo25601h(deepLinkValue);
        } else {
            this._deeplinkFlow.mo25601h(null);
        }
    }
}
