package com.expedia.p125lx.tracking;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXResultsTracking_Factory implements InterfaceC86007c<LXResultsTracking> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;

    public LXResultsTracking_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static LXResultsTracking_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new LXResultsTracking_Factory(interfaceC83974a);
    }

    public static LXResultsTracking newInstance(Tracker tracker) {
        return new LXResultsTracking(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public LXResultsTracking get() {
        return newInstance(this.clickstreamTrackerProvider.get());
    }
}
