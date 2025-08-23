package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SlimCardTransformer_Factory implements InterfaceC86007c<SlimCardTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public SlimCardTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static SlimCardTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new SlimCardTransformer_Factory(interfaceC83974a);
    }

    public static SlimCardTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new SlimCardTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public SlimCardTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
