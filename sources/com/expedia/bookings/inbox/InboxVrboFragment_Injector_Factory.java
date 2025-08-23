package com.expedia.bookings.inbox;

import com.expedia.bookings.inbox.InboxVrboFragment;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InboxVrboFragment_Injector_Factory implements InterfaceC86007c<InboxVrboFragment.Injector> {
    private final InterfaceC83974a<InboxVrboFragment.Dependencies> dependenciesProvider;

    public InboxVrboFragment_Injector_Factory(InterfaceC83974a<InboxVrboFragment.Dependencies> interfaceC83974a) {
        this.dependenciesProvider = interfaceC83974a;
    }

    public static InboxVrboFragment_Injector_Factory create(InterfaceC83974a<InboxVrboFragment.Dependencies> interfaceC83974a) {
        return new InboxVrboFragment_Injector_Factory(interfaceC83974a);
    }

    public static InboxVrboFragment.Injector newInstance(InboxVrboFragment.Dependencies dependencies) {
        return new InboxVrboFragment.Injector(dependencies);
    }

    @Override // xt3.InterfaceC83974a
    public InboxVrboFragment.Injector get() {
        return newInstance(this.dependenciesProvider.get());
    }
}
