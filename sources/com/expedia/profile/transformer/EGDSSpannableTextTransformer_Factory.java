package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSSpannableTextTransformer_Factory implements InterfaceC86007c<EGDSSpannableTextTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> resolverProvider;

    public EGDSSpannableTextTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static EGDSSpannableTextTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new EGDSSpannableTextTransformer_Factory(interfaceC83974a);
    }

    public static EGDSSpannableTextTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new EGDSSpannableTextTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public EGDSSpannableTextTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
