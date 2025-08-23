package com.expedia.bookings.sdui.navigation;

import com.expedia.bookings.sdui.factory.TripsIntentFactory;
import com.expedia.bookings.sdui.factory.TripsViewArgsDeepLinkStackFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsRouterImpl_Factory implements InterfaceC86007c<TripsRouterImpl> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> testEvaluatorProvider;
    private final InterfaceC83974a<TripsIntentFactory> tripsIntentFactoryProvider;
    private final InterfaceC83974a<TripsViewArgsDeepLinkStackFactory> tripsViewArgsDeepLinkStackFactoryProvider;

    public TripsRouterImpl_Factory(InterfaceC83974a<TripsIntentFactory> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<TripsViewArgsDeepLinkStackFactory> interfaceC83974a4) {
        this.tripsIntentFactoryProvider = interfaceC83974a;
        this.testEvaluatorProvider = interfaceC83974a2;
        this.navUtilsProvider = interfaceC83974a3;
        this.tripsViewArgsDeepLinkStackFactoryProvider = interfaceC83974a4;
    }

    public static TripsRouterImpl_Factory create(InterfaceC83974a<TripsIntentFactory> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<TripsViewArgsDeepLinkStackFactory> interfaceC83974a4) {
        return new TripsRouterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsRouterImpl newInstance(TripsIntentFactory tripsIntentFactory, TnLEvaluator tnLEvaluator, INavUtilsWrapper iNavUtilsWrapper, TripsViewArgsDeepLinkStackFactory tripsViewArgsDeepLinkStackFactory) {
        return new TripsRouterImpl(tripsIntentFactory, tnLEvaluator, iNavUtilsWrapper, tripsViewArgsDeepLinkStackFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsRouterImpl get() {
        return newInstance(this.tripsIntentFactoryProvider.get(), this.testEvaluatorProvider.get(), this.navUtilsProvider.get(), this.tripsViewArgsDeepLinkStackFactoryProvider.get());
    }
}
