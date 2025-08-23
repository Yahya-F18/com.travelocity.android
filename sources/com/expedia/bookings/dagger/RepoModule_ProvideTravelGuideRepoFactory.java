package com.expedia.bookings.dagger;

import com.expedia.bookings.repo.TravelGuideRepo;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.tripplanning.TravelGuideService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTravelGuideRepoFactory implements InterfaceC86007c<TravelGuideRepo> {
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<TravelGuideService> serviceProvider;

    public RepoModule_ProvideTravelGuideRepoFactory(InterfaceC83974a<TravelGuideService> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        this.serviceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideTravelGuideRepoFactory create(InterfaceC83974a<TravelGuideService> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        return new RepoModule_ProvideTravelGuideRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static TravelGuideRepo provideTravelGuideRepo(TravelGuideService travelGuideService, IContextInputProvider iContextInputProvider) {
        return (TravelGuideRepo) C86010f.m270122e(RepoModule.INSTANCE.provideTravelGuideRepo(travelGuideService, iContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public TravelGuideRepo get() {
        return provideTravelGuideRepo(this.serviceProvider.get(), this.contextInputProvider.get());
    }
}
