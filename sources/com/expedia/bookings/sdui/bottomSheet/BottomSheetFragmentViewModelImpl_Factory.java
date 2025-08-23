package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.sdui.factory.TripsMenuItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BottomSheetFragmentViewModelImpl_Factory implements InterfaceC86007c<BottomSheetFragmentViewModelImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<TripsMenuItemFactory> menuItemFactoryProvider;

    public BottomSheetFragmentViewModelImpl_Factory(InterfaceC83974a<TripsMenuItemFactory> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2) {
        this.menuItemFactoryProvider = interfaceC83974a;
        this.analyticsLoggerProvider = interfaceC83974a2;
    }

    public static BottomSheetFragmentViewModelImpl_Factory create(InterfaceC83974a<TripsMenuItemFactory> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2) {
        return new BottomSheetFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BottomSheetFragmentViewModelImpl newInstance(TripsMenuItemFactory tripsMenuItemFactory, AnalyticsLogger analyticsLogger) {
        return new BottomSheetFragmentViewModelImpl(tripsMenuItemFactory, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public BottomSheetFragmentViewModelImpl get() {
        return newInstance(this.menuItemFactoryProvider.get(), this.analyticsLoggerProvider.get());
    }
}
