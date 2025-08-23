package com.expedia.hotels.infosite.etp.p118vm;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ETPPriceOptionViewModel_Factory implements InterfaceC86007c<ETPPriceOptionViewModel> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ETPPriceOptionViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static ETPPriceOptionViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new ETPPriceOptionViewModel_Factory(interfaceC83974a);
    }

    public static ETPPriceOptionViewModel newInstance(StringSource stringSource) {
        return new ETPPriceOptionViewModel(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ETPPriceOptionViewModel get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
