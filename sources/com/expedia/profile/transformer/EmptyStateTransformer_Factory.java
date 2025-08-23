package com.expedia.profile.transformer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EmptyStateTransformer_Factory implements InterfaceC86007c<EmptyStateTransformer> {
    private final InterfaceC83974a<PrimaryButtonTransformer> primaryTransformerProvider;

    public EmptyStateTransformer_Factory(InterfaceC83974a<PrimaryButtonTransformer> interfaceC83974a) {
        this.primaryTransformerProvider = interfaceC83974a;
    }

    public static EmptyStateTransformer_Factory create(InterfaceC83974a<PrimaryButtonTransformer> interfaceC83974a) {
        return new EmptyStateTransformer_Factory(interfaceC83974a);
    }

    public static EmptyStateTransformer newInstance(PrimaryButtonTransformer primaryButtonTransformer) {
        return new EmptyStateTransformer(primaryButtonTransformer);
    }

    @Override // xt3.InterfaceC83974a
    public EmptyStateTransformer get() {
        return newInstance(this.primaryTransformerProvider.get());
    }
}
