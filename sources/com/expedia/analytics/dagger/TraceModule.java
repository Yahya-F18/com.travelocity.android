package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.analytics.tracking.trace.OneTrustTraceProviderImpl;
import com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TraceModule.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/dagger/TraceModule;", "", "<init>", "()V", "provideOneTrustTraceProviderImpl", "Lcom/expedia/analytics/tracking/trace/OneTrustTraceProviderImpl;", "bexTraceProvider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "providesOneTrustTrace", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustTraceProvider;", "impl", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TraceModule {

    @NotNull
    public static final TraceModule INSTANCE = new TraceModule();

    private TraceModule() {
    }

    @NotNull
    public final OneTrustTraceProviderImpl provideOneTrustTraceProviderImpl(@NotNull BexTraceProvider bexTraceProvider) {
        Intrinsics.checkNotNullParameter(bexTraceProvider, "bexTraceProvider");
        return new OneTrustTraceProviderImpl(bexTraceProvider);
    }

    @NotNull
    public final OneTrustTraceProvider providesOneTrustTrace(@NotNull OneTrustTraceProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
