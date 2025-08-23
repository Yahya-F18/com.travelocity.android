package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileButtonTransformer_Factory implements InterfaceC86007c<ProfileButtonTransformer> {
    private final InterfaceC83974a<FragmentsToActionsResolver> resolverProvider;

    public ProfileButtonTransformer_Factory(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static ProfileButtonTransformer_Factory create(InterfaceC83974a<FragmentsToActionsResolver> interfaceC83974a) {
        return new ProfileButtonTransformer_Factory(interfaceC83974a);
    }

    public static ProfileButtonTransformer newInstance(FragmentsToActionsResolver fragmentsToActionsResolver) {
        return new ProfileButtonTransformer(fragmentsToActionsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileButtonTransformer get() {
        return newInstance(this.resolverProvider.get());
    }
}
