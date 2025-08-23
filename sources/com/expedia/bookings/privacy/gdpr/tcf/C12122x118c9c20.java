package com.expedia.bookings.privacy.gdpr.tcf;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.privacy.gdpr.tcf.TcfUiModule;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.privacy.gdpr.tcf.TcfUiModule_TcfEventFlowModule_ProvidesTcfEventMutableSharedFlowFactory */
/* loaded from: classes4.dex */
public final class C12122x118c9c20 implements InterfaceC86007c<InterfaceC5595d0<TcfEvent>> {

    /* renamed from: com.expedia.bookings.privacy.gdpr.tcf.TcfUiModule_TcfEventFlowModule_ProvidesTcfEventMutableSharedFlowFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C12122x118c9c20 INSTANCE = new C12122x118c9c20();

        private InstanceHolder() {
        }
    }

    public static C12122x118c9c20 create() {
        return InstanceHolder.INSTANCE;
    }

    public static InterfaceC5595d0<TcfEvent> providesTcfEventMutableSharedFlow() {
        return (InterfaceC5595d0) C86010f.m270122e(TcfUiModule.TcfEventFlowModule.INSTANCE.providesTcfEventMutableSharedFlow());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC5595d0<TcfEvent> get() {
        return providesTcfEventMutableSharedFlow();
    }
}
