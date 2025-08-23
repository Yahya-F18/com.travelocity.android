package com.expedia.bookingservicing.changeBooking.flight.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ChangeYourFlightTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004*\u0001\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTrackingImpl;", "Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "Ltz2/v;", "bexTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "<init>", "(Ltz2/v;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "getTracking", "()Ltz2/v;", "Ltz2/v;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "com/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTrackingImpl$tracking$1", "tracking", "Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTrackingImpl$tracking$1;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChangeYourFlightTrackingImpl extends ChangeYourFlightTracking {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74590v bexTracking;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final ChangeYourFlightTrackingImpl$tracking$1 tracking;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTrackingImpl$tracking$1] */
    public ChangeYourFlightTrackingImpl(@NotNull InterfaceC74590v bexTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.bexTracking = bexTracking;
        this.pageIdentity = pageIdentity;
        this.tracking = new InterfaceC74590v() { // from class: com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTrackingImpl$tracking$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String str) {
                InterfaceC74590v.a.m234667a(this, event, str);
            }

            @Override // tz2.InterfaceC74590v
            @Deprecated
            public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                InterfaceC74590v.a.m234669c(this, event, str, str2);
            }

            @Override // tz2.InterfaceC74590v
            public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(properties, "properties");
                Map<String, String> mapM123598r = C41077t.m123598r(properties, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
                String strM53917x = new C19427e().m53917x(this.this$0.pageIdentity);
                if (strM53917x != null && strM53917x.length() != 0) {
                    mapM123598r = C41077t.m123598r(mapM123598r, new Pair(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, strM53917x));
                }
                this.this$0.bexTracking.trackEvent(eventName, linkName, eventType, mapM123598r);
            }
        };
    }

    @Override // com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracking;
    }
}
