package com.expedia.bookings.data.sdui;

import ke.ClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.jt0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;

/* compiled from: SDUIImpressionAnalyticsFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalyticsFactory;", "uisPrimeAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalyticsFactory;", "clickstreamAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalyticsFactory;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalyticsFactory;)V", "Ls30/h;", "impressionAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "create", "(Ls30/h;)Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIImpressionAnalyticsFactoryImpl implements SDUIImpressionAnalyticsFactory {

    @NotNull
    private final SDUIClickstreamAnalyticsFactory clickstreamAnalyticsFactory;

    @NotNull
    private final SDUIImpressionUISPrimeAnalyticsFactory uisPrimeAnalyticsFactory;

    public SDUIImpressionAnalyticsFactoryImpl(@NotNull SDUIImpressionUISPrimeAnalyticsFactory uisPrimeAnalyticsFactory, @NotNull SDUIClickstreamAnalyticsFactory clickstreamAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(uisPrimeAnalyticsFactory, "uisPrimeAnalyticsFactory");
        Intrinsics.checkNotNullParameter(clickstreamAnalyticsFactory, "clickstreamAnalyticsFactory");
        this.uisPrimeAnalyticsFactory = uisPrimeAnalyticsFactory;
        this.clickstreamAnalyticsFactory = clickstreamAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory
    public SDUIImpressionAnalytics create(@NotNull ClientSideImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics = impressionAnalytics.getUisPrimeAnalytics();
        ClientSideImpressionAnalytics.ClickstreamAnalytics clickstreamAnalytics = impressionAnalytics.getClickstreamAnalytics();
        ClickstreamAnalytics clickstreamAnalytics2 = clickstreamAnalytics != null ? clickstreamAnalytics.getClickstreamAnalytics() : null;
        if (uisPrimeAnalytics != null) {
            vr0 eventType = uisPrimeAnalytics.getEventType();
            if (eventType == null || eventType == vr0.f205002i) {
                return null;
            }
            return new SDUIImpressionAnalytics(eventType.getRawValue(), null, this.uisPrimeAnalyticsFactory.create(uisPrimeAnalytics), clickstreamAnalytics2 != null ? this.clickstreamAnalyticsFactory.create(clickstreamAnalytics2) : null);
        }
        jt0 name = impressionAnalytics.getName();
        if (name == null || name == jt0.f193870Q0) {
            return null;
        }
        return new SDUIImpressionAnalytics(name.getRawValue(), impressionAnalytics.getValue(), null, clickstreamAnalytics2 != null ? this.clickstreamAnalyticsFactory.create(clickstreamAnalytics2) : null);
    }
}
