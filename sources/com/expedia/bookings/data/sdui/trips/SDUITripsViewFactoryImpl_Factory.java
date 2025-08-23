package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIFloatingActionButtonFactory;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParamsFactory;
import com.expedia.bookings.data.sdui.SDUIPageInfoFactory;
import com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsViewFactoryImpl_Factory implements InterfaceC86007c<SDUITripsViewFactoryImpl> {
    private final InterfaceC83974a<SDUIInlineNotificationQueryParamsFactory> customerNotificationQueryParamFactoryProvider;
    private final InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> elementAndContainerFactoryProvider;
    private final InterfaceC83974a<SDUIFloatingActionButtonFactory> fabFactoryProvider;
    private final InterfaceC83974a<SDUITripsHeaderFactory> headerFactoryProvider;
    private final InterfaceC83974a<SDUIPageInfoFactory> pageInfoFactoryProvider;
    private final InterfaceC83974a<SDUIPageLoadAnalyticsFactory> pageLoadAnalyticsExecutorsProvider;
    private final InterfaceC83974a<SDUITripsPrefetchOperationFactory> prefetchOperationFactoryProvider;
    private final InterfaceC83974a<SDUITripsToastFactory> toastFactoryProvider;
    private final InterfaceC83974a<SDUITripsViewSideEffectFactory> tripsSideEffectFactoryProvider;

    public SDUITripsViewFactoryImpl_Factory(InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIFloatingActionButtonFactory> interfaceC83974a2, InterfaceC83974a<SDUIInlineNotificationQueryParamsFactory> interfaceC83974a3, InterfaceC83974a<SDUIPageLoadAnalyticsFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsHeaderFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsPrefetchOperationFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsViewSideEffectFactory> interfaceC83974a8, InterfaceC83974a<SDUIPageInfoFactory> interfaceC83974a9) {
        this.elementAndContainerFactoryProvider = interfaceC83974a;
        this.fabFactoryProvider = interfaceC83974a2;
        this.customerNotificationQueryParamFactoryProvider = interfaceC83974a3;
        this.pageLoadAnalyticsExecutorsProvider = interfaceC83974a4;
        this.headerFactoryProvider = interfaceC83974a5;
        this.prefetchOperationFactoryProvider = interfaceC83974a6;
        this.toastFactoryProvider = interfaceC83974a7;
        this.tripsSideEffectFactoryProvider = interfaceC83974a8;
        this.pageInfoFactoryProvider = interfaceC83974a9;
    }

    public static SDUITripsViewFactoryImpl_Factory create(InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIFloatingActionButtonFactory> interfaceC83974a2, InterfaceC83974a<SDUIInlineNotificationQueryParamsFactory> interfaceC83974a3, InterfaceC83974a<SDUIPageLoadAnalyticsFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsHeaderFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsPrefetchOperationFactory> interfaceC83974a6, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a7, InterfaceC83974a<SDUITripsViewSideEffectFactory> interfaceC83974a8, InterfaceC83974a<SDUIPageInfoFactory> interfaceC83974a9) {
        return new SDUITripsViewFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static SDUITripsViewFactoryImpl newInstance(SDUITripsComposableElementAndContainerFactory sDUITripsComposableElementAndContainerFactory, SDUIFloatingActionButtonFactory sDUIFloatingActionButtonFactory, SDUIInlineNotificationQueryParamsFactory sDUIInlineNotificationQueryParamsFactory, SDUIPageLoadAnalyticsFactory sDUIPageLoadAnalyticsFactory, SDUITripsHeaderFactory sDUITripsHeaderFactory, SDUITripsPrefetchOperationFactory sDUITripsPrefetchOperationFactory, SDUITripsToastFactory sDUITripsToastFactory, SDUITripsViewSideEffectFactory sDUITripsViewSideEffectFactory, SDUIPageInfoFactory sDUIPageInfoFactory) {
        return new SDUITripsViewFactoryImpl(sDUITripsComposableElementAndContainerFactory, sDUIFloatingActionButtonFactory, sDUIInlineNotificationQueryParamsFactory, sDUIPageLoadAnalyticsFactory, sDUITripsHeaderFactory, sDUITripsPrefetchOperationFactory, sDUITripsToastFactory, sDUITripsViewSideEffectFactory, sDUIPageInfoFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewFactoryImpl get() {
        return newInstance(this.elementAndContainerFactoryProvider.get(), this.fabFactoryProvider.get(), this.customerNotificationQueryParamFactoryProvider.get(), this.pageLoadAnalyticsExecutorsProvider.get(), this.headerFactoryProvider.get(), this.prefetchOperationFactoryProvider.get(), this.toastFactoryProvider.get(), this.tripsSideEffectFactoryProvider.get(), this.pageInfoFactoryProvider.get());
    }
}
