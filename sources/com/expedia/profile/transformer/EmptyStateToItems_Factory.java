package com.expedia.profile.transformer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EmptyStateToItems_Factory implements InterfaceC86007c<EmptyStateToItems> {
    private final InterfaceC83974a<ButtonToEGCTransformer> buttonTransformerProvider;

    public EmptyStateToItems_Factory(InterfaceC83974a<ButtonToEGCTransformer> interfaceC83974a) {
        this.buttonTransformerProvider = interfaceC83974a;
    }

    public static EmptyStateToItems_Factory create(InterfaceC83974a<ButtonToEGCTransformer> interfaceC83974a) {
        return new EmptyStateToItems_Factory(interfaceC83974a);
    }

    public static EmptyStateToItems newInstance(ButtonToEGCTransformer buttonToEGCTransformer) {
        return new EmptyStateToItems(buttonToEGCTransformer);
    }

    @Override // xt3.InterfaceC83974a
    public EmptyStateToItems get() {
        return newInstance(this.buttonTransformerProvider.get());
    }
}
