package com.expedia.profile.transformer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileBulletedListToEGCTransformer_Factory implements InterfaceC86007c<ProfileBulletedListToEGCTransformer> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsToItemsResolverProvider;

    public ProfileBulletedListToEGCTransformer_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a) {
        this.elementsToItemsResolverProvider = interfaceC83974a;
    }

    public static ProfileBulletedListToEGCTransformer_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a) {
        return new ProfileBulletedListToEGCTransformer_Factory(interfaceC83974a);
    }

    public static ProfileBulletedListToEGCTransformer newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver) {
        return new ProfileBulletedListToEGCTransformer(elementsToEGCItemsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileBulletedListToEGCTransformer get() {
        return newInstance(this.elementsToItemsResolverProvider.get());
    }
}
