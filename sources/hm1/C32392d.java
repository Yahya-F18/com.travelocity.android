package hm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lwr/m5;", "Lke/l;", "b", "(Lwr/m5;)Lke/l;", "Llq/q2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq/q2;)Lke/l;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm1.d */
/* loaded from: classes18.dex */
public final class C32392d {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m95935a(@NotNull FlightsAnalytics flightsAnalytics) {
        Intrinsics.checkNotNullParameter(flightsAnalytics, "<this>");
        return new ClientSideAnalytics(flightsAnalytics.getLinkName(), flightsAnalytics.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m95936b(@NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "<this>");
        return new ClientSideAnalytics(flightsClientSideAnalyticsFragment.getLinkName(), flightsClientSideAnalyticsFragment.getReferrerId(), flightsClientSideAnalyticsFragment.getEventType());
    }
}
