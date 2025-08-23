package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PresentUITransformer_Factory implements InterfaceC86007c<PresentUITransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public PresentUITransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static PresentUITransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new PresentUITransformer_Factory(interfaceC83974a);
    }

    public static PresentUITransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new PresentUITransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public PresentUITransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
