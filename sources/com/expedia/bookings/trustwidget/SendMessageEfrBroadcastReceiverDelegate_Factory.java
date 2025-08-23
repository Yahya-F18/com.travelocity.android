package com.expedia.bookings.trustwidget;

import com.expedia.bookings.androidcommon.trustwidget.EFRService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SendMessageEfrBroadcastReceiverDelegate_Factory implements InterfaceC86007c<SendMessageEfrBroadcastReceiverDelegate> {
    private final InterfaceC83974a<EFRService> sendMessageEFRServiceProvider;

    public SendMessageEfrBroadcastReceiverDelegate_Factory(InterfaceC83974a<EFRService> interfaceC83974a) {
        this.sendMessageEFRServiceProvider = interfaceC83974a;
    }

    public static SendMessageEfrBroadcastReceiverDelegate_Factory create(InterfaceC83974a<EFRService> interfaceC83974a) {
        return new SendMessageEfrBroadcastReceiverDelegate_Factory(interfaceC83974a);
    }

    public static SendMessageEfrBroadcastReceiverDelegate newInstance(EFRService eFRService) {
        return new SendMessageEfrBroadcastReceiverDelegate(eFRService);
    }

    @Override // xt3.InterfaceC83974a
    public SendMessageEfrBroadcastReceiverDelegate get() {
        return newInstance(this.sendMessageEFRServiceProvider.get());
    }
}
