package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SecondaryButtonTransformer_Factory implements InterfaceC86007c<SecondaryButtonTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public SecondaryButtonTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static SecondaryButtonTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new SecondaryButtonTransformer_Factory(interfaceC83974a);
    }

    public static SecondaryButtonTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new SecondaryButtonTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public SecondaryButtonTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
