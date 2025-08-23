package com.expedia.analytics.tracking.helpers;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackingBuilder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\r\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/analytics/tracking/helpers/TrackingBuilder;", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "Lcom/expedia/analytics/tracking/helpers/TrackingData;", "Lcom/expedia/analytics/tracking/helpers/TrackSource;", "analyticsFactory", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "<init>", "(Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;)V", "providers", "", "Lcom/expedia/analytics/tracking/helpers/TrackingProvidersEnum;", "trackingData", "", "usingProviders", "withData", "data", "track", "", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TrackingBuilder implements TrackingProviders, TrackingData, TrackSource {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AnalyticsFactory analyticsFactory;
    private List<? extends TrackingProvidersEnum> providers;
    private List<? extends Object> trackingData;

    /* compiled from: TrackingBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/tracking/helpers/TrackingBuilder$Companion;", "", "<init>", "()V", "getInstance", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "analyticsFactory", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TrackingProviders getInstance(@NotNull AnalyticsFactory analyticsFactory) {
            Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
            return new TrackingBuilder(analyticsFactory, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ TrackingBuilder(AnalyticsFactory analyticsFactory, DefaultConstructorMarker defaultConstructorMarker) {
        this(analyticsFactory);
    }

    @Override // com.expedia.analytics.tracking.helpers.TrackSource
    public void track() {
        List<? extends TrackingProvidersEnum> list = this.providers;
        if (list == null) {
            Intrinsics.m123828w("providers");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AnalyticsProvider analytics = this.analyticsFactory.getAnalytics((TrackingProvidersEnum) it.next());
            List<? extends Object> list2 = this.trackingData;
            if (list2 == null) {
                Intrinsics.m123828w("trackingData");
                list2 = null;
            }
            analytics.track(list2);
        }
    }

    @Override // com.expedia.analytics.tracking.helpers.TrackingProviders
    @NotNull
    public TrackingData usingProviders(@NotNull List<? extends TrackingProvidersEnum> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.providers = providers;
        return this;
    }

    @Override // com.expedia.analytics.tracking.helpers.TrackingData
    @NotNull
    public TrackSource withData(@NotNull List<? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.trackingData = data;
        return this;
    }

    private TrackingBuilder(AnalyticsFactory analyticsFactory) {
        this.analyticsFactory = analyticsFactory;
    }
}
