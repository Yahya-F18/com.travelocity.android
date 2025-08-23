package com.expedia.legacy.tracking;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageSearchClickStreamTrackingImpl_Factory implements InterfaceC86007c<PackageSearchClickStreamTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickStreamTrackerProvider;

    public PackageSearchClickStreamTrackingImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickStreamTrackerProvider = interfaceC83974a;
    }

    public static PackageSearchClickStreamTrackingImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new PackageSearchClickStreamTrackingImpl_Factory(interfaceC83974a);
    }

    public static PackageSearchClickStreamTrackingImpl newInstance(Tracker tracker) {
        return new PackageSearchClickStreamTrackingImpl(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchClickStreamTrackingImpl get() {
        return newInstance(this.clickStreamTrackerProvider.get());
    }
}
