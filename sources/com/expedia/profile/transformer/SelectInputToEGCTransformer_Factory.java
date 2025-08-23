package com.expedia.profile.transformer;

import com.expedia.profile.utils.InputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SelectInputToEGCTransformer_Factory implements InterfaceC86007c<SelectInputToEGCTransformer> {
    private final InterfaceC83974a<InputHolder> inputHolderProvider;

    public SelectInputToEGCTransformer_Factory(InterfaceC83974a<InputHolder> interfaceC83974a) {
        this.inputHolderProvider = interfaceC83974a;
    }

    public static SelectInputToEGCTransformer_Factory create(InterfaceC83974a<InputHolder> interfaceC83974a) {
        return new SelectInputToEGCTransformer_Factory(interfaceC83974a);
    }

    public static SelectInputToEGCTransformer newInstance(InputHolder inputHolder) {
        return new SelectInputToEGCTransformer(inputHolder);
    }

    @Override // xt3.InterfaceC83974a
    public SelectInputToEGCTransformer get() {
        return newInstance(this.inputHolderProvider.get());
    }
}
