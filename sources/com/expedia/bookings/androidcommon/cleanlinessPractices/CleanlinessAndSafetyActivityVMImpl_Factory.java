package com.expedia.bookings.androidcommon.cleanlinessPractices;

import com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview.CleanlinessAndSafetyAdapter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyActivityVMImpl_Factory implements InterfaceC86007c<CleanlinessAndSafetyActivityVMImpl> {
    private final InterfaceC83974a<CleanlinessAndSafetyAdapter> adapterProvider;

    public CleanlinessAndSafetyActivityVMImpl_Factory(InterfaceC83974a<CleanlinessAndSafetyAdapter> interfaceC83974a) {
        this.adapterProvider = interfaceC83974a;
    }

    public static CleanlinessAndSafetyActivityVMImpl_Factory create(InterfaceC83974a<CleanlinessAndSafetyAdapter> interfaceC83974a) {
        return new CleanlinessAndSafetyActivityVMImpl_Factory(interfaceC83974a);
    }

    public static CleanlinessAndSafetyActivityVMImpl newInstance(CleanlinessAndSafetyAdapter cleanlinessAndSafetyAdapter) {
        return new CleanlinessAndSafetyActivityVMImpl(cleanlinessAndSafetyAdapter);
    }

    @Override // xt3.InterfaceC83974a
    public CleanlinessAndSafetyActivityVMImpl get() {
        return newInstance(this.adapterProvider.get());
    }
}
