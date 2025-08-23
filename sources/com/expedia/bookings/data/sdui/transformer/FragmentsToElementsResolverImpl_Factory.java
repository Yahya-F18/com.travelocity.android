package com.expedia.bookings.data.sdui.transformer;

import java.util.Map;
import ma.InterfaceC46486m0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FragmentsToElementsResolverImpl_Factory implements InterfaceC86007c<FragmentsToElementsResolverImpl> {
    private final InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>>> transformersMapProvider;

    public FragmentsToElementsResolverImpl_Factory(InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>>> interfaceC83974a) {
        this.transformersMapProvider = interfaceC83974a;
    }

    public static FragmentsToElementsResolverImpl_Factory create(InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>>> interfaceC83974a) {
        return new FragmentsToElementsResolverImpl_Factory(interfaceC83974a);
    }

    public static FragmentsToElementsResolverImpl newInstance(Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>> map) {
        return new FragmentsToElementsResolverImpl(map);
    }

    @Override // xt3.InterfaceC83974a
    public FragmentsToElementsResolverImpl get() {
        return newInstance(this.transformersMapProvider.get());
    }
}
