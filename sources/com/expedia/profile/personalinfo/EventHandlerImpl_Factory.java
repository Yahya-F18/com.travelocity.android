package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EventHandlerImpl_Factory implements InterfaceC86007c<EventHandlerImpl> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<EventFlowProvider> flowProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public EventHandlerImpl_Factory(InterfaceC83974a<EventFlowProvider> interfaceC83974a, InterfaceC83974a<CoroutineHelper> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.flowProvider = interfaceC83974a;
        this.coroutineHelperProvider = interfaceC83974a2;
        this.ioCoroutineDispatcherProvider = interfaceC83974a3;
    }

    public static EventHandlerImpl_Factory create(InterfaceC83974a<EventFlowProvider> interfaceC83974a, InterfaceC83974a<CoroutineHelper> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new EventHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static EventHandlerImpl newInstance(EventFlowProvider eventFlowProvider, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return new EventHandlerImpl(eventFlowProvider, coroutineHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public EventHandlerImpl get() {
        return newInstance(this.flowProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
