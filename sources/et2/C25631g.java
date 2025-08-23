package et2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f50.TripsUIBabyQuipCarouselItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BabyQuipCarouselCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lf50/g;", "Let2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf50/g;)Let2/f;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: et2.g */
/* loaded from: classes2.dex */
public final class C25631g {
    @NotNull
    /* renamed from: a */
    public static final BabyQuipCarouselCardData m76193a(@NotNull TripsUIBabyQuipCarouselItem tripsUIBabyQuipCarouselItem) {
        Intrinsics.checkNotNullParameter(tripsUIBabyQuipCarouselItem, "<this>");
        return new BabyQuipCarouselCardData(new Image(tripsUIBabyQuipCarouselItem.getImage().getUrl(), tripsUIBabyQuipCarouselItem.getImage().getDescription()), tripsUIBabyQuipCarouselItem.getPrimary(), tripsUIBabyQuipCarouselItem.m78546f(), tripsUIBabyQuipCarouselItem.getConsentSheet().getTripsUIThirdPartyConsentSheet(), tripsUIBabyQuipCarouselItem.getAnalytics().getTripsUIClickstreamAnalytics(), tripsUIBabyQuipCarouselItem.getAccessibility());
    }
}
