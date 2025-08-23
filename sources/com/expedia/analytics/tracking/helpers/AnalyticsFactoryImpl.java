package com.expedia.analytics.tracking.helpers;

import com.expedia.analytics.tracking.LoggerProvider;
import com.expedia.analytics.tracking.uisPrime.LegacyUisPrimeAnalyticsProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/tracking/helpers/AnalyticsFactoryImpl;", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "uisPrimeService", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)V", "getAnalytics", "Lcom/expedia/analytics/tracking/helpers/AnalyticsProvider;", "type", "Lcom/expedia/analytics/tracking/helpers/TrackingProvidersEnum;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsFactoryImpl implements AnalyticsFactory {

    @NotNull
    private final UISPrimeService uisPrimeService;

    /* compiled from: AnalyticsFactoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackingProvidersEnum.values().length];
            try {
                iArr[TrackingProvidersEnum.UISPrime.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AnalyticsFactoryImpl(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        this.uisPrimeService = uisPrimeService;
    }

    @Override // com.expedia.analytics.tracking.helpers.AnalyticsFactory
    @NotNull
    public AnalyticsProvider getAnalytics(@NotNull TrackingProvidersEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return new LegacyUisPrimeAnalyticsProvider(this.uisPrimeService, new LoggerProvider());
        }
        throw new NoWhenBranchMatchedException();
    }
}
