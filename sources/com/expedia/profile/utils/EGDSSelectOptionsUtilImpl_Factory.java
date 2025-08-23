package com.expedia.profile.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSSelectOptionsUtilImpl_Factory implements InterfaceC86007c<EGDSSelectOptionsUtilImpl> {
    private final InterfaceC83974a<InputHolder> inputHolderProvider;

    public EGDSSelectOptionsUtilImpl_Factory(InterfaceC83974a<InputHolder> interfaceC83974a) {
        this.inputHolderProvider = interfaceC83974a;
    }

    public static EGDSSelectOptionsUtilImpl_Factory create(InterfaceC83974a<InputHolder> interfaceC83974a) {
        return new EGDSSelectOptionsUtilImpl_Factory(interfaceC83974a);
    }

    public static EGDSSelectOptionsUtilImpl newInstance(InputHolder inputHolder) {
        return new EGDSSelectOptionsUtilImpl(inputHolder);
    }

    @Override // xt3.InterfaceC83974a
    public EGDSSelectOptionsUtilImpl get() {
        return newInstance(this.inputHolderProvider.get());
    }
}
