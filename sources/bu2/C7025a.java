package bu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import t50.TripsUIToast;

/* compiled from: TripsUIToastExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lt50/r4;", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt50/r4;)Lke/n;", "clientSideImpressionEventAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bu2.a */
/* loaded from: classes2.dex */
public final class C7025a {
    /* renamed from: a */
    public static final ClientSideImpressionEventAnalytics m30038a(TripsUIToast tripsUIToast) {
        TripsUIToast.Analytics analytics;
        if (tripsUIToast == null || (analytics = tripsUIToast.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideImpressionEventAnalytics();
    }
}
