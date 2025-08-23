package com.expedia.profile.dashboard;

import androidx.core.app.C3747q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UniversalProfileContextProviderImpl_Factory implements InterfaceC86007c<UniversalProfileContextProviderImpl> {
    private final InterfaceC83974a<C3747q> notificationManagerCompatProvider;

    public UniversalProfileContextProviderImpl_Factory(InterfaceC83974a<C3747q> interfaceC83974a) {
        this.notificationManagerCompatProvider = interfaceC83974a;
    }

    public static UniversalProfileContextProviderImpl_Factory create(InterfaceC83974a<C3747q> interfaceC83974a) {
        return new UniversalProfileContextProviderImpl_Factory(interfaceC83974a);
    }

    public static UniversalProfileContextProviderImpl newInstance(C3747q c3747q) {
        return new UniversalProfileContextProviderImpl(c3747q);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalProfileContextProviderImpl get() {
        return newInstance(this.notificationManagerCompatProvider.get());
    }
}
