package com.expedia.analytics.tracking.trace;

import com.expedia.analytics.tracking.trace.OneTrustTraceProviderImpl;
import com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTrustTraceProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/analytics/tracking/trace/OneTrustTraceProviderImpl;", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustTraceProvider;", "bexTraceProvider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "<init>", "(Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "oneTrustTraceProvider", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "getOneTrustTraceProvider", "()Lcom/expedia/analytics/tracking/trace/BexTrace;", "oneTrustTraceProvider$delegate", "Lkotlin/Lazy;", "startTrace", "", "stopTrace", "addError", GrowthMobileProviderImpl.MESSAGE, "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneTrustTraceProviderImpl implements OneTrustTraceProvider {

    @NotNull
    private final BexTraceProvider bexTraceProvider;

    /* renamed from: oneTrustTraceProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneTrustTraceProvider;

    public OneTrustTraceProviderImpl(@NotNull BexTraceProvider bexTraceProvider) {
        Intrinsics.checkNotNullParameter(bexTraceProvider, "bexTraceProvider");
        this.bexTraceProvider = bexTraceProvider;
        this.oneTrustTraceProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: l53.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OneTrustTraceProviderImpl.oneTrustTraceProvider_delegate$lambda$0(this.f171742d);
            }
        });
    }

    private final BexTrace getOneTrustTraceProvider() {
        return (BexTrace) this.oneTrustTraceProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BexTrace oneTrustTraceProvider_delegate$lambda$0(OneTrustTraceProviderImpl oneTrustTraceProviderImpl) {
        return oneTrustTraceProviderImpl.bexTraceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_ONE_TRUST_INIT);
    }

    @Override // com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider
    public void addError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BexTraceKt.addError(getOneTrustTraceProvider(), message);
    }

    @Override // com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider
    public void startTrace() {
        getOneTrustTraceProvider().start();
    }

    @Override // com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider
    public void stopTrace() {
        getOneTrustTraceProvider().stop();
    }
}
