package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileBulletedListTransformer_Factory implements InterfaceC86007c<ProfileBulletedListTransformer> {
    private final InterfaceC83974a<FragmentsToElementsResolver> resolverProvider;

    public ProfileBulletedListTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static ProfileBulletedListTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a) {
        return new ProfileBulletedListTransformer_Factory(interfaceC83974a);
    }

    public static ProfileBulletedListTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver) {
        return new ProfileBulletedListTransformer(fragmentsToElementsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileBulletedListTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
