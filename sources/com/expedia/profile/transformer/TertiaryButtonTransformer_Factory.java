package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TertiaryButtonTransformer_Factory implements InterfaceC86007c<TertiaryButtonTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public TertiaryButtonTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static TertiaryButtonTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new TertiaryButtonTransformer_Factory(interfaceC83974a);
    }

    public static TertiaryButtonTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new TertiaryButtonTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public TertiaryButtonTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
