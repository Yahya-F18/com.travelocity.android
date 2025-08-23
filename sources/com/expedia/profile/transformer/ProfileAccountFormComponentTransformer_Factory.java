package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileAccountFormComponentTransformer_Factory implements InterfaceC86007c<ProfileAccountFormComponentTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public ProfileAccountFormComponentTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static ProfileAccountFormComponentTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new ProfileAccountFormComponentTransformer_Factory(interfaceC83974a);
    }

    public static ProfileAccountFormComponentTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new ProfileAccountFormComponentTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileAccountFormComponentTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
