package com.expedia.profile.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UnhandledFragmentSystemEvent_Factory implements InterfaceC86007c<UnhandledFragmentSystemEvent> {
    private final InterfaceC83974a<String> pageNameProvider;

    public UnhandledFragmentSystemEvent_Factory(InterfaceC83974a<String> interfaceC83974a) {
        this.pageNameProvider = interfaceC83974a;
    }

    public static UnhandledFragmentSystemEvent_Factory create(InterfaceC83974a<String> interfaceC83974a) {
        return new UnhandledFragmentSystemEvent_Factory(interfaceC83974a);
    }

    public static UnhandledFragmentSystemEvent newInstance(String str) {
        return new UnhandledFragmentSystemEvent(str);
    }

    @Override // xt3.InterfaceC83974a
    public UnhandledFragmentSystemEvent get() {
        return newInstance(this.pageNameProvider.get());
    }
}
