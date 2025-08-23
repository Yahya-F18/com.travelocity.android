package j62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UITertiaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p819zq.NearbyAirportStandardMessagingCardFragment;

/* compiled from: NearbyAirportsCardData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lj62/a;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj62/a;)Lke/l;", "Lzq/j1$a;", "b", "(Lzq/j1$a;)Lke/l;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j62.b */
/* loaded from: classes19.dex */
public final class C36178b {
    /* renamed from: a */
    public static final ClientSideAnalytics m108239a(@NotNull NearbyAirportsCardData nearbyAirportsCardData) {
        Intrinsics.checkNotNullParameter(nearbyAirportsCardData, "<this>");
        NearbyAirportStandardMessagingCardFragment.ImpressionTracking impressionTracking = nearbyAirportsCardData.getStandardMessagingCard().getImpressionTracking();
        if (impressionTracking != null) {
            return impressionTracking.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m108240b(@NotNull NearbyAirportStandardMessagingCardFragment.Button button) {
        UITertiaryButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(button, "<this>");
        UITertiaryButton uITertiaryButton = button.getUITertiaryButton();
        if (uITertiaryButton == null || (analytics = uITertiaryButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }
}
