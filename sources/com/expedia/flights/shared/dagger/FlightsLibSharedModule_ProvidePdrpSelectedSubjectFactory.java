package com.expedia.flights.shared.dagger;

import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvidePdrpSelectedSubjectFactory implements InterfaceC86007c<C78331a<PdrpSelectedState>> {
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvidePdrpSelectedSubjectFactory(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static FlightsLibSharedModule_ProvidePdrpSelectedSubjectFactory create(FlightsLibSharedModule flightsLibSharedModule) {
        return new FlightsLibSharedModule_ProvidePdrpSelectedSubjectFactory(flightsLibSharedModule);
    }

    public static C78331a<PdrpSelectedState> providePdrpSelectedSubject(FlightsLibSharedModule flightsLibSharedModule) {
        return (C78331a) C86010f.m270122e(flightsLibSharedModule.providePdrpSelectedSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<PdrpSelectedState> get() {
        return providePdrpSelectedSubject(this.module);
    }
}
