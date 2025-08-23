package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.common.TaxesLabelProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideTaxesLabelProviderFactory implements InterfaceC86007c<TaxesLabelProvider> {
    private final InterfaceC83974a<TaxesLabelProviderImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideTaxesLabelProviderFactory(TripModule tripModule, InterfaceC83974a<TaxesLabelProviderImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideTaxesLabelProviderFactory create(TripModule tripModule, InterfaceC83974a<TaxesLabelProviderImpl> interfaceC83974a) {
        return new TripModule_ProvideTaxesLabelProviderFactory(tripModule, interfaceC83974a);
    }

    public static TaxesLabelProvider provideTaxesLabelProvider(TripModule tripModule, TaxesLabelProviderImpl taxesLabelProviderImpl) {
        return (TaxesLabelProvider) C86010f.m270122e(tripModule.provideTaxesLabelProvider(taxesLabelProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TaxesLabelProvider get() {
        return provideTaxesLabelProvider(this.module, this.implProvider.get());
    }
}
