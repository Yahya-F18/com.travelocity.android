package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUICarouselContainer;
import com.expedia.bookings.data.sdui.trips.SDUIContentCard;
import com.expedia.bookings.data.sdui.trips.SDUIFittedImageCard;
import com.expedia.bookings.data.sdui.trips.SDUIFlightPathMapCard;
import com.expedia.bookings.data.sdui.trips.SDUIFullBleedImageCard;
import com.expedia.bookings.data.sdui.trips.SDUIIllustrationCard;
import com.expedia.bookings.data.sdui.trips.SDUIImageTopCard;
import com.expedia.bookings.data.sdui.trips.SDUILodgingUpgradesPrimer;
import com.expedia.bookings.data.sdui.trips.SDUIMapCard;
import com.expedia.bookings.data.sdui.trips.SDUIPricePresentationCard;
import com.expedia.bookings.data.sdui.trips.SDUISectionContainer;
import com.expedia.bookings.data.sdui.trips.SDUISlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripItemContextualCards;
import com.expedia.bookings.data.sdui.trips.SDUITripItemCustomerSupport;
import com.expedia.bookings.data.sdui.trips.SDUITripItemEventRecommendation;
import com.expedia.bookings.data.sdui.trips.SDUITripsAvatarGroup;
import com.expedia.bookings.data.sdui.trips.SDUITripsBabyQuipRecommendation;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsContainerDivider;
import com.expedia.bookings.data.sdui.trips.SDUITripsEducationCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsFormContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsMediaGallery;
import com.expedia.bookings.data.sdui.trips.SDUITripsReviewCarousel;
import com.expedia.bookings.data.sdui.trips.SDUITripsSlimCardContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsValidatedInput;
import com.expedia.bookings.data.sdui.trips.SDUITripsWishlistPrimerContainer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsElementEGCItemFactory.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001Bá\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J!\u0010>\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030=0<2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010ER\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010GR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010HR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010IR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010KR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010LR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010MR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010NR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010OR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010PR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010QR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010RR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010SR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010TR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010UR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010VR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010WR\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010XR\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010YR\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010Z¨\u0006["}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFullBleedImageCardFactory;", "fullBleedCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsButtonFactory;", "buttonFactory", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "slimCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsContentCardFactory;", "contentCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsMapCardFactory;", "tripsMapCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsLodgingUpgradePrimerFactory;", "tripsLodgingUpgradePrimerFactory", "Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;", "tripsImageTopCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsCarouselItemFactory;", "carouselItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsIllustrationCardFactory;", "illustrationCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsFlightMapFactory;", "flightMapFactory", "Lcom/expedia/bookings/sdui/factory/TripsPriceTableFactory;", "priceTableFactory", "Lcom/expedia/bookings/sdui/factory/TripsFittedImageCardFactory;", "fittedImageCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsValidatedInputFactory;", "validatedInputFactory", "Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;", "imageSlimCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;", "tripsEmbeddedContentCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsAvatarGroupFactory;", "avatarGroupFactory", "Lcom/expedia/bookings/sdui/factory/TripsFlexContainerFactory;", "tripsFlexContainerFactory", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryFactory;", "tripsMediaGalleryFactory", "Lcom/expedia/bookings/sdui/factory/TripItemContextualCardFactory;", "tripItemContextualCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsContainerDividerFactory;", "tripsContainerDividerFactory", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardContainerFactory;", "slimCardContainerFactory", "Lcom/expedia/bookings/sdui/factory/TripsWishlistFactory;", "tripsWishlistContainerFactory", "Lcom/expedia/bookings/sdui/factory/TripItemEventRecommendationFactory;", "tripItemEventRecommendationFactory", "Lcom/expedia/bookings/sdui/factory/TripsReviewCarouselFactory;", "tripsReviewCarouselFactory", "Lcom/expedia/bookings/sdui/factory/TripsEducationCardFactory;", "tripsEducationCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsBabyQuipRecommendationFactory;", "tripsBabyQuipRecommendationFactory", "Lcom/expedia/bookings/sdui/factory/TripItemCustomerSupportFactory;", "tripsItemCustomerSupportFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsFullBleedImageCardFactory;Lcom/expedia/bookings/sdui/factory/TripsButtonFactory;Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;Lcom/expedia/bookings/sdui/factory/TripsContentCardFactory;Lcom/expedia/bookings/sdui/factory/TripsMapCardFactory;Lcom/expedia/bookings/sdui/factory/TripsLodgingUpgradePrimerFactory;Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;Lcom/expedia/bookings/sdui/factory/TripsCarouselItemFactory;Lcom/expedia/bookings/sdui/factory/TripsIllustrationCardFactory;Lcom/expedia/bookings/sdui/factory/TripsFlightMapFactory;Lcom/expedia/bookings/sdui/factory/TripsPriceTableFactory;Lcom/expedia/bookings/sdui/factory/TripsFittedImageCardFactory;Lcom/expedia/bookings/sdui/factory/TripsValidatedInputFactory;Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;Lcom/expedia/bookings/sdui/factory/TripsAvatarGroupFactory;Lcom/expedia/bookings/sdui/factory/TripsFlexContainerFactory;Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryFactory;Lcom/expedia/bookings/sdui/factory/TripItemContextualCardFactory;Lcom/expedia/bookings/sdui/factory/TripsContainerDividerFactory;Lcom/expedia/bookings/sdui/factory/TripsSlimCardContainerFactory;Lcom/expedia/bookings/sdui/factory/TripsWishlistFactory;Lcom/expedia/bookings/sdui/factory/TripItemEventRecommendationFactory;Lcom/expedia/bookings/sdui/factory/TripsReviewCarouselFactory;Lcom/expedia/bookings/sdui/factory/TripsEducationCardFactory;Lcom/expedia/bookings/sdui/factory/TripsBabyQuipRecommendationFactory;Lcom/expedia/bookings/sdui/factory/TripItemCustomerSupportFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsFullBleedImageCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsButtonFactory;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContentCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMapCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsLodgingUpgradePrimerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsCarouselItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsIllustrationCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFlightMapFactory;", "Lcom/expedia/bookings/sdui/factory/TripsPriceTableFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFittedImageCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsValidatedInputFactory;", "Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsAvatarGroupFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFlexContainerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryFactory;", "Lcom/expedia/bookings/sdui/factory/TripItemContextualCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContainerDividerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardContainerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsWishlistFactory;", "Lcom/expedia/bookings/sdui/factory/TripItemEventRecommendationFactory;", "Lcom/expedia/bookings/sdui/factory/TripsReviewCarouselFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEducationCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsBabyQuipRecommendationFactory;", "Lcom/expedia/bookings/sdui/factory/TripItemCustomerSupportFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsElementEGCItemFactoryImpl implements TripsElementEGCItemFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsAvatarGroupFactory avatarGroupFactory;

    @NotNull
    private final TripsButtonFactory buttonFactory;

    @NotNull
    private final TripsCarouselItemFactory carouselItemFactory;

    @NotNull
    private final TripsContentCardFactory contentCardFactory;

    @NotNull
    private final TripsFittedImageCardFactory fittedImageCardFactory;

    @NotNull
    private final TripsFlightMapFactory flightMapFactory;

    @NotNull
    private final TripsFullBleedImageCardFactory fullBleedCardFactory;

    @NotNull
    private final TripsIllustrationCardFactory illustrationCardFactory;

    @NotNull
    private final TripsImageSlimCardFactory imageSlimCardFactory;

    @NotNull
    private final TripsPriceTableFactory priceTableFactory;

    @NotNull
    private final TripsSlimCardContainerFactory slimCardContainerFactory;

    @NotNull
    private final TripsSlimCardFactory slimCardFactory;

    @NotNull
    private final TripItemContextualCardFactory tripItemContextualCardFactory;

    @NotNull
    private final TripItemEventRecommendationFactory tripItemEventRecommendationFactory;

    @NotNull
    private final TripsBabyQuipRecommendationFactory tripsBabyQuipRecommendationFactory;

    @NotNull
    private final TripsContainerDividerFactory tripsContainerDividerFactory;

    @NotNull
    private final TripsEducationCardFactory tripsEducationCardFactory;

    @NotNull
    private final TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory;

    @NotNull
    private final TripsFlexContainerFactory tripsFlexContainerFactory;

    @NotNull
    private final TripsImageTopCardFactory tripsImageTopCardFactory;

    @NotNull
    private final TripItemCustomerSupportFactory tripsItemCustomerSupportFactory;

    @NotNull
    private final TripsLodgingUpgradePrimerFactory tripsLodgingUpgradePrimerFactory;

    @NotNull
    private final TripsMapCardFactory tripsMapCardFactory;

    @NotNull
    private final TripsMediaGalleryFactory tripsMediaGalleryFactory;

    @NotNull
    private final TripsReviewCarouselFactory tripsReviewCarouselFactory;

    @NotNull
    private final TripsWishlistFactory tripsWishlistContainerFactory;

    @NotNull
    private final TripsValidatedInputFactory validatedInputFactory;

    public TripsElementEGCItemFactoryImpl(@NotNull TripsFullBleedImageCardFactory fullBleedCardFactory, @NotNull TripsButtonFactory buttonFactory, @NotNull TripsSlimCardFactory slimCardFactory, @NotNull TripsContentCardFactory contentCardFactory, @NotNull TripsMapCardFactory tripsMapCardFactory, @NotNull TripsLodgingUpgradePrimerFactory tripsLodgingUpgradePrimerFactory, @NotNull TripsImageTopCardFactory tripsImageTopCardFactory, @NotNull TripsCarouselItemFactory carouselItemFactory, @NotNull TripsIllustrationCardFactory illustrationCardFactory, @NotNull TripsFlightMapFactory flightMapFactory, @NotNull TripsPriceTableFactory priceTableFactory, @NotNull TripsFittedImageCardFactory fittedImageCardFactory, @NotNull TripsValidatedInputFactory validatedInputFactory, @NotNull TripsImageSlimCardFactory imageSlimCardFactory, @NotNull TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory, @NotNull TripsAvatarGroupFactory avatarGroupFactory, @NotNull TripsFlexContainerFactory tripsFlexContainerFactory, @NotNull TripsMediaGalleryFactory tripsMediaGalleryFactory, @NotNull TripItemContextualCardFactory tripItemContextualCardFactory, @NotNull TripsContainerDividerFactory tripsContainerDividerFactory, @NotNull TripsSlimCardContainerFactory slimCardContainerFactory, @NotNull TripsWishlistFactory tripsWishlistContainerFactory, @NotNull TripItemEventRecommendationFactory tripItemEventRecommendationFactory, @NotNull TripsReviewCarouselFactory tripsReviewCarouselFactory, @NotNull TripsEducationCardFactory tripsEducationCardFactory, @NotNull TripsBabyQuipRecommendationFactory tripsBabyQuipRecommendationFactory, @NotNull TripItemCustomerSupportFactory tripsItemCustomerSupportFactory) {
        Intrinsics.checkNotNullParameter(fullBleedCardFactory, "fullBleedCardFactory");
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        Intrinsics.checkNotNullParameter(slimCardFactory, "slimCardFactory");
        Intrinsics.checkNotNullParameter(contentCardFactory, "contentCardFactory");
        Intrinsics.checkNotNullParameter(tripsMapCardFactory, "tripsMapCardFactory");
        Intrinsics.checkNotNullParameter(tripsLodgingUpgradePrimerFactory, "tripsLodgingUpgradePrimerFactory");
        Intrinsics.checkNotNullParameter(tripsImageTopCardFactory, "tripsImageTopCardFactory");
        Intrinsics.checkNotNullParameter(carouselItemFactory, "carouselItemFactory");
        Intrinsics.checkNotNullParameter(illustrationCardFactory, "illustrationCardFactory");
        Intrinsics.checkNotNullParameter(flightMapFactory, "flightMapFactory");
        Intrinsics.checkNotNullParameter(priceTableFactory, "priceTableFactory");
        Intrinsics.checkNotNullParameter(fittedImageCardFactory, "fittedImageCardFactory");
        Intrinsics.checkNotNullParameter(validatedInputFactory, "validatedInputFactory");
        Intrinsics.checkNotNullParameter(imageSlimCardFactory, "imageSlimCardFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentCardFactory, "tripsEmbeddedContentCardFactory");
        Intrinsics.checkNotNullParameter(avatarGroupFactory, "avatarGroupFactory");
        Intrinsics.checkNotNullParameter(tripsFlexContainerFactory, "tripsFlexContainerFactory");
        Intrinsics.checkNotNullParameter(tripsMediaGalleryFactory, "tripsMediaGalleryFactory");
        Intrinsics.checkNotNullParameter(tripItemContextualCardFactory, "tripItemContextualCardFactory");
        Intrinsics.checkNotNullParameter(tripsContainerDividerFactory, "tripsContainerDividerFactory");
        Intrinsics.checkNotNullParameter(slimCardContainerFactory, "slimCardContainerFactory");
        Intrinsics.checkNotNullParameter(tripsWishlistContainerFactory, "tripsWishlistContainerFactory");
        Intrinsics.checkNotNullParameter(tripItemEventRecommendationFactory, "tripItemEventRecommendationFactory");
        Intrinsics.checkNotNullParameter(tripsReviewCarouselFactory, "tripsReviewCarouselFactory");
        Intrinsics.checkNotNullParameter(tripsEducationCardFactory, "tripsEducationCardFactory");
        Intrinsics.checkNotNullParameter(tripsBabyQuipRecommendationFactory, "tripsBabyQuipRecommendationFactory");
        Intrinsics.checkNotNullParameter(tripsItemCustomerSupportFactory, "tripsItemCustomerSupportFactory");
        this.fullBleedCardFactory = fullBleedCardFactory;
        this.buttonFactory = buttonFactory;
        this.slimCardFactory = slimCardFactory;
        this.contentCardFactory = contentCardFactory;
        this.tripsMapCardFactory = tripsMapCardFactory;
        this.tripsLodgingUpgradePrimerFactory = tripsLodgingUpgradePrimerFactory;
        this.tripsImageTopCardFactory = tripsImageTopCardFactory;
        this.carouselItemFactory = carouselItemFactory;
        this.illustrationCardFactory = illustrationCardFactory;
        this.flightMapFactory = flightMapFactory;
        this.priceTableFactory = priceTableFactory;
        this.fittedImageCardFactory = fittedImageCardFactory;
        this.validatedInputFactory = validatedInputFactory;
        this.imageSlimCardFactory = imageSlimCardFactory;
        this.tripsEmbeddedContentCardFactory = tripsEmbeddedContentCardFactory;
        this.avatarGroupFactory = avatarGroupFactory;
        this.tripsFlexContainerFactory = tripsFlexContainerFactory;
        this.tripsMediaGalleryFactory = tripsMediaGalleryFactory;
        this.tripItemContextualCardFactory = tripItemContextualCardFactory;
        this.tripsContainerDividerFactory = tripsContainerDividerFactory;
        this.slimCardContainerFactory = slimCardContainerFactory;
        this.tripsWishlistContainerFactory = tripsWishlistContainerFactory;
        this.tripItemEventRecommendationFactory = tripItemEventRecommendationFactory;
        this.tripsReviewCarouselFactory = tripsReviewCarouselFactory;
        this.tripsEducationCardFactory = tripsEducationCardFactory;
        this.tripsBabyQuipRecommendationFactory = tripsBabyQuipRecommendationFactory;
        this.tripsItemCustomerSupportFactory = tripsItemCustomerSupportFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsElementEGCItemFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsComposableElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof SDUIFullBleedImageCard) {
            return C41062e.m123518e(this.fullBleedCardFactory.create((SDUIFullBleedImageCard) element));
        }
        if (element instanceof SDUIButton) {
            return C41062e.m123518e(this.buttonFactory.create((SDUIButton) element));
        }
        if (element instanceof SDUISlimCard) {
            return C41062e.m123518e(this.slimCardFactory.create((SDUISlimCard) element));
        }
        if (element instanceof SDUIContentCard) {
            return this.contentCardFactory.create((SDUIContentCard) element);
        }
        if (element instanceof SDUIMapCard) {
            return C41062e.m123518e(this.tripsMapCardFactory.create((SDUIMapCard) element));
        }
        if (element instanceof SDUIImageTopCard) {
            return C41062e.m123518e(this.tripsImageTopCardFactory.create((SDUIImageTopCard) element));
        }
        if (element instanceof SDUICarouselContainer) {
            return C41062e.m123518e(this.carouselItemFactory.create((SDUICarouselContainer) element));
        }
        if (element instanceof SDUIIllustrationCard) {
            return C41062e.m123518e(this.illustrationCardFactory.create((SDUIIllustrationCard) element));
        }
        if (element instanceof SDUIFlightPathMapCard) {
            return C41062e.m123518e(this.flightMapFactory.create((SDUIFlightPathMapCard) element));
        }
        if (element instanceof SDUIPricePresentationCard) {
            return C41062e.m123518e(this.priceTableFactory.create((SDUIPricePresentationCard) element));
        }
        if (element instanceof SDUIFittedImageCard) {
            return this.fittedImageCardFactory.create((SDUIFittedImageCard) element);
        }
        if (element instanceof SDUITripsImageSlimCard) {
            return C41062e.m123518e(this.imageSlimCardFactory.create((SDUITripsImageSlimCard) element));
        }
        if (element instanceof SDUITripsValidatedInput) {
            return C41062e.m123518e(this.validatedInputFactory.create((SDUITripsValidatedInput) element));
        }
        if (element instanceof SDUISectionContainer) {
            throw new IllegalStateException("Nested section containers not allowed");
        }
        if (element instanceof SDUITripsFormContainer) {
            throw new IllegalStateException("Nested form containers not allowed");
        }
        if (element instanceof SDUITripsEmbeddedContentCard) {
            return this.tripsEmbeddedContentCardFactory.create((SDUITripsEmbeddedContentCard) element);
        }
        if (element instanceof SDUITripsAvatarGroup) {
            return C41062e.m123518e(this.avatarGroupFactory.create((SDUITripsAvatarGroup) element));
        }
        if (element instanceof SDUITripsFlexContainer) {
            return this.tripsFlexContainerFactory.create((SDUITripsFlexContainer) element);
        }
        if (element instanceof SDUITripsMediaGallery) {
            return C41062e.m123518e(this.tripsMediaGalleryFactory.create((SDUITripsMediaGallery) element));
        }
        if (element instanceof SDUILodgingUpgradesPrimer) {
            return C41062e.m123518e(this.tripsLodgingUpgradePrimerFactory.create((SDUILodgingUpgradesPrimer) element));
        }
        if (element instanceof SDUITripItemContextualCards) {
            return C41062e.m123518e(this.tripItemContextualCardFactory.create((SDUITripItemContextualCards) element));
        }
        if (element instanceof SDUITripsContainerDivider) {
            return C41062e.m123518e(this.tripsContainerDividerFactory.create((SDUITripsContainerDivider) element));
        }
        if (element instanceof SDUITripsSlimCardContainer) {
            return this.slimCardContainerFactory.create((SDUITripsSlimCardContainer) element);
        }
        if (element instanceof SDUITripsWishlistPrimerContainer) {
            return C41062e.m123518e(this.tripsWishlistContainerFactory.create());
        }
        if (element instanceof SDUITripItemEventRecommendation) {
            return C41062e.m123518e(this.tripItemEventRecommendationFactory.create((SDUITripItemEventRecommendation) element));
        }
        if (element instanceof SDUITripsReviewCarousel) {
            return C41062e.m123518e(this.tripsReviewCarouselFactory.create((SDUITripsReviewCarousel) element));
        }
        if (element instanceof SDUITripsEducationCard) {
            return C41062e.m123518e(this.tripsEducationCardFactory.create((SDUITripsEducationCard) element));
        }
        if (element instanceof SDUITripsBabyQuipRecommendation) {
            return C41062e.m123518e(this.tripsBabyQuipRecommendationFactory.create((SDUITripsBabyQuipRecommendation) element));
        }
        if (element instanceof SDUITripItemCustomerSupport) {
            return C41062e.m123518e(this.tripsItemCustomerSupportFactory.create((SDUITripItemCustomerSupport) element));
        }
        throw new NoWhenBranchMatchedException();
    }
}
