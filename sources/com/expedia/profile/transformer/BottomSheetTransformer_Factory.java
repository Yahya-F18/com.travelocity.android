package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BottomSheetTransformer_Factory implements InterfaceC86007c<BottomSheetTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public BottomSheetTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static BottomSheetTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new BottomSheetTransformer_Factory(interfaceC83974a);
    }

    public static BottomSheetTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new BottomSheetTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public BottomSheetTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
