package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.sdui.dialog.TripsDialogButtonActionObserver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDialogButtonFactoryImpl_Factory implements InterfaceC86007c<TripsDialogButtonFactoryImpl> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<TripsDialogButtonActionObserver> observerProvider;

    public TripsDialogButtonFactoryImpl_Factory(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<TripsDialogButtonActionObserver> interfaceC83974a3) {
        this.iconFactoryProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
        this.observerProvider = interfaceC83974a3;
    }

    public static TripsDialogButtonFactoryImpl_Factory create(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<TripsDialogButtonActionObserver> interfaceC83974a3) {
        return new TripsDialogButtonFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsDialogButtonFactoryImpl newInstance(DrawableResIdHolderFactory drawableResIdHolderFactory, AnalyticsLogger analyticsLogger, TripsDialogButtonActionObserver tripsDialogButtonActionObserver) {
        return new TripsDialogButtonFactoryImpl(drawableResIdHolderFactory, analyticsLogger, tripsDialogButtonActionObserver);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDialogButtonFactoryImpl get() {
        return newInstance(this.iconFactoryProvider.get(), this.loggerProvider.get(), this.observerProvider.get());
    }
}
