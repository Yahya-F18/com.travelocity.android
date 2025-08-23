package com.expedia.bookings.engagement.google;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageBroadcastReceiver_Factory implements InterfaceC86007c<GoogleEngageBroadcastReceiver> {
    private final InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> delegateProvider;

    public GoogleEngageBroadcastReceiver_Factory(InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> interfaceC83974a) {
        this.delegateProvider = interfaceC83974a;
    }

    public static GoogleEngageBroadcastReceiver_Factory create(InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> interfaceC83974a) {
        return new GoogleEngageBroadcastReceiver_Factory(interfaceC83974a);
    }

    public static GoogleEngageBroadcastReceiver newInstance() {
        return new GoogleEngageBroadcastReceiver();
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageBroadcastReceiver get() {
        GoogleEngageBroadcastReceiver googleEngageBroadcastReceiverNewInstance = newInstance();
        GoogleEngageBroadcastReceiver_MembersInjector.injectDelegate(googleEngageBroadcastReceiverNewInstance, this.delegateProvider.get());
        return googleEngageBroadcastReceiverNewInstance;
    }
}
