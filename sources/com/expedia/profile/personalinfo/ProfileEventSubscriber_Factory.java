package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.profile.action.resolver.SDUIActionResolver;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileEventSubscriber_Factory implements InterfaceC86007c<ProfileEventSubscriber> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<EventFlowProvider> flowProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<NativeActionHandler> nativeActionHandlerProvider;
    private final InterfaceC83974a<SDUIActionResolver> sduiActionResolverProvider;

    public ProfileEventSubscriber_Factory(InterfaceC83974a<SDUIActionResolver> interfaceC83974a, InterfaceC83974a<NativeActionHandler> interfaceC83974a2, InterfaceC83974a<EventFlowProvider> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        this.sduiActionResolverProvider = interfaceC83974a;
        this.nativeActionHandlerProvider = interfaceC83974a2;
        this.flowProvider = interfaceC83974a3;
        this.coroutineHelperProvider = interfaceC83974a4;
        this.ioCoroutineDispatcherProvider = interfaceC83974a5;
    }

    public static ProfileEventSubscriber_Factory create(InterfaceC83974a<SDUIActionResolver> interfaceC83974a, InterfaceC83974a<NativeActionHandler> interfaceC83974a2, InterfaceC83974a<EventFlowProvider> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        return new ProfileEventSubscriber_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ProfileEventSubscriber newInstance(SDUIActionResolver sDUIActionResolver, NativeActionHandler nativeActionHandler, EventFlowProvider eventFlowProvider, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return new ProfileEventSubscriber(sDUIActionResolver, nativeActionHandler, eventFlowProvider, coroutineHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileEventSubscriber get() {
        return newInstance(this.sduiActionResolverProvider.get(), this.nativeActionHandlerProvider.get(), this.flowProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
