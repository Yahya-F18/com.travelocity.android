package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.receiver.TcfBroadcastReceiver;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BroadcastReceiverModule_ProvideBroadcastReceiverFactory implements InterfaceC86007c<TcfBroadcastReceiver> {
    private final InterfaceC83974a<GdprConsentManager> managerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public BroadcastReceiverModule_ProvideBroadcastReceiverFactory(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.managerProvider = interfaceC83974a;
        this.scopeProvider = interfaceC83974a2;
    }

    public static BroadcastReceiverModule_ProvideBroadcastReceiverFactory create(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new BroadcastReceiverModule_ProvideBroadcastReceiverFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static TcfBroadcastReceiver provideBroadcastReceiver(GdprConsentManager gdprConsentManager, InterfaceC84103o0 interfaceC84103o0) {
        return (TcfBroadcastReceiver) C86010f.m270122e(BroadcastReceiverModule.INSTANCE.provideBroadcastReceiver(gdprConsentManager, interfaceC84103o0));
    }

    @Override // xt3.InterfaceC83974a
    public TcfBroadcastReceiver get() {
        return provideBroadcastReceiver(this.managerProvider.get(), this.scopeProvider.get());
    }
}
