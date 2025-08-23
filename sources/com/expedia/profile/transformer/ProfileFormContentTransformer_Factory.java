package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileFormContentTransformer_Factory implements InterfaceC86007c<ProfileFormContentTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public ProfileFormContentTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
    }

    public static ProfileFormContentTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new ProfileFormContentTransformer_Factory(interfaceC83974a);
    }

    public static ProfileFormContentTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new ProfileFormContentTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileFormContentTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get());
    }
}
