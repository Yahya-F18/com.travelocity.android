package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EgdsSectionContainerTransformer_Factory implements InterfaceC86007c<EgdsSectionContainerTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public EgdsSectionContainerTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static EgdsSectionContainerTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new EgdsSectionContainerTransformer_Factory(interfaceC83974a);
    }

    public static EgdsSectionContainerTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new EgdsSectionContainerTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public EgdsSectionContainerTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
