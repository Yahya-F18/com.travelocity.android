package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsComposableElementAndContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsComposableElementAndContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsItemEventRecommendationFactory> eventRecommendationPrimerFactoryProvider;
    private final InterfaceC83974a<SDUITripsFormContainerFactory> formContainerFactoryProvider;
    private final InterfaceC83974a<SDUILodgingUpgradesPrimerFactory> lodgingUpgradesPrimerFactoryProvider;
    private final InterfaceC83974a<SDUITripsSectionContainerFactory> sectionContainerFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardContainerFactory> slimCardContainerFactoryProvider;
    private final InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> tripsBabyQuipRecommendationFactoryProvider;
    private final InterfaceC83974a<SDUITripsContainerDividerFactory> tripsDividerFactoryProvider;
    private final InterfaceC83974a<SDUITripsEducationCardFactory> tripsEducationCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsFlexContainerFactory> tripsFlexContainerFactoryProvider;
    private final InterfaceC83974a<SDUITripsItemContextualCardFactory> tripsItemContextualCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsItemCustomerSupportFactory> tripsItemCustomerSupportFactoryProvider;
    private final InterfaceC83974a<SDUITripsReviewCarouselFactory> tripsReviewCarouselFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardFactory> tripsSlimCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsWishlistPrimerFactory> tripsWishlistPrimerFactoryProvider;

    public SDUITripsComposableElementAndContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsSectionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFormContainerFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsFlexContainerFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsSlimCardContainerFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsItemContextualCardFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsItemCustomerSupportFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsContainerDividerFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a8, InterfaceC83974a<SDUILodgingUpgradesPrimerFactory> interfaceC83974a9, InterfaceC83974a<SDUITripsItemEventRecommendationFactory> interfaceC83974a10, InterfaceC83974a<SDUITripsReviewCarouselFactory> interfaceC83974a11, InterfaceC83974a<SDUITripsEducationCardFactory> interfaceC83974a12, InterfaceC83974a<SDUITripsWishlistPrimerFactory> interfaceC83974a13, InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> interfaceC83974a14) {
        this.sectionContainerFactoryProvider = interfaceC83974a;
        this.formContainerFactoryProvider = interfaceC83974a2;
        this.tripsFlexContainerFactoryProvider = interfaceC83974a3;
        this.slimCardContainerFactoryProvider = interfaceC83974a4;
        this.tripsItemContextualCardFactoryProvider = interfaceC83974a5;
        this.tripsItemCustomerSupportFactoryProvider = interfaceC83974a6;
        this.tripsDividerFactoryProvider = interfaceC83974a7;
        this.tripsSlimCardFactoryProvider = interfaceC83974a8;
        this.lodgingUpgradesPrimerFactoryProvider = interfaceC83974a9;
        this.eventRecommendationPrimerFactoryProvider = interfaceC83974a10;
        this.tripsReviewCarouselFactoryProvider = interfaceC83974a11;
        this.tripsEducationCardFactoryProvider = interfaceC83974a12;
        this.tripsWishlistPrimerFactoryProvider = interfaceC83974a13;
        this.tripsBabyQuipRecommendationFactoryProvider = interfaceC83974a14;
    }

    public static SDUITripsComposableElementAndContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsSectionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsFormContainerFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsFlexContainerFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsSlimCardContainerFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsItemContextualCardFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsItemCustomerSupportFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsContainerDividerFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a8, InterfaceC83974a<SDUILodgingUpgradesPrimerFactory> interfaceC83974a9, InterfaceC83974a<SDUITripsItemEventRecommendationFactory> interfaceC83974a10, InterfaceC83974a<SDUITripsReviewCarouselFactory> interfaceC83974a11, InterfaceC83974a<SDUITripsEducationCardFactory> interfaceC83974a12, InterfaceC83974a<SDUITripsWishlistPrimerFactory> interfaceC83974a13, InterfaceC83974a<SDUITripsBabyQuipRecommendationFactory> interfaceC83974a14) {
        return new SDUITripsComposableElementAndContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static SDUITripsComposableElementAndContainerFactoryImpl newInstance(SDUITripsSectionContainerFactory sDUITripsSectionContainerFactory, SDUITripsFormContainerFactory sDUITripsFormContainerFactory, SDUITripsFlexContainerFactory sDUITripsFlexContainerFactory, SDUITripsSlimCardContainerFactory sDUITripsSlimCardContainerFactory, SDUITripsItemContextualCardFactory sDUITripsItemContextualCardFactory, SDUITripsItemCustomerSupportFactory sDUITripsItemCustomerSupportFactory, SDUITripsContainerDividerFactory sDUITripsContainerDividerFactory, SDUITripsSlimCardFactory sDUITripsSlimCardFactory, SDUILodgingUpgradesPrimerFactory sDUILodgingUpgradesPrimerFactory, SDUITripsItemEventRecommendationFactory sDUITripsItemEventRecommendationFactory, SDUITripsReviewCarouselFactory sDUITripsReviewCarouselFactory, SDUITripsEducationCardFactory sDUITripsEducationCardFactory, SDUITripsWishlistPrimerFactory sDUITripsWishlistPrimerFactory, SDUITripsBabyQuipRecommendationFactory sDUITripsBabyQuipRecommendationFactory) {
        return new SDUITripsComposableElementAndContainerFactoryImpl(sDUITripsSectionContainerFactory, sDUITripsFormContainerFactory, sDUITripsFlexContainerFactory, sDUITripsSlimCardContainerFactory, sDUITripsItemContextualCardFactory, sDUITripsItemCustomerSupportFactory, sDUITripsContainerDividerFactory, sDUITripsSlimCardFactory, sDUILodgingUpgradesPrimerFactory, sDUITripsItemEventRecommendationFactory, sDUITripsReviewCarouselFactory, sDUITripsEducationCardFactory, sDUITripsWishlistPrimerFactory, sDUITripsBabyQuipRecommendationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsComposableElementAndContainerFactoryImpl get() {
        return newInstance(this.sectionContainerFactoryProvider.get(), this.formContainerFactoryProvider.get(), this.tripsFlexContainerFactoryProvider.get(), this.slimCardContainerFactoryProvider.get(), this.tripsItemContextualCardFactoryProvider.get(), this.tripsItemCustomerSupportFactoryProvider.get(), this.tripsDividerFactoryProvider.get(), this.tripsSlimCardFactoryProvider.get(), this.lodgingUpgradesPrimerFactoryProvider.get(), this.eventRecommendationPrimerFactoryProvider.get(), this.tripsReviewCarouselFactoryProvider.get(), this.tripsEducationCardFactoryProvider.get(), this.tripsWishlistPrimerFactoryProvider.get(), this.tripsBabyQuipRecommendationFactoryProvider.get());
    }
}
