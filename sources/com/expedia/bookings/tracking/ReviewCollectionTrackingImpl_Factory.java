package com.expedia.bookings.tracking;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReviewCollectionTrackingImpl_Factory implements InterfaceC86007c<ReviewCollectionTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public ReviewCollectionTrackingImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2) {
        this.clickstreamTrackerProvider = interfaceC83974a;
        this.remoteLoggerProvider = interfaceC83974a2;
    }

    public static ReviewCollectionTrackingImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2) {
        return new ReviewCollectionTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ReviewCollectionTrackingImpl newInstance(Tracker tracker, RemoteLogger remoteLogger) {
        return new ReviewCollectionTrackingImpl(tracker, remoteLogger);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewCollectionTrackingImpl get() {
        return newInstance(this.clickstreamTrackerProvider.get(), this.remoteLoggerProvider.get());
    }
}
