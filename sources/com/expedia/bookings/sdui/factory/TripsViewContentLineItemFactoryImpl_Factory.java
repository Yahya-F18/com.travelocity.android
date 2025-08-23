package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewContentLineItemFactoryImpl_Factory implements InterfaceC86007c<TripsViewContentLineItemFactoryImpl> {
    private final InterfaceC83974a<TripsTypographyInlineLinkItemFactory> typographyInlineLinkFactoryProvider;
    private final InterfaceC83974a<TripsTypographyInlineTextItemFactory> typographyInlineTextItemFactoryProvider;

    public TripsViewContentLineItemFactoryImpl_Factory(InterfaceC83974a<TripsTypographyInlineLinkItemFactory> interfaceC83974a, InterfaceC83974a<TripsTypographyInlineTextItemFactory> interfaceC83974a2) {
        this.typographyInlineLinkFactoryProvider = interfaceC83974a;
        this.typographyInlineTextItemFactoryProvider = interfaceC83974a2;
    }

    public static TripsViewContentLineItemFactoryImpl_Factory create(InterfaceC83974a<TripsTypographyInlineLinkItemFactory> interfaceC83974a, InterfaceC83974a<TripsTypographyInlineTextItemFactory> interfaceC83974a2) {
        return new TripsViewContentLineItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsViewContentLineItemFactoryImpl newInstance(TripsTypographyInlineLinkItemFactory tripsTypographyInlineLinkItemFactory, TripsTypographyInlineTextItemFactory tripsTypographyInlineTextItemFactory) {
        return new TripsViewContentLineItemFactoryImpl(tripsTypographyInlineLinkItemFactory, tripsTypographyInlineTextItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewContentLineItemFactoryImpl get() {
        return newInstance(this.typographyInlineLinkFactoryProvider.get(), this.typographyInlineTextItemFactoryProvider.get());
    }
}
