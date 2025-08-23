package com.expedia.communications.p109vm;

import com.expedia.communications.tracking.CommunicationCenterTracking;
import tj0.InterfaceC72640c0;
import ur1.C76257d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MessagePreviewsViewModelImpl_Factory implements InterfaceC86007c<MessagePreviewsViewModelImpl> {
    private final InterfaceC83974a<C76257d> commCenterClickProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public MessagePreviewsViewModelImpl_Factory(InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a, InterfaceC83974a<C76257d> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        this.communicationCenterTrackingProvider = interfaceC83974a;
        this.commCenterClickProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
    }

    public static MessagePreviewsViewModelImpl_Factory create(InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a, InterfaceC83974a<C76257d> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        return new MessagePreviewsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MessagePreviewsViewModelImpl newInstance(CommunicationCenterTracking communicationCenterTracking, C76257d c76257d, InterfaceC72640c0 interfaceC72640c0) {
        return new MessagePreviewsViewModelImpl(communicationCenterTracking, c76257d, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public MessagePreviewsViewModelImpl get() {
        return newInstance(this.communicationCenterTrackingProvider.get(), this.commCenterClickProvider.get(), this.rumTrackerProvider.get());
    }
}
