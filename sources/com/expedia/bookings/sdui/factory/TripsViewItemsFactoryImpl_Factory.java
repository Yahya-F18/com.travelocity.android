package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.sdui.TripsPrefetchItem;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewItemsFactoryImpl_Factory implements InterfaceC86007c<TripsViewItemsFactoryImpl> {
    private final InterfaceC83974a<TripsFabViewModelFactory> fabViewModelFactoryProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<TripsInlineNotificationBannerFactory> notificationFactoryProvider;
    private final InterfaceC83974a<TripsPrefetchItem> prefetchItemProvider;
    private final InterfaceC83974a<TripsRafBannerDelegate> rafBannerDelegateProvider;
    private final InterfaceC83974a<TripsTopNavFactory> topNavFactoryProvider;
    private final InterfaceC83974a<TripPlanningEGCItemFactory> tripPlanningEGCItemFactoryProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;
    private final InterfaceC83974a<TripsEGCItemFactory> tripsEgcItemFactoryProvider;
    private final InterfaceC83974a<TripsSnackbarViewModelFactory> tripsSnackbarViewModelFactoryProvider;
    private final InterfaceC83974a<TripsViewHeadingFactory> viewHeadingFactoryProvider;

    public TripsViewItemsFactoryImpl_Factory(InterfaceC83974a<TripsEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a2, InterfaceC83974a<TripsFabViewModelFactory> interfaceC83974a3, InterfaceC83974a<TripsInlineNotificationBannerFactory> interfaceC83974a4, InterfaceC83974a<TripsRafBannerDelegate> interfaceC83974a5, InterfaceC83974a<TripPlanningEGCItemFactory> interfaceC83974a6, InterfaceC83974a<TripsPrefetchItem> interfaceC83974a7, InterfaceC83974a<TripsViewHeadingFactory> interfaceC83974a8, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a9, InterfaceC83974a<TripsActionFactory> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11) {
        this.tripsEgcItemFactoryProvider = interfaceC83974a;
        this.topNavFactoryProvider = interfaceC83974a2;
        this.fabViewModelFactoryProvider = interfaceC83974a3;
        this.notificationFactoryProvider = interfaceC83974a4;
        this.rafBannerDelegateProvider = interfaceC83974a5;
        this.tripPlanningEGCItemFactoryProvider = interfaceC83974a6;
        this.prefetchItemProvider = interfaceC83974a7;
        this.viewHeadingFactoryProvider = interfaceC83974a8;
        this.tripsSnackbarViewModelFactoryProvider = interfaceC83974a9;
        this.tripsActionFactoryProvider = interfaceC83974a10;
        this.ioScopeProvider = interfaceC83974a11;
    }

    public static TripsViewItemsFactoryImpl_Factory create(InterfaceC83974a<TripsEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a2, InterfaceC83974a<TripsFabViewModelFactory> interfaceC83974a3, InterfaceC83974a<TripsInlineNotificationBannerFactory> interfaceC83974a4, InterfaceC83974a<TripsRafBannerDelegate> interfaceC83974a5, InterfaceC83974a<TripPlanningEGCItemFactory> interfaceC83974a6, InterfaceC83974a<TripsPrefetchItem> interfaceC83974a7, InterfaceC83974a<TripsViewHeadingFactory> interfaceC83974a8, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a9, InterfaceC83974a<TripsActionFactory> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11) {
        return new TripsViewItemsFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static TripsViewItemsFactoryImpl newInstance(TripsEGCItemFactory tripsEGCItemFactory, TripsTopNavFactory tripsTopNavFactory, TripsFabViewModelFactory tripsFabViewModelFactory, TripsInlineNotificationBannerFactory tripsInlineNotificationBannerFactory, TripsRafBannerDelegate tripsRafBannerDelegate, TripPlanningEGCItemFactory tripPlanningEGCItemFactory, TripsPrefetchItem tripsPrefetchItem, TripsViewHeadingFactory tripsViewHeadingFactory, TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, TripsActionFactory tripsActionFactory, InterfaceC84103o0 interfaceC84103o0) {
        return new TripsViewItemsFactoryImpl(tripsEGCItemFactory, tripsTopNavFactory, tripsFabViewModelFactory, tripsInlineNotificationBannerFactory, tripsRafBannerDelegate, tripPlanningEGCItemFactory, tripsPrefetchItem, tripsViewHeadingFactory, tripsSnackbarViewModelFactory, tripsActionFactory, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewItemsFactoryImpl get() {
        return newInstance(this.tripsEgcItemFactoryProvider.get(), this.topNavFactoryProvider.get(), this.fabViewModelFactoryProvider.get(), this.notificationFactoryProvider.get(), this.rafBannerDelegateProvider.get(), this.tripPlanningEGCItemFactoryProvider.get(), this.prefetchItemProvider.get(), this.viewHeadingFactoryProvider.get(), this.tripsSnackbarViewModelFactoryProvider.get(), this.tripsActionFactoryProvider.get(), this.ioScopeProvider.get());
    }
}
