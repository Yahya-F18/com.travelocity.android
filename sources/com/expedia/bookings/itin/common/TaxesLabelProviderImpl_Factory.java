package com.expedia.bookings.itin.common;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.GetPointOfSaleId;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TaxesLabelProviderImpl_Factory implements InterfaceC86007c<TaxesLabelProviderImpl> {
    private final InterfaceC83974a<GetPointOfSaleId> getPointOfSaleIdProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public TaxesLabelProviderImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<GetPointOfSaleId> interfaceC83974a2) {
        this.stringProvider = interfaceC83974a;
        this.getPointOfSaleIdProvider = interfaceC83974a2;
    }

    public static TaxesLabelProviderImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<GetPointOfSaleId> interfaceC83974a2) {
        return new TaxesLabelProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TaxesLabelProviderImpl newInstance(StringSource stringSource, GetPointOfSaleId getPointOfSaleId) {
        return new TaxesLabelProviderImpl(stringSource, getPointOfSaleId);
    }

    @Override // xt3.InterfaceC83974a
    public TaxesLabelProviderImpl get() {
        return newInstance(this.stringProvider.get(), this.getPointOfSaleIdProvider.get());
    }
}
