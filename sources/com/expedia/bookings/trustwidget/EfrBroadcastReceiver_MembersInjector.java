package com.expedia.bookings.trustwidget;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class EfrBroadcastReceiver_MembersInjector implements InterfaceC53110b<EfrBroadcastReceiver> {
    private final InterfaceC83974a<SendMessageEfrBroadcastReceiverDelegate> delegateProvider;

    public EfrBroadcastReceiver_MembersInjector(InterfaceC83974a<SendMessageEfrBroadcastReceiverDelegate> interfaceC83974a) {
        this.delegateProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<EfrBroadcastReceiver> create(InterfaceC83974a<SendMessageEfrBroadcastReceiverDelegate> interfaceC83974a) {
        return new EfrBroadcastReceiver_MembersInjector(interfaceC83974a);
    }

    public static void injectDelegate(EfrBroadcastReceiver efrBroadcastReceiver, SendMessageEfrBroadcastReceiverDelegate sendMessageEfrBroadcastReceiverDelegate) {
        efrBroadcastReceiver.delegate = sendMessageEfrBroadcastReceiverDelegate;
    }

    public void injectMembers(EfrBroadcastReceiver efrBroadcastReceiver) {
        injectDelegate(efrBroadcastReceiver, this.delegateProvider.get());
    }
}
