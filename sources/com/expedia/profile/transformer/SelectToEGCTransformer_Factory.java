package com.expedia.profile.transformer;

import com.expedia.profile.utils.EGDSSelectOptionsUtil;
import com.expedia.profile.utils.InputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SelectToEGCTransformer_Factory implements InterfaceC86007c<SelectToEGCTransformer> {
    private final InterfaceC83974a<InputHolder> inputHolderProvider;
    private final InterfaceC83974a<EGDSSelectOptionsUtil> selectOptionsUtilProvider;

    public SelectToEGCTransformer_Factory(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<EGDSSelectOptionsUtil> interfaceC83974a2) {
        this.inputHolderProvider = interfaceC83974a;
        this.selectOptionsUtilProvider = interfaceC83974a2;
    }

    public static SelectToEGCTransformer_Factory create(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<EGDSSelectOptionsUtil> interfaceC83974a2) {
        return new SelectToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SelectToEGCTransformer newInstance(InputHolder inputHolder, EGDSSelectOptionsUtil eGDSSelectOptionsUtil) {
        return new SelectToEGCTransformer(inputHolder, eGDSSelectOptionsUtil);
    }

    @Override // xt3.InterfaceC83974a
    public SelectToEGCTransformer get() {
        return newInstance(this.inputHolderProvider.get(), this.selectOptionsUtilProvider.get());
    }
}
