package com.expedia.bookings.dagger;

import android.location.Location;
import vt3.AbstractC78335e;
import ws3.InterfaceC80856x;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LocationModule_ProvidesLastKnownLocationObserverFactory implements InterfaceC86007c<InterfaceC80856x<Location>> {
    private final LocationModule module;
    private final InterfaceC83974a<AbstractC78335e<Location>> subjectProvider;

    public LocationModule_ProvidesLastKnownLocationObserverFactory(LocationModule locationModule, InterfaceC83974a<AbstractC78335e<Location>> interfaceC83974a) {
        this.module = locationModule;
        this.subjectProvider = interfaceC83974a;
    }

    public static LocationModule_ProvidesLastKnownLocationObserverFactory create(LocationModule locationModule, InterfaceC83974a<AbstractC78335e<Location>> interfaceC83974a) {
        return new LocationModule_ProvidesLastKnownLocationObserverFactory(locationModule, interfaceC83974a);
    }

    public static InterfaceC80856x<Location> providesLastKnownLocationObserver(LocationModule locationModule, AbstractC78335e<Location> abstractC78335e) {
        return (InterfaceC80856x) C86010f.m270122e(locationModule.providesLastKnownLocationObserver(abstractC78335e));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC80856x<Location> get() {
        return providesLastKnownLocationObserver(this.module, this.subjectProvider.get());
    }
}
