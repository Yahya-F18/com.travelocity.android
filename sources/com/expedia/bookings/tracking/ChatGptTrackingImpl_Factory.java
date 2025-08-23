package com.expedia.bookings.tracking;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChatGptTrackingImpl_Factory implements InterfaceC86007c<ChatGptTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;

    public ChatGptTrackingImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static ChatGptTrackingImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new ChatGptTrackingImpl_Factory(interfaceC83974a);
    }

    public static ChatGptTrackingImpl newInstance(Tracker tracker) {
        return new ChatGptTrackingImpl(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public ChatGptTrackingImpl get() {
        return newInstance(this.clickstreamTrackerProvider.get());
    }
}
