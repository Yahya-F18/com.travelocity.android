package com.expedia.profile.transformer;

import com.expedia.profile.utils.EGDSInputTypeUtil;
import com.expedia.profile.utils.InputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TextInputFieldToEGCTransformer_Factory implements InterfaceC86007c<TextInputFieldToEGCTransformer> {
    private final InterfaceC83974a<InputHolder> inputHolderProvider;
    private final InterfaceC83974a<EGDSInputTypeUtil> inputTypeUtilProvider;

    public TextInputFieldToEGCTransformer_Factory(InterfaceC83974a<EGDSInputTypeUtil> interfaceC83974a, InterfaceC83974a<InputHolder> interfaceC83974a2) {
        this.inputTypeUtilProvider = interfaceC83974a;
        this.inputHolderProvider = interfaceC83974a2;
    }

    public static TextInputFieldToEGCTransformer_Factory create(InterfaceC83974a<EGDSInputTypeUtil> interfaceC83974a, InterfaceC83974a<InputHolder> interfaceC83974a2) {
        return new TextInputFieldToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TextInputFieldToEGCTransformer newInstance(EGDSInputTypeUtil eGDSInputTypeUtil, InputHolder inputHolder) {
        return new TextInputFieldToEGCTransformer(eGDSInputTypeUtil, inputHolder);
    }

    @Override // xt3.InterfaceC83974a
    public TextInputFieldToEGCTransformer get() {
        return newInstance(this.inputTypeUtilProvider.get(), this.inputHolderProvider.get());
    }
}
