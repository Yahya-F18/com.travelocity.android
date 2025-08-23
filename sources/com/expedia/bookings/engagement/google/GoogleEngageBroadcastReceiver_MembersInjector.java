package com.expedia.bookings.engagement.google;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class GoogleEngageBroadcastReceiver_MembersInjector implements InterfaceC53110b<GoogleEngageBroadcastReceiver> {
    private final InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> delegateProvider;

    public GoogleEngageBroadcastReceiver_MembersInjector(InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> interfaceC83974a) {
        this.delegateProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<GoogleEngageBroadcastReceiver> create(InterfaceC83974a<GoogleEngageBroadcastReceiverDelegate> interfaceC83974a) {
        return new GoogleEngageBroadcastReceiver_MembersInjector(interfaceC83974a);
    }

    public static void injectDelegate(GoogleEngageBroadcastReceiver googleEngageBroadcastReceiver, GoogleEngageBroadcastReceiverDelegate googleEngageBroadcastReceiverDelegate) {
        googleEngageBroadcastReceiver.delegate = googleEngageBroadcastReceiverDelegate;
    }

    public void injectMembers(GoogleEngageBroadcastReceiver googleEngageBroadcastReceiver) {
        injectDelegate(googleEngageBroadcastReceiver, this.delegateProvider.get());
    }
}
