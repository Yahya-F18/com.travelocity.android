package com.expedia.bookings.stories;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StandardImpressionProvider_Factory implements InterfaceC86007c<StandardImpressionProvider> {
    private final InterfaceC83974a<String> startProvider;

    public StandardImpressionProvider_Factory(InterfaceC83974a<String> interfaceC83974a) {
        this.startProvider = interfaceC83974a;
    }

    public static StandardImpressionProvider_Factory create(InterfaceC83974a<String> interfaceC83974a) {
        return new StandardImpressionProvider_Factory(interfaceC83974a);
    }

    public static StandardImpressionProvider newInstance(String str) {
        return new StandardImpressionProvider(str);
    }

    @Override // xt3.InterfaceC83974a
    public StandardImpressionProvider get() {
        return newInstance(this.startProvider.get());
    }
}
