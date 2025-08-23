package db2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o50.SharedUIAndroid_EventsRecommendationQuery;
import org.jetbrains.annotations.NotNull;
import q50.ERTripsCarouselFragment;

/* compiled from: EventsRecommendationExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lo50/a$f;", "Lke/l;", "b", "(Lo50/a$f;)Lke/l;", "Lke/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/s3;)Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "", "d", "(Lo50/a$f;)Ljava/lang/String;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db2.d */
/* loaded from: classes19.dex */
public final class C21541d {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m63273a(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        return uiLinkAction.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m63274b(@NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation) {
        SharedUIAndroid_EventsRecommendationQuery.Carousel carousel;
        ERTripsCarouselFragment eRTripsCarouselFragment;
        ERTripsCarouselFragment.Analytics2 analytics;
        Intrinsics.checkNotNullParameter(eventsRecommendation, "<this>");
        SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel albumCarousel = eventsRecommendation.getAlbumCarousel();
        if (albumCarousel == null || (carousel = albumCarousel.getCarousel()) == null || (eRTripsCarouselFragment = carousel.getERTripsCarouselFragment()) == null || (analytics = eRTripsCarouselFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m63275c(@NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation) {
        SharedUIAndroid_EventsRecommendationQuery.Carousel carousel;
        ERTripsCarouselFragment eRTripsCarouselFragment;
        ERTripsCarouselFragment.PrevButton prevButton;
        ERTripsCarouselFragment.Analytics1 analytics;
        Intrinsics.checkNotNullParameter(eventsRecommendation, "<this>");
        SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel albumCarousel = eventsRecommendation.getAlbumCarousel();
        if (albumCarousel == null || (carousel = albumCarousel.getCarousel()) == null || (eRTripsCarouselFragment = carousel.getERTripsCarouselFragment()) == null || (prevButton = eRTripsCarouselFragment.getPrevButton()) == null || (analytics = prevButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final String m63276d(@NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation) {
        Intrinsics.checkNotNullParameter(eventsRecommendation, "<this>");
        return eventsRecommendation.getSeeAllEventsCta().getTripsUILinkButton().getButton().getTripsUIButton().getAccessibility();
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m63277e(@NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation) {
        SharedUIAndroid_EventsRecommendationQuery.Carousel carousel;
        ERTripsCarouselFragment eRTripsCarouselFragment;
        ERTripsCarouselFragment.NextButton nextButton;
        ERTripsCarouselFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(eventsRecommendation, "<this>");
        SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel albumCarousel = eventsRecommendation.getAlbumCarousel();
        if (albumCarousel == null || (carousel = albumCarousel.getCarousel()) == null || (eRTripsCarouselFragment = carousel.getERTripsCarouselFragment()) == null || (nextButton = eRTripsCarouselFragment.getNextButton()) == null || (analytics = nextButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }
}
