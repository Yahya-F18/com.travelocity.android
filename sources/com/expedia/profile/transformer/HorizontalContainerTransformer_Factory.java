package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HorizontalContainerTransformer_Factory implements InterfaceC86007c<HorizontalContainerTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> resolverProvider;

    public HorizontalContainerTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static HorizontalContainerTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new HorizontalContainerTransformer_Factory(interfaceC83974a);
    }

    public static HorizontalContainerTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new HorizontalContainerTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public HorizontalContainerTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
