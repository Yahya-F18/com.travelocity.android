package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsElementFactoryImpl_Factory implements InterfaceC86007c<SDUITripsElementFactoryImpl> {
    private final InterfaceC83974a<SDUITripsAvatarGroupFactory> avatarGroupFactoryProvider;
    private final InterfaceC83974a<SDUITripsButtonFactory> buttonFactoryProvider;
    private final InterfaceC83974a<SDUITripsCarouselContainerFactory> carouselContainerFactoryProvider;
    private final InterfaceC83974a<SDUITripsContentCardFactory> contentCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsFittedImageCardFactory> fittedImageCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsFlightPathMapCardFactory> flightPathMapCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsFullBleedImageCardFactory> fullBleedImageCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsIllustrationCardFactory> illustrationCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsImageTopCardFactory> imageTopCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsMapCardFactory> mapCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsPricePresentationFactory> pricePresentationFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardFactory> slimCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsItemCustomerSupportFactory> tripItemCustomerSupportFactoryProvider;
    private final InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> tripsBabyQuipRecommendationFactoryProvider;
    private final InterfaceC83974a<SDUITripsContainerDividerFactory> tripsContainerDividerFactoryProvider;
    private final InterfaceC83974a<SDUITripsEducationCardFactory> tripsEducationCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsImageSlimCardFactory> tripsImageSlimCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsItemContextualCardFactory> tripsItemContextualCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsItemEventRecommendationFactory> tripsItemEventRecommendationFactoryProvider;
    private final InterfaceC83974a<SDUITripsMediaGalleryFactory> tripsMediaGalleryFactoryProvider;
    private final InterfaceC83974a<SDUITripsReviewCarouselFactory> tripsReviewCarouselFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardContainerFactory> tripsSlimCardContainerFactoryProvider;
    private final InterfaceC83974a<SDUITripsWishlistPrimerFactory> tripsWishlistPrimerFactoryProvider;
    private final InterfaceC83974a<SDUITripsValidatedInputFactory> validatedInputFactoryProvider;

    public SDUITripsElementFactoryImpl_Factory(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFullBleedImageCardFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsMapCardFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsContentCardFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsImageTopCardFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsCarouselContainerFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsIllustrationCardFactory> interfaceC83974a8, InterfaceC83974a<SDUITripsFlightPathMapCardFactory> interfaceC83974a9, InterfaceC83974a<SDUITripsPricePresentationFactory> interfaceC83974a10, InterfaceC83974a<SDUITripsFittedImageCardFactory> interfaceC83974a11, InterfaceC83974a<SDUITripsValidatedInputFactory> interfaceC83974a12, InterfaceC83974a<SDUITripsImageSlimCardFactory> interfaceC83974a13, InterfaceC83974a<SDUITripsAvatarGroupFactory> interfaceC83974a14, InterfaceC83974a<SDUITripsMediaGalleryFactory> interfaceC83974a15, InterfaceC83974a<SDUITripsItemContextualCardFactory> interfaceC83974a16, InterfaceC83974a<SDUITripsItemCustomerSupportFactory> interfaceC83974a17, InterfaceC83974a<SDUITripsContainerDividerFactory> interfaceC83974a18, InterfaceC83974a<SDUITripsSlimCardContainerFactory> interfaceC83974a19, InterfaceC83974a<SDUITripsWishlistPrimerFactory> interfaceC83974a20, InterfaceC83974a<SDUITripsItemEventRecommendationFactory> interfaceC83974a21, InterfaceC83974a<SDUITripsReviewCarouselFactory> interfaceC83974a22, InterfaceC83974a<SDUITripsEducationCardFactory> interfaceC83974a23, InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> interfaceC83974a24) {
        this.buttonFactoryProvider = interfaceC83974a;
        this.fullBleedImageCardFactoryProvider = interfaceC83974a2;
        this.slimCardFactoryProvider = interfaceC83974a3;
        this.mapCardFactoryProvider = interfaceC83974a4;
        this.contentCardFactoryProvider = interfaceC83974a5;
        this.imageTopCardFactoryProvider = interfaceC83974a6;
        this.carouselContainerFactoryProvider = interfaceC83974a7;
        this.illustrationCardFactoryProvider = interfaceC83974a8;
        this.flightPathMapCardFactoryProvider = interfaceC83974a9;
        this.pricePresentationFactoryProvider = interfaceC83974a10;
        this.fittedImageCardFactoryProvider = interfaceC83974a11;
        this.validatedInputFactoryProvider = interfaceC83974a12;
        this.tripsImageSlimCardFactoryProvider = interfaceC83974a13;
        this.avatarGroupFactoryProvider = interfaceC83974a14;
        this.tripsMediaGalleryFactoryProvider = interfaceC83974a15;
        this.tripsItemContextualCardFactoryProvider = interfaceC83974a16;
        this.tripItemCustomerSupportFactoryProvider = interfaceC83974a17;
        this.tripsContainerDividerFactoryProvider = interfaceC83974a18;
        this.tripsSlimCardContainerFactoryProvider = interfaceC83974a19;
        this.tripsWishlistPrimerFactoryProvider = interfaceC83974a20;
        this.tripsItemEventRecommendationFactoryProvider = interfaceC83974a21;
        this.tripsReviewCarouselFactoryProvider = interfaceC83974a22;
        this.tripsEducationCardFactoryProvider = interfaceC83974a23;
        this.tripsBabyQuipRecommendationFactoryProvider = interfaceC83974a24;
    }

    public static SDUITripsElementFactoryImpl_Factory create(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFullBleedImageCardFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsMapCardFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsContentCardFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsImageTopCardFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsCarouselContainerFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsIllustrationCardFactory> interfaceC83974a8, InterfaceC83974a<SDUITripsFlightPathMapCardFactory> interfaceC83974a9, InterfaceC83974a<SDUITripsPricePresentationFactory> interfaceC83974a10, InterfaceC83974a<SDUITripsFittedImageCardFactory> interfaceC83974a11, InterfaceC83974a<SDUITripsValidatedInputFactory> interfaceC83974a12, InterfaceC83974a<SDUITripsImageSlimCardFactory> interfaceC83974a13, InterfaceC83974a<SDUITripsAvatarGroupFactory> interfaceC83974a14, InterfaceC83974a<SDUITripsMediaGalleryFactory> interfaceC83974a15, InterfaceC83974a<SDUITripsItemContextualCardFactory> interfaceC83974a16, InterfaceC83974a<SDUITripsItemCustomerSupportFactory> interfaceC83974a17, InterfaceC83974a<SDUITripsContainerDividerFactory> interfaceC83974a18, InterfaceC83974a<SDUITripsSlimCardContainerFactory> interfaceC83974a19, InterfaceC83974a<SDUITripsWishlistPrimerFactory> interfaceC83974a20, InterfaceC83974a<SDUITripsItemEventRecommendationFactory> interfaceC83974a21, InterfaceC83974a<SDUITripsReviewCarouselFactory> interfaceC83974a22, InterfaceC83974a<SDUITripsEducationCardFactory> interfaceC83974a23, InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> interfaceC83974a24) {
        return new SDUITripsElementFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24);
    }

    public static SDUITripsElementFactoryImpl newInstance(SDUITripsButtonFactory sDUITripsButtonFactory, SDUITripsFullBleedImageCardFactory sDUITripsFullBleedImageCardFactory, SDUITripsSlimCardFactory sDUITripsSlimCardFactory, SDUITripsMapCardFactory sDUITripsMapCardFactory, SDUITripsContentCardFactory sDUITripsContentCardFactory, SDUITripsImageTopCardFactory sDUITripsImageTopCardFactory, SDUITripsCarouselContainerFactory sDUITripsCarouselContainerFactory, SDUITripsIllustrationCardFactory sDUITripsIllustrationCardFactory, SDUITripsFlightPathMapCardFactory sDUITripsFlightPathMapCardFactory, SDUITripsPricePresentationFactory sDUITripsPricePresentationFactory, SDUITripsFittedImageCardFactory sDUITripsFittedImageCardFactory, SDUITripsValidatedInputFactory sDUITripsValidatedInputFactory, SDUITripsImageSlimCardFactory sDUITripsImageSlimCardFactory, SDUITripsAvatarGroupFactory sDUITripsAvatarGroupFactory, SDUITripsMediaGalleryFactory sDUITripsMediaGalleryFactory, SDUITripsItemContextualCardFactory sDUITripsItemContextualCardFactory, SDUITripsItemCustomerSupportFactory sDUITripsItemCustomerSupportFactory, SDUITripsContainerDividerFactory sDUITripsContainerDividerFactory, SDUITripsSlimCardContainerFactory sDUITripsSlimCardContainerFactory, SDUITripsWishlistPrimerFactory sDUITripsWishlistPrimerFactory, SDUITripsItemEventRecommendationFactory sDUITripsItemEventRecommendationFactory, SDUITripsReviewCarouselFactory sDUITripsReviewCarouselFactory, SDUITripsEducationCardFactory sDUITripsEducationCardFactory, SDUITripsBabyQuipRecommendationFactory sDUITripsBabyQuipRecommendationFactory) {
        return new SDUITripsElementFactoryImpl(sDUITripsButtonFactory, sDUITripsFullBleedImageCardFactory, sDUITripsSlimCardFactory, sDUITripsMapCardFactory, sDUITripsContentCardFactory, sDUITripsImageTopCardFactory, sDUITripsCarouselContainerFactory, sDUITripsIllustrationCardFactory, sDUITripsFlightPathMapCardFactory, sDUITripsPricePresentationFactory, sDUITripsFittedImageCardFactory, sDUITripsValidatedInputFactory, sDUITripsImageSlimCardFactory, sDUITripsAvatarGroupFactory, sDUITripsMediaGalleryFactory, sDUITripsItemContextualCardFactory, sDUITripsItemCustomerSupportFactory, sDUITripsContainerDividerFactory, sDUITripsSlimCardContainerFactory, sDUITripsWishlistPrimerFactory, sDUITripsItemEventRecommendationFactory, sDUITripsReviewCarouselFactory, sDUITripsEducationCardFactory, sDUITripsBabyQuipRecommendationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsElementFactoryImpl get() {
        return newInstance(this.buttonFactoryProvider.get(), this.fullBleedImageCardFactoryProvider.get(), this.slimCardFactoryProvider.get(), this.mapCardFactoryProvider.get(), this.contentCardFactoryProvider.get(), this.imageTopCardFactoryProvider.get(), this.carouselContainerFactoryProvider.get(), this.illustrationCardFactoryProvider.get(), this.flightPathMapCardFactoryProvider.get(), this.pricePresentationFactoryProvider.get(), this.fittedImageCardFactoryProvider.get(), this.validatedInputFactoryProvider.get(), this.tripsImageSlimCardFactoryProvider.get(), this.avatarGroupFactoryProvider.get(), this.tripsMediaGalleryFactoryProvider.get(), this.tripsItemContextualCardFactoryProvider.get(), this.tripItemCustomerSupportFactoryProvider.get(), this.tripsContainerDividerFactoryProvider.get(), this.tripsSlimCardContainerFactoryProvider.get(), this.tripsWishlistPrimerFactoryProvider.get(), this.tripsItemEventRecommendationFactoryProvider.get(), this.tripsReviewCarouselFactoryProvider.get(), this.tripsEducationCardFactoryProvider.get(), this.tripsBabyQuipRecommendationFactoryProvider.get());
    }
}
