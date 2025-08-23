package fu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q50.ERTripsAlbumCardFragment;

/* compiled from: TripsEventRecommendationData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lq50/a;", "Lfu2/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq50/a;)Lfu2/b0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fu2.c0 */
/* loaded from: classes2.dex */
public final class C28025c0 {
    @NotNull
    /* renamed from: a */
    public static final TripsEventRecommendationData m83452a(@NotNull ERTripsAlbumCardFragment eRTripsAlbumCardFragment) {
        Intrinsics.checkNotNullParameter(eRTripsAlbumCardFragment, "<this>");
        ERTripsAlbumCardFragment.Image image = eRTripsAlbumCardFragment.getImage();
        return new TripsEventRecommendationData(image != null ? image.getUrl() : null, eRTripsAlbumCardFragment.getPrimary(), eRTripsAlbumCardFragment.m193238h(), eRTripsAlbumCardFragment.getImpressionTracking().getClientSideAnalytics(), eRTripsAlbumCardFragment.getAction().getAnalytics().getClientSideAnalytics(), eRTripsAlbumCardFragment.getAccessibility(), new Action(eRTripsAlbumCardFragment.getAction().getResource().getValue(), eRTripsAlbumCardFragment.getAction().getTarget()));
    }
}
