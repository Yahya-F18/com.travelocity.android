package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PopUITransformer_Factory implements InterfaceC86007c<PopUITransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public PopUITransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static PopUITransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new PopUITransformer_Factory(interfaceC83974a);
    }

    public static PopUITransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new PopUITransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public PopUITransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
