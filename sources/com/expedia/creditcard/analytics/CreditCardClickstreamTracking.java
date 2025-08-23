package com.expedia.creditcard.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: CreditCardClickstreamTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardClickstreamTracking;", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;", "event", "", "trackEvent", "(Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;)V", "Ltz2/v;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardClickstreamTracking implements CreditCardAnalyticsTracking {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74590v tracking;

    public CreditCardClickstreamTracking(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    @Override // com.expedia.creditcard.analytics.CreditCardAnalyticsTracking
    public void trackEvent(@NotNull CreditCardTrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC74590v.a.m234668b(this.tracking, CreditCardClickstreamEventProvider.INSTANCE.getTrackingEvent(event), null, 2, null);
    }
}
