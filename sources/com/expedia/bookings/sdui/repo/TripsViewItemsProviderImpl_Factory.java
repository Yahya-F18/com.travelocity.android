package com.expedia.bookings.sdui.repo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.factory.TripPlanningEGCItemFactory;
import com.expedia.bookings.sdui.factory.TripsRafBannerDelegate;
import com.expedia.bookings.sdui.factory.TripsTopNavFactory;
import com.expedia.bookings.sdui.factory.TripsViewItemsFactory;
import com.expedia.bookings.services.SDUIInlineNotificationRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewItemsProviderImpl_Factory implements InterfaceC86007c<TripsViewItemsProviderImpl> {
    private final InterfaceC83974a<SDUIInlineNotificationRepo> inlineNotificationRepoProvider;
    private final InterfaceC83974a<SDUITripsViewProvider> sduiTripsViewProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripsTopNavFactory> topNavFactoryProvider;
    private final InterfaceC83974a<TripPlanningEGCItemFactory> tripPlanningEGCItemFactoryProvider;
    private final InterfaceC83974a<TripsViewItemsFactory> tripViewItemsFactoryProvider;
    private final InterfaceC83974a<TripsRafBannerDelegate> tripsRafBannerDelegateProvider;

    public TripsViewItemsProviderImpl_Factory(InterfaceC83974a<SDUITripsViewProvider> interfaceC83974a, InterfaceC83974a<TripsViewItemsFactory> interfaceC83974a2, InterfaceC83974a<SDUIInlineNotificationRepo> interfaceC83974a3, InterfaceC83974a<TripPlanningEGCItemFactory> interfaceC83974a4, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<TripsRafBannerDelegate> interfaceC83974a7) {
        this.sduiTripsViewProvider = interfaceC83974a;
        this.tripViewItemsFactoryProvider = interfaceC83974a2;
        this.inlineNotificationRepoProvider = interfaceC83974a3;
        this.tripPlanningEGCItemFactoryProvider = interfaceC83974a4;
        this.topNavFactoryProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.tripsRafBannerDelegateProvider = interfaceC83974a7;
    }

    public static TripsViewItemsProviderImpl_Factory create(InterfaceC83974a<SDUITripsViewProvider> interfaceC83974a, InterfaceC83974a<TripsViewItemsFactory> interfaceC83974a2, InterfaceC83974a<SDUIInlineNotificationRepo> interfaceC83974a3, InterfaceC83974a<TripPlanningEGCItemFactory> interfaceC83974a4, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<TripsRafBannerDelegate> interfaceC83974a7) {
        return new TripsViewItemsProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static TripsViewItemsProviderImpl newInstance(SDUITripsViewProvider sDUITripsViewProvider, TripsViewItemsFactory tripsViewItemsFactory, SDUIInlineNotificationRepo sDUIInlineNotificationRepo, TripPlanningEGCItemFactory tripPlanningEGCItemFactory, TripsTopNavFactory tripsTopNavFactory, StringSource stringSource, TripsRafBannerDelegate tripsRafBannerDelegate) {
        return new TripsViewItemsProviderImpl(sDUITripsViewProvider, tripsViewItemsFactory, sDUIInlineNotificationRepo, tripPlanningEGCItemFactory, tripsTopNavFactory, stringSource, tripsRafBannerDelegate);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewItemsProviderImpl get() {
        return newInstance(this.sduiTripsViewProvider.get(), this.tripViewItemsFactoryProvider.get(), this.inlineNotificationRepoProvider.get(), this.tripPlanningEGCItemFactoryProvider.get(), this.topNavFactoryProvider.get(), this.stringSourceProvider.get(), this.tripsRafBannerDelegateProvider.get());
    }
}
