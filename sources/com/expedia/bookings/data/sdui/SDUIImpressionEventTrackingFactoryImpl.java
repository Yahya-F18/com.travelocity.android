package com.expedia.bookings.data.sdui;

import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIImpressionEventTrackingFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTrackingFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTrackingFactory;", "<init>", "()V", "Lke/n;", "clientSideImpressionEventAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "createImpressionEventTracking", "(Lke/n;)Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIImpressionEventTrackingFactoryImpl implements SDUIImpressionEventTrackingFactory {
    @Override // com.expedia.bookings.data.sdui.SDUIImpressionEventTrackingFactory
    @NotNull
    public SDUIImpressionEventTracking createImpressionEventTracking(@NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
        String event = clientSideImpressionEventAnalytics.getEvent();
        String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
        String linkName = clientSideImpressionEventAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new SDUIImpressionEventTracking(event, referrerId, linkName);
    }
}
