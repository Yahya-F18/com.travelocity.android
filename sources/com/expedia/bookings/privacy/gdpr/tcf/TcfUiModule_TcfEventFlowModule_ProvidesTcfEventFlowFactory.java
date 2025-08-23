package com.expedia.bookings.privacy.gdpr.tcf;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.privacy.gdpr.tcf.TcfUiModule;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TcfUiModule_TcfEventFlowModule_ProvidesTcfEventFlowFactory implements InterfaceC86007c<InterfaceC5605i0<TcfEvent>> {
    private final InterfaceC83974a<InterfaceC5595d0<TcfEvent>> implProvider;

    public TcfUiModule_TcfEventFlowModule_ProvidesTcfEventFlowFactory(InterfaceC83974a<InterfaceC5595d0<TcfEvent>> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static TcfUiModule_TcfEventFlowModule_ProvidesTcfEventFlowFactory create(InterfaceC83974a<InterfaceC5595d0<TcfEvent>> interfaceC83974a) {
        return new TcfUiModule_TcfEventFlowModule_ProvidesTcfEventFlowFactory(interfaceC83974a);
    }

    public static InterfaceC5605i0<TcfEvent> providesTcfEventFlow(InterfaceC5595d0<TcfEvent> interfaceC5595d0) {
        return (InterfaceC5605i0) C86010f.m270122e(TcfUiModule.TcfEventFlowModule.INSTANCE.providesTcfEventFlow(interfaceC5595d0));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC5605i0<TcfEvent> get() {
        return providesTcfEventFlow(this.implProvider.get());
    }
}
