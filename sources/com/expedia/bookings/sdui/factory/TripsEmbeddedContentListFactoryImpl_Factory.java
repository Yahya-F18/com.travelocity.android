package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEmbeddedContentListFactoryImpl_Factory implements InterfaceC86007c<TripsEmbeddedContentListFactoryImpl> {
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;
    private final InterfaceC83974a<TripsTypographyInlineLinkItemFactory> typographyInlineLinkFactoryProvider;
    private final InterfaceC83974a<TripsTypographyInlineTextItemFactory> typographyInlineTextFactoryProvider;

    public TripsEmbeddedContentListFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsTypographyInlineLinkItemFactory> interfaceC83974a2, InterfaceC83974a<TripsTypographyInlineTextItemFactory> interfaceC83974a3) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.typographyInlineLinkFactoryProvider = interfaceC83974a2;
        this.typographyInlineTextFactoryProvider = interfaceC83974a3;
    }

    public static TripsEmbeddedContentListFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsTypographyInlineLinkItemFactory> interfaceC83974a2, InterfaceC83974a<TripsTypographyInlineTextItemFactory> interfaceC83974a3) {
        return new TripsEmbeddedContentListFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsEmbeddedContentListFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsTypographyInlineLinkItemFactory tripsTypographyInlineLinkItemFactory, TripsTypographyInlineTextItemFactory tripsTypographyInlineTextItemFactory) {
        return new TripsEmbeddedContentListFactoryImpl(eGCTypographyItemFactory, tripsTypographyInlineLinkItemFactory, tripsTypographyInlineTextItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEmbeddedContentListFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.typographyInlineLinkFactoryProvider.get(), this.typographyInlineTextFactoryProvider.get());
    }
}
