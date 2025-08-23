package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PushUITransformer_Factory implements InterfaceC86007c<PushUITransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public PushUITransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static PushUITransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new PushUITransformer_Factory(interfaceC83974a);
    }

    public static PushUITransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new PushUITransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public PushUITransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
