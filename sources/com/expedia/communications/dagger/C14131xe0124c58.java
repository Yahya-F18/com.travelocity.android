package com.expedia.communications.dagger;

import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.tracking.CommunicationCenterTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterTracking$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14131xe0124c58 implements InterfaceC86007c<CommunicationCenterTracking> {
    private final InterfaceC83974a<CommunicationCenterTrackingImpl> implProvider;
    private final CommunicationsModule module;

    public C14131xe0124c58(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterTrackingImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14131xe0124c58 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterTrackingImpl> interfaceC83974a) {
        return new C14131xe0124c58(communicationsModule, interfaceC83974a);
    }

    public static CommunicationCenterTracking provideCommunicationCenterTracking$communications_release(CommunicationsModule communicationsModule, CommunicationCenterTrackingImpl communicationCenterTrackingImpl) {
        return (CommunicationCenterTracking) C86010f.m270122e(communicationsModule.provideCommunicationCenterTracking$communications_release(communicationCenterTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterTracking get() {
        return provideCommunicationCenterTracking$communications_release(this.module, this.implProvider.get());
    }
}
