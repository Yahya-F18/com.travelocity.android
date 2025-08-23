package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileComponentTransformer_Factory implements InterfaceC86007c<ProfileComponentTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public ProfileComponentTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static ProfileComponentTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new ProfileComponentTransformer_Factory(interfaceC83974a);
    }

    public static ProfileComponentTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new ProfileComponentTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileComponentTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
