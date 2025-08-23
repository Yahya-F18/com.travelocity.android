package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTypographyInlineTextItemFactoryImpl_Factory implements InterfaceC86007c<TripsTypographyInlineTextItemFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsTypographyInlineTextItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<EGClickListenerFactory> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
        this.clickListenerFactoryProvider = interfaceC83974a3;
    }

    public static TripsTypographyInlineTextItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<EGClickListenerFactory> interfaceC83974a3) {
        return new TripsTypographyInlineTextItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTypographyInlineTextItemFactoryImpl newInstance(StringSource stringSource, DrawableResIdHolderFactory drawableResIdHolderFactory, EGClickListenerFactory eGClickListenerFactory) {
        return new TripsTypographyInlineTextItemFactoryImpl(stringSource, drawableResIdHolderFactory, eGClickListenerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTypographyInlineTextItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.iconFactoryProvider.get(), this.clickListenerFactoryProvider.get());
    }
}
