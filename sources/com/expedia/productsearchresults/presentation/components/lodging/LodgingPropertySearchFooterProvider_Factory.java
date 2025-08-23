package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import td2.LodgingPropertiesInputState;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class LodgingPropertySearchFooterProvider_Factory {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public LodgingPropertySearchFooterProvider_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        this.contextInputProvider = interfaceC83974a;
    }

    public static LodgingPropertySearchFooterProvider_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        return new LodgingPropertySearchFooterProvider_Factory(interfaceC83974a);
    }

    public static LodgingPropertySearchFooterProvider newInstance(BexApiContextInputProvider bexApiContextInputProvider, LodgingPropertiesInputState lodgingPropertiesInputState) {
        return new LodgingPropertySearchFooterProvider(bexApiContextInputProvider, lodgingPropertiesInputState);
    }

    public LodgingPropertySearchFooterProvider get(LodgingPropertiesInputState lodgingPropertiesInputState) {
        return newInstance(this.contextInputProvider.get(), lodgingPropertiesInputState);
    }
}
