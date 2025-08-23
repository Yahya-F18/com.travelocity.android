package com.expedia.analytics.legacy.omnitureData;

import com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeDataMapperImpl_Factory implements InterfaceC86007c<UISPrimeDataMapperImpl> {
    private final InterfaceC83974a<List<OmnitureToUISPrimeDataMapper>> dataMappersProvider;

    public UISPrimeDataMapperImpl_Factory(InterfaceC83974a<List<OmnitureToUISPrimeDataMapper>> interfaceC83974a) {
        this.dataMappersProvider = interfaceC83974a;
    }

    public static UISPrimeDataMapperImpl_Factory create(InterfaceC83974a<List<OmnitureToUISPrimeDataMapper>> interfaceC83974a) {
        return new UISPrimeDataMapperImpl_Factory(interfaceC83974a);
    }

    public static UISPrimeDataMapperImpl newInstance(List<OmnitureToUISPrimeDataMapper> list) {
        return new UISPrimeDataMapperImpl(list);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeDataMapperImpl get() {
        return newInstance(this.dataMappersProvider.get());
    }
}
