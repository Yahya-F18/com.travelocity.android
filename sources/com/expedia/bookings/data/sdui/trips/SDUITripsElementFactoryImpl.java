package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ox1;
import org.jetbrains.annotations.NotNull;
import s30.BabyQuipRecommendationPrimer;
import s30.EventRecommendationPrimer;
import s30.TripCustomerSupportPrimer;
import s30.TripItemContextualCardsPrimer;
import s30.TripsAvatarGroup;
import s30.TripsButton;
import s30.TripsCarouselContainer;
import s30.TripsComposableElement;
import s30.TripsContainerDivider;
import s30.TripsContentCard;
import s30.TripsEducationCardPrimer;
import s30.TripsFittedImageCard;
import s30.TripsFlightPathMapCard;
import s30.TripsFullBleedImageCard;
import s30.TripsIllustrationCard;
import s30.TripsImageSlimCard;
import s30.TripsImageTopCard;
import s30.TripsMapCard;
import s30.TripsMediaGallery;
import s30.TripsPricePresentation;
import s30.TripsReviewsCarouselPrimer;
import s30.TripsSlimCard;
import s30.TripsSlimCardContainer;
import s30.TripsValidatedInput;
import s30.TripsWishlistPrimer;

/* compiled from: SDUITripsElementFactory.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001BÉ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J#\u00109\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010AR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010HR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010JR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010KR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010LR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010NR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010OR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010PR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010QR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010R¨\u0006S"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "buttonFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullBleedImageCardFactory;", "fullBleedImageCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "slimCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMapCardFactory;", "mapCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentCardFactory;", "contentCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;", "imageTopCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselContainerFactory;", "carouselContainerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsIllustrationCardFactory;", "illustrationCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlightPathMapCardFactory;", "flightPathMapCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPricePresentationFactory;", "pricePresentationFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFittedImageCardFactory;", "fittedImageCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInputFactory;", "validatedInputFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCardFactory;", "tripsImageSlimCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "avatarGroupFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGalleryFactory;", "tripsMediaGalleryFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemContextualCardFactory;", "tripsItemContextualCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemCustomerSupportFactory;", "tripItemCustomerSupportFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDividerFactory;", "tripsContainerDividerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainerFactory;", "tripsSlimCardContainerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsWishlistPrimerFactory;", "tripsWishlistPrimerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemEventRecommendationFactory;", "tripsItemEventRecommendationFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsReviewCarouselFactory;", "tripsReviewCarouselFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEducationCardFactory;", "tripsEducationCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendationFactory;", "tripsBabyQuipRecommendationFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullBleedImageCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMapCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselContainerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsIllustrationCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlightPathMapCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPricePresentationFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsFittedImageCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInputFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGalleryFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemContextualCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemCustomerSupportFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDividerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsWishlistPrimerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemEventRecommendationFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsReviewCarouselFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEducationCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendationFactory;)V", "Ls30/g5;", "apiElement", "Lmd0/ox1;", "containerTheme", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "create", "(Ls30/g5;Lmd0/ox1;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullBleedImageCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMapCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsIllustrationCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlightPathMapCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPricePresentationFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFittedImageCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInputFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGalleryFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemContextualCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemCustomerSupportFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDividerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsWishlistPrimerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemEventRecommendationFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsReviewCarouselFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEducationCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendationFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsElementFactoryImpl implements SDUITripsElementFactory {

    @NotNull
    private final SDUITripsAvatarGroupFactory avatarGroupFactory;

    @NotNull
    private final SDUITripsButtonFactory buttonFactory;

    @NotNull
    private final SDUITripsCarouselContainerFactory carouselContainerFactory;

    @NotNull
    private final SDUITripsContentCardFactory contentCardFactory;

    @NotNull
    private final SDUITripsFittedImageCardFactory fittedImageCardFactory;

    @NotNull
    private final SDUITripsFlightPathMapCardFactory flightPathMapCardFactory;

    @NotNull
    private final SDUITripsFullBleedImageCardFactory fullBleedImageCardFactory;

    @NotNull
    private final SDUITripsIllustrationCardFactory illustrationCardFactory;

    @NotNull
    private final SDUITripsImageTopCardFactory imageTopCardFactory;

    @NotNull
    private final SDUITripsMapCardFactory mapCardFactory;

    @NotNull
    private final SDUITripsPricePresentationFactory pricePresentationFactory;

    @NotNull
    private final SDUITripsSlimCardFactory slimCardFactory;

    @NotNull
    private final SDUITripsItemCustomerSupportFactory tripItemCustomerSupportFactory;

    @NotNull
    private final SDUITripsBabyQuipRecommendationFactory tripsBabyQuipRecommendationFactory;

    @NotNull
    private final SDUITripsContainerDividerFactory tripsContainerDividerFactory;

    @NotNull
    private final SDUITripsEducationCardFactory tripsEducationCardFactory;

    @NotNull
    private final SDUITripsImageSlimCardFactory tripsImageSlimCardFactory;

    @NotNull
    private final SDUITripsItemContextualCardFactory tripsItemContextualCardFactory;

    @NotNull
    private final SDUITripsItemEventRecommendationFactory tripsItemEventRecommendationFactory;

    @NotNull
    private final SDUITripsMediaGalleryFactory tripsMediaGalleryFactory;

    @NotNull
    private final SDUITripsReviewCarouselFactory tripsReviewCarouselFactory;

    @NotNull
    private final SDUITripsSlimCardContainerFactory tripsSlimCardContainerFactory;

    @NotNull
    private final SDUITripsWishlistPrimerFactory tripsWishlistPrimerFactory;

    @NotNull
    private final SDUITripsValidatedInputFactory validatedInputFactory;

    public SDUITripsElementFactoryImpl(@NotNull SDUITripsButtonFactory buttonFactory, @NotNull SDUITripsFullBleedImageCardFactory fullBleedImageCardFactory, @NotNull SDUITripsSlimCardFactory slimCardFactory, @NotNull SDUITripsMapCardFactory mapCardFactory, @NotNull SDUITripsContentCardFactory contentCardFactory, @NotNull SDUITripsImageTopCardFactory imageTopCardFactory, @NotNull SDUITripsCarouselContainerFactory carouselContainerFactory, @NotNull SDUITripsIllustrationCardFactory illustrationCardFactory, @NotNull SDUITripsFlightPathMapCardFactory flightPathMapCardFactory, @NotNull SDUITripsPricePresentationFactory pricePresentationFactory, @NotNull SDUITripsFittedImageCardFactory fittedImageCardFactory, @NotNull SDUITripsValidatedInputFactory validatedInputFactory, @NotNull SDUITripsImageSlimCardFactory tripsImageSlimCardFactory, @NotNull SDUITripsAvatarGroupFactory avatarGroupFactory, @NotNull SDUITripsMediaGalleryFactory tripsMediaGalleryFactory, @NotNull SDUITripsItemContextualCardFactory tripsItemContextualCardFactory, @NotNull SDUITripsItemCustomerSupportFactory tripItemCustomerSupportFactory, @NotNull SDUITripsContainerDividerFactory tripsContainerDividerFactory, @NotNull SDUITripsSlimCardContainerFactory tripsSlimCardContainerFactory, @NotNull SDUITripsWishlistPrimerFactory tripsWishlistPrimerFactory, @NotNull SDUITripsItemEventRecommendationFactory tripsItemEventRecommendationFactory, @NotNull SDUITripsReviewCarouselFactory tripsReviewCarouselFactory, @NotNull SDUITripsEducationCardFactory tripsEducationCardFactory, @NotNull SDUITripsBabyQuipRecommendationFactory tripsBabyQuipRecommendationFactory) {
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        Intrinsics.checkNotNullParameter(fullBleedImageCardFactory, "fullBleedImageCardFactory");
        Intrinsics.checkNotNullParameter(slimCardFactory, "slimCardFactory");
        Intrinsics.checkNotNullParameter(mapCardFactory, "mapCardFactory");
        Intrinsics.checkNotNullParameter(contentCardFactory, "contentCardFactory");
        Intrinsics.checkNotNullParameter(imageTopCardFactory, "imageTopCardFactory");
        Intrinsics.checkNotNullParameter(carouselContainerFactory, "carouselContainerFactory");
        Intrinsics.checkNotNullParameter(illustrationCardFactory, "illustrationCardFactory");
        Intrinsics.checkNotNullParameter(flightPathMapCardFactory, "flightPathMapCardFactory");
        Intrinsics.checkNotNullParameter(pricePresentationFactory, "pricePresentationFactory");
        Intrinsics.checkNotNullParameter(fittedImageCardFactory, "fittedImageCardFactory");
        Intrinsics.checkNotNullParameter(validatedInputFactory, "validatedInputFactory");
        Intrinsics.checkNotNullParameter(tripsImageSlimCardFactory, "tripsImageSlimCardFactory");
        Intrinsics.checkNotNullParameter(avatarGroupFactory, "avatarGroupFactory");
        Intrinsics.checkNotNullParameter(tripsMediaGalleryFactory, "tripsMediaGalleryFactory");
        Intrinsics.checkNotNullParameter(tripsItemContextualCardFactory, "tripsItemContextualCardFactory");
        Intrinsics.checkNotNullParameter(tripItemCustomerSupportFactory, "tripItemCustomerSupportFactory");
        Intrinsics.checkNotNullParameter(tripsContainerDividerFactory, "tripsContainerDividerFactory");
        Intrinsics.checkNotNullParameter(tripsSlimCardContainerFactory, "tripsSlimCardContainerFactory");
        Intrinsics.checkNotNullParameter(tripsWishlistPrimerFactory, "tripsWishlistPrimerFactory");
        Intrinsics.checkNotNullParameter(tripsItemEventRecommendationFactory, "tripsItemEventRecommendationFactory");
        Intrinsics.checkNotNullParameter(tripsReviewCarouselFactory, "tripsReviewCarouselFactory");
        Intrinsics.checkNotNullParameter(tripsEducationCardFactory, "tripsEducationCardFactory");
        Intrinsics.checkNotNullParameter(tripsBabyQuipRecommendationFactory, "tripsBabyQuipRecommendationFactory");
        this.buttonFactory = buttonFactory;
        this.fullBleedImageCardFactory = fullBleedImageCardFactory;
        this.slimCardFactory = slimCardFactory;
        this.mapCardFactory = mapCardFactory;
        this.contentCardFactory = contentCardFactory;
        this.imageTopCardFactory = imageTopCardFactory;
        this.carouselContainerFactory = carouselContainerFactory;
        this.illustrationCardFactory = illustrationCardFactory;
        this.flightPathMapCardFactory = flightPathMapCardFactory;
        this.pricePresentationFactory = pricePresentationFactory;
        this.fittedImageCardFactory = fittedImageCardFactory;
        this.validatedInputFactory = validatedInputFactory;
        this.tripsImageSlimCardFactory = tripsImageSlimCardFactory;
        this.avatarGroupFactory = avatarGroupFactory;
        this.tripsMediaGalleryFactory = tripsMediaGalleryFactory;
        this.tripsItemContextualCardFactory = tripsItemContextualCardFactory;
        this.tripItemCustomerSupportFactory = tripItemCustomerSupportFactory;
        this.tripsContainerDividerFactory = tripsContainerDividerFactory;
        this.tripsSlimCardContainerFactory = tripsSlimCardContainerFactory;
        this.tripsWishlistPrimerFactory = tripsWishlistPrimerFactory;
        this.tripsItemEventRecommendationFactory = tripsItemEventRecommendationFactory;
        this.tripsReviewCarouselFactory = tripsReviewCarouselFactory;
        this.tripsEducationCardFactory = tripsEducationCardFactory;
        this.tripsBabyQuipRecommendationFactory = tripsBabyQuipRecommendationFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsElementFactory
    public SDUITripsComposableElement create(@NotNull TripsComposableElement apiElement, ox1 containerTheme) {
        Intrinsics.checkNotNullParameter(apiElement, "apiElement");
        TripsFullBleedImageCard tripsFullBleedImageCard = apiElement.getTripsFullBleedImageCard();
        TripsButton tripsButton = apiElement.getTripsButton();
        TripsSlimCard tripsSlimCard = apiElement.getTripsSlimCard();
        TripsContentCard tripsContentCard = apiElement.getTripsContentCard();
        TripsMapCard tripsMapCard = apiElement.getTripsMapCard();
        TripsImageTopCard tripsImageTopCard = apiElement.getTripsImageTopCard();
        TripsCarouselContainer tripsCarouselContainer = apiElement.getTripsCarouselContainer();
        TripsIllustrationCard tripsIllustrationCard = apiElement.getTripsIllustrationCard();
        TripsFlightPathMapCard tripsFlightPathMapCard = apiElement.getTripsFlightPathMapCard();
        TripsPricePresentation tripsPricePresentation = apiElement.getTripsPricePresentation();
        TripsFittedImageCard tripsFittedImageCard = apiElement.getTripsFittedImageCard();
        TripsValidatedInput tripsValidatedInput = apiElement.getTripsValidatedInput();
        TripsImageSlimCard tripsImageSlimCard = apiElement.getTripsImageSlimCard();
        TripsAvatarGroup tripsAvatarGroup = apiElement.getTripsAvatarGroup();
        TripsMediaGallery tripsMediaGallery = apiElement.getTripsMediaGallery();
        TripItemContextualCardsPrimer tripItemContextualCardsPrimer = apiElement.getTripItemContextualCardsPrimer();
        TripCustomerSupportPrimer tripCustomerSupportPrimer = apiElement.getTripCustomerSupportPrimer();
        TripsContainerDivider tripsContainerDivider = apiElement.getTripsContainerDivider();
        TripsSlimCardContainer tripsSlimCardContainer = apiElement.getTripsSlimCardContainer();
        TripsWishlistPrimer tripsWishlistPrimer = apiElement.getTripsWishlistPrimer();
        EventRecommendationPrimer eventRecommendationPrimer = apiElement.getEventRecommendationPrimer();
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer = apiElement.getTripsReviewsCarouselPrimer();
        TripsEducationCardPrimer tripsEducationCardPrimer = apiElement.getTripsEducationCardPrimer();
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimer = apiElement.getBabyQuipRecommendationPrimer();
        if (tripsFullBleedImageCard != null) {
            return this.fullBleedImageCardFactory.create(tripsFullBleedImageCard, containerTheme);
        }
        if (tripsButton != null) {
            return this.buttonFactory.create(tripsButton);
        }
        if (tripsSlimCard != null) {
            return this.slimCardFactory.create(tripsSlimCard);
        }
        if (tripsContentCard != null) {
            return this.contentCardFactory.create(tripsContentCard);
        }
        if (tripsMapCard != null) {
            return this.mapCardFactory.create(tripsMapCard);
        }
        if (tripsImageTopCard != null) {
            return this.imageTopCardFactory.create(tripsImageTopCard);
        }
        if (tripsCarouselContainer != null) {
            return this.carouselContainerFactory.create(tripsCarouselContainer);
        }
        if (tripsIllustrationCard != null) {
            return this.illustrationCardFactory.create(tripsIllustrationCard);
        }
        if (tripsFlightPathMapCard != null) {
            return this.flightPathMapCardFactory.create(tripsFlightPathMapCard);
        }
        if (tripsPricePresentation != null) {
            return this.pricePresentationFactory.create(tripsPricePresentation);
        }
        if (tripsFittedImageCard != null) {
            return this.fittedImageCardFactory.create(tripsFittedImageCard);
        }
        if (tripsImageSlimCard != null) {
            return this.tripsImageSlimCardFactory.create(tripsImageSlimCard, containerTheme);
        }
        if (tripsValidatedInput != null) {
            return this.validatedInputFactory.create(tripsValidatedInput);
        }
        if (tripsAvatarGroup != null) {
            return this.avatarGroupFactory.create(tripsAvatarGroup);
        }
        if (tripsMediaGallery != null) {
            return this.tripsMediaGalleryFactory.create(tripsMediaGallery);
        }
        if (tripItemContextualCardsPrimer != null) {
            return this.tripsItemContextualCardFactory.create(tripItemContextualCardsPrimer);
        }
        if (tripCustomerSupportPrimer != null) {
            return this.tripItemCustomerSupportFactory.create(tripCustomerSupportPrimer);
        }
        if (tripsContainerDivider != null) {
            return this.tripsContainerDividerFactory.create(tripsContainerDivider);
        }
        if (tripsSlimCardContainer != null) {
            return this.tripsSlimCardContainerFactory.create(tripsSlimCardContainer);
        }
        if (tripsWishlistPrimer != null) {
            return this.tripsWishlistPrimerFactory.create(tripsWishlistPrimer);
        }
        if (eventRecommendationPrimer != null) {
            return this.tripsItemEventRecommendationFactory.create(eventRecommendationPrimer);
        }
        if (tripsReviewsCarouselPrimer != null) {
            return this.tripsReviewCarouselFactory.create(tripsReviewsCarouselPrimer);
        }
        if (tripsEducationCardPrimer != null) {
            return this.tripsEducationCardFactory.create(tripsEducationCardPrimer);
        }
        if (babyQuipRecommendationPrimer != null) {
            return this.tripsBabyQuipRecommendationFactory.create(babyQuipRecommendationPrimer);
        }
        return null;
    }
}
