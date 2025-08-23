package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFittedImageCardFactoryImpl_Factory implements InterfaceC86007c<TripsFittedImageCardFactoryImpl> {
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsFittedImageCardFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a) {
        this.typographyFactoryProvider = interfaceC83974a;
    }

    public static TripsFittedImageCardFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a) {
        return new TripsFittedImageCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsFittedImageCardFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory) {
        return new TripsFittedImageCardFactoryImpl(eGCTypographyItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFittedImageCardFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get());
    }
}
