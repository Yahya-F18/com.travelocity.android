package com.expedia.p125lx.dependency.dagger;

import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXTrackingModule_ProvideLXResultsTrackingFactory implements InterfaceC86007c<LXResultsTrackingSource> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;

    public LXTrackingModule_ProvideLXResultsTrackingFactory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static LXTrackingModule_ProvideLXResultsTrackingFactory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new LXTrackingModule_ProvideLXResultsTrackingFactory(interfaceC83974a);
    }

    public static LXResultsTrackingSource provideLXResultsTracking(Tracker tracker) {
        return (LXResultsTrackingSource) C86010f.m270122e(LXTrackingModule.INSTANCE.provideLXResultsTracking(tracker));
    }

    @Override // xt3.InterfaceC83974a
    public LXResultsTrackingSource get() {
        return provideLXResultsTracking(this.clickstreamTrackerProvider.get());
    }
}
