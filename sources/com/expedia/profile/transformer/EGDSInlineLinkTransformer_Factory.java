package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSInlineLinkTransformer_Factory implements InterfaceC86007c<EGDSInlineLinkTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public EGDSInlineLinkTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static EGDSInlineLinkTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new EGDSInlineLinkTransformer_Factory(interfaceC83974a);
    }

    public static EGDSInlineLinkTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new EGDSInlineLinkTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public EGDSInlineLinkTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
