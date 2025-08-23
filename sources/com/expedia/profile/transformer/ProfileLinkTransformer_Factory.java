package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileLinkTransformer_Factory implements InterfaceC86007c<ProfileLinkTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public ProfileLinkTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static ProfileLinkTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new ProfileLinkTransformer_Factory(interfaceC83974a);
    }

    public static ProfileLinkTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new ProfileLinkTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileLinkTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
