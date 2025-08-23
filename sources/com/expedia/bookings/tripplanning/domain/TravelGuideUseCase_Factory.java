package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.repo.TravelGuideRepo;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelGuideUseCase_Factory implements InterfaceC86007c<TravelGuideUseCase> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<AbstractC80857y> mainThreadProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TravelGuideRepo> travelGuideRepoProvider;

    public TravelGuideUseCase_Factory(InterfaceC83974a<TravelGuideRepo> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4) {
        this.travelGuideRepoProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.deepLinkIntentFactoryProvider = interfaceC83974a3;
        this.mainThreadProvider = interfaceC83974a4;
    }

    public static TravelGuideUseCase_Factory create(InterfaceC83974a<TravelGuideRepo> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4) {
        return new TravelGuideUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TravelGuideUseCase newInstance(TravelGuideRepo travelGuideRepo, StringSource stringSource, DeepLinkIntentFactory deepLinkIntentFactory, AbstractC80857y abstractC80857y) {
        return new TravelGuideUseCase(travelGuideRepo, stringSource, deepLinkIntentFactory, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public TravelGuideUseCase get() {
        return newInstance(this.travelGuideRepoProvider.get(), this.stringSourceProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.mainThreadProvider.get());
    }
}
