package com.expedia.bookings.dagger;

import android.location.Location;
import vt3.AbstractC78335e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LocationModule_ProvidesLastKnownLocationSubjectFactory implements InterfaceC86007c<AbstractC78335e<Location>> {
    private final LocationModule module;

    public LocationModule_ProvidesLastKnownLocationSubjectFactory(LocationModule locationModule) {
        this.module = locationModule;
    }

    public static LocationModule_ProvidesLastKnownLocationSubjectFactory create(LocationModule locationModule) {
        return new LocationModule_ProvidesLastKnownLocationSubjectFactory(locationModule);
    }

    public static AbstractC78335e<Location> providesLastKnownLocationSubject(LocationModule locationModule) {
        return (AbstractC78335e) C86010f.m270122e(locationModule.providesLastKnownLocationSubject());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC78335e<Location> get() {
        return providesLastKnownLocationSubject(this.module);
    }
}
