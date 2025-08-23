package com.expedia.flights.shared;

import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ToolbarDataProviderImpl_Factory implements InterfaceC86007c<ToolbarDataProviderImpl> {
    private final InterfaceC83974a<IHtmlCompat> htmlCompatProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ToolbarDataProviderImpl_Factory(InterfaceC83974a<IHtmlCompat> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.htmlCompatProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static ToolbarDataProviderImpl_Factory create(InterfaceC83974a<IHtmlCompat> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new ToolbarDataProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ToolbarDataProviderImpl newInstance(IHtmlCompat iHtmlCompat, StringSource stringSource) {
        return new ToolbarDataProviderImpl(iHtmlCompat, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ToolbarDataProviderImpl get() {
        return newInstance(this.htmlCompatProvider.get(), this.stringSourceProvider.get());
    }
}
