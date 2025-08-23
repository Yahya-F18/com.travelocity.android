package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUIRecentSearchRetryButtonFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIEmptyStateUIFactoryImpl_Factory implements InterfaceC86007c<SDUIEmptyStateUIFactoryImpl> {
    private final InterfaceC83974a<SDUIRecentSearchRetryButtonFactory> retryButtonFactoryProvider;

    public SDUIEmptyStateUIFactoryImpl_Factory(InterfaceC83974a<SDUIRecentSearchRetryButtonFactory> interfaceC83974a) {
        this.retryButtonFactoryProvider = interfaceC83974a;
    }

    public static SDUIEmptyStateUIFactoryImpl_Factory create(InterfaceC83974a<SDUIRecentSearchRetryButtonFactory> interfaceC83974a) {
        return new SDUIEmptyStateUIFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUIEmptyStateUIFactoryImpl newInstance(SDUIRecentSearchRetryButtonFactory sDUIRecentSearchRetryButtonFactory) {
        return new SDUIEmptyStateUIFactoryImpl(sDUIRecentSearchRetryButtonFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIEmptyStateUIFactoryImpl get() {
        return newInstance(this.retryButtonFactoryProvider.get());
    }
}
