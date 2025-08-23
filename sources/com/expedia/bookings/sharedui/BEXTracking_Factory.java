package com.expedia.bookings.sharedui;

import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BEXTracking_Factory implements InterfaceC86007c<BEXTracking> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;

    public BEXTracking_Factory(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.clickstreamTrackerProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static BEXTracking_Factory create(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new BEXTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BEXTracking newInstance(Tracker tracker, C19427e c19427e) {
        return new BEXTracking(tracker, c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public BEXTracking get() {
        return newInstance(this.clickstreamTrackerProvider.get(), this.gsonProvider.get());
    }
}
