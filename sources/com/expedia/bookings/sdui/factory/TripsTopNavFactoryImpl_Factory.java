package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTopNavFactoryImpl_Factory implements InterfaceC86007c<TripsTopNavFactoryImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<TripsTopNavRightActionItemFactory> rightActionItemFactoryProvider;

    public TripsTopNavFactoryImpl_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<TripsTopNavRightActionItemFactory> interfaceC83974a2, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a3) {
        this.analyticsLoggerProvider = interfaceC83974a;
        this.rightActionItemFactoryProvider = interfaceC83974a2;
        this.iconFactoryProvider = interfaceC83974a3;
    }

    public static TripsTopNavFactoryImpl_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<TripsTopNavRightActionItemFactory> interfaceC83974a2, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a3) {
        return new TripsTopNavFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTopNavFactoryImpl newInstance(AnalyticsLogger analyticsLogger, TripsTopNavRightActionItemFactory tripsTopNavRightActionItemFactory, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new TripsTopNavFactoryImpl(analyticsLogger, tripsTopNavRightActionItemFactory, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTopNavFactoryImpl get() {
        return newInstance(this.analyticsLoggerProvider.get(), this.rightActionItemFactoryProvider.get(), this.iconFactoryProvider.get());
    }
}
