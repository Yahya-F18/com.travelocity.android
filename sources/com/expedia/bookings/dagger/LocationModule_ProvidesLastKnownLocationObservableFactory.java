package com.expedia.bookings.dagger;

import android.location.Location;
import vt3.AbstractC78335e;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LocationModule_ProvidesLastKnownLocationObservableFactory implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final LocationModule module;
    private final InterfaceC83974a<AbstractC78335e<Location>> subjectProvider;

    public LocationModule_ProvidesLastKnownLocationObservableFactory(LocationModule locationModule, InterfaceC83974a<AbstractC78335e<Location>> interfaceC83974a) {
        this.module = locationModule;
        this.subjectProvider = interfaceC83974a;
    }

    public static LocationModule_ProvidesLastKnownLocationObservableFactory create(LocationModule locationModule, InterfaceC83974a<AbstractC78335e<Location>> interfaceC83974a) {
        return new LocationModule_ProvidesLastKnownLocationObservableFactory(locationModule, interfaceC83974a);
    }

    public static AbstractC80849q<Location> providesLastKnownLocationObservable(LocationModule locationModule, AbstractC78335e<Location> abstractC78335e) {
        return (AbstractC80849q) C86010f.m270122e(locationModule.providesLastKnownLocationObservable(abstractC78335e));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return providesLastKnownLocationObservable(this.module, this.subjectProvider.get());
    }
}
