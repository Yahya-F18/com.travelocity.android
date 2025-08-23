package com.expedia.bookings.dagger;

import com.expedia.bookings.services.travelgraph.TravelGraphRepo;
import com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTravelGraphRepoFactory implements InterfaceC86007c<TravelGraphRepo> {
    private final InterfaceC83974a<TravelGraphRepoImpl> implProvider;

    public RepoModule_ProvideTravelGraphRepoFactory(InterfaceC83974a<TravelGraphRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideTravelGraphRepoFactory create(InterfaceC83974a<TravelGraphRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideTravelGraphRepoFactory(interfaceC83974a);
    }

    public static TravelGraphRepo provideTravelGraphRepo(TravelGraphRepoImpl travelGraphRepoImpl) {
        return (TravelGraphRepo) C86010f.m270122e(RepoModule.INSTANCE.provideTravelGraphRepo(travelGraphRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelGraphRepo get() {
        return provideTravelGraphRepo(this.implProvider.get());
    }
}
