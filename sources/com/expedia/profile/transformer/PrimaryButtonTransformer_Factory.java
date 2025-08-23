package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PrimaryButtonTransformer_Factory implements InterfaceC86007c<PrimaryButtonTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public PrimaryButtonTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static PrimaryButtonTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new PrimaryButtonTransformer_Factory(interfaceC83974a);
    }

    public static PrimaryButtonTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new PrimaryButtonTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public PrimaryButtonTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
