package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.profile.personalinfo.EventFlowProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileVerticalComponentTransformer_Factory implements InterfaceC86007c<ProfileVerticalComponentTransformer> {
    private final InterfaceC83974a<ProfileButtonTransformer> buttonTransformerProvider;
    private final InterfaceC83974a<EventFlowProvider> eventFlowProvider;
    private final InterfaceC83974a<FragmentsToElementsResolver> fragmentsToElementsResolverProvider;

    public ProfileVerticalComponentTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a, InterfaceC83974a<EventFlowProvider> interfaceC83974a2, InterfaceC83974a<ProfileButtonTransformer> interfaceC83974a3) {
        this.fragmentsToElementsResolverProvider = interfaceC83974a;
        this.eventFlowProvider = interfaceC83974a2;
        this.buttonTransformerProvider = interfaceC83974a3;
    }

    public static ProfileVerticalComponentTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a, InterfaceC83974a<EventFlowProvider> interfaceC83974a2, InterfaceC83974a<ProfileButtonTransformer> interfaceC83974a3) {
        return new ProfileVerticalComponentTransformer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ProfileVerticalComponentTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver, EventFlowProvider eventFlowProvider, ProfileButtonTransformer profileButtonTransformer) {
        return new ProfileVerticalComponentTransformer(fragmentsToElementsResolver, eventFlowProvider, profileButtonTransformer);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileVerticalComponentTransformer get() {
        return newInstance(this.fragmentsToElementsResolverProvider.get(), this.eventFlowProvider.get(), this.buttonTransformerProvider.get());
    }
}
