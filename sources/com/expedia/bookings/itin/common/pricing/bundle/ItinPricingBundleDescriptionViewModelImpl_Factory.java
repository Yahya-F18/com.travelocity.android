package com.expedia.bookings.itin.common.pricing.bundle;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinPricingBundleDescriptionViewModelImpl_Factory implements InterfaceC86007c<ItinPricingBundleDescriptionViewModelImpl> {
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public ItinPricingBundleDescriptionViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.itinSubjectProvider = interfaceC83974a;
        this.stringProvider = interfaceC83974a2;
    }

    public static ItinPricingBundleDescriptionViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new ItinPricingBundleDescriptionViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinPricingBundleDescriptionViewModelImpl newInstance(C78331a<Itin> c78331a, StringSource stringSource) {
        return new ItinPricingBundleDescriptionViewModelImpl(c78331a, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingBundleDescriptionViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.stringProvider.get());
    }
}
