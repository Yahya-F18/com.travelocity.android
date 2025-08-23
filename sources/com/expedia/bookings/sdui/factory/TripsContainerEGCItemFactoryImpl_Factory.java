package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContainerEGCItemFactoryImpl_Factory implements InterfaceC86007c<TripsContainerEGCItemFactoryImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestLEvaluatorProvider;
    private final InterfaceC83974a<TripsElementEGCItemFactory> elementItemFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsContainerEGCItemFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.elementItemFactoryProvider = interfaceC83974a2;
        this.abTestLEvaluatorProvider = interfaceC83974a3;
    }

    public static TripsContainerEGCItemFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3) {
        return new TripsContainerEGCItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsContainerEGCItemFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsElementEGCItemFactory tripsElementEGCItemFactory, ABTestEvaluator aBTestEvaluator) {
        return new TripsContainerEGCItemFactoryImpl(eGCTypographyItemFactory, tripsElementEGCItemFactory, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsContainerEGCItemFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.elementItemFactoryProvider.get(), this.abTestLEvaluatorProvider.get());
    }
}
