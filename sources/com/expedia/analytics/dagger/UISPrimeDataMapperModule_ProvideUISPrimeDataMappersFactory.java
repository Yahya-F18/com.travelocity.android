package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeDataMapperModule_ProvideUISPrimeDataMappersFactory implements InterfaceC86007c<List<OmnitureToUISPrimeDataMapper>> {
    private final InterfaceC83974a<OmnitureToUISPrimeDataMapper> abacusMapperProvider;
    private final InterfaceC83974a<OmnitureToUISPrimeDataMapper> eventsMapperProvider;
    private final InterfaceC83974a<OmnitureToUISPrimeDataMapper> pageDataMapperProvider;
    private final InterfaceC83974a<OmnitureToUISPrimeDataMapper> performanceMapperProvider;
    private final InterfaceC83974a<OmnitureToUISPrimeDataMapper> referrerMapperProvider;

    public UISPrimeDataMapperModule_ProvideUISPrimeDataMappersFactory(InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a2, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a3, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a4, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a5) {
        this.referrerMapperProvider = interfaceC83974a;
        this.performanceMapperProvider = interfaceC83974a2;
        this.abacusMapperProvider = interfaceC83974a3;
        this.eventsMapperProvider = interfaceC83974a4;
        this.pageDataMapperProvider = interfaceC83974a5;
    }

    public static UISPrimeDataMapperModule_ProvideUISPrimeDataMappersFactory create(InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a2, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a3, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a4, InterfaceC83974a<OmnitureToUISPrimeDataMapper> interfaceC83974a5) {
        return new UISPrimeDataMapperModule_ProvideUISPrimeDataMappersFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static List<OmnitureToUISPrimeDataMapper> provideUISPrimeDataMappers(OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper, OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper2, OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper3, OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper4, OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper5) {
        return (List) C86010f.m270122e(UISPrimeDataMapperModule.INSTANCE.provideUISPrimeDataMappers(omnitureToUISPrimeDataMapper, omnitureToUISPrimeDataMapper2, omnitureToUISPrimeDataMapper3, omnitureToUISPrimeDataMapper4, omnitureToUISPrimeDataMapper5));
    }

    @Override // xt3.InterfaceC83974a
    public List<OmnitureToUISPrimeDataMapper> get() {
        return provideUISPrimeDataMappers(this.referrerMapperProvider.get(), this.performanceMapperProvider.get(), this.abacusMapperProvider.get(), this.eventsMapperProvider.get(), this.pageDataMapperProvider.get());
    }
}
