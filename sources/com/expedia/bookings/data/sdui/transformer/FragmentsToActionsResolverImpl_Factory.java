package com.expedia.bookings.data.sdui.transformer;

import java.util.Map;
import ma.InterfaceC46486m0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FragmentsToActionsResolverImpl_Factory implements InterfaceC86007c<FragmentsToActionsResolverImpl> {
    private final InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLActionTransformer>>> transformersMapProvider;

    public FragmentsToActionsResolverImpl_Factory(InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLActionTransformer>>> interfaceC83974a) {
        this.transformersMapProvider = interfaceC83974a;
    }

    public static FragmentsToActionsResolverImpl_Factory create(InterfaceC83974a<Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLActionTransformer>>> interfaceC83974a) {
        return new FragmentsToActionsResolverImpl_Factory(interfaceC83974a);
    }

    public static FragmentsToActionsResolverImpl newInstance(Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLActionTransformer>> map) {
        return new FragmentsToActionsResolverImpl(map);
    }

    @Override // xt3.InterfaceC83974a
    public FragmentsToActionsResolverImpl get() {
        return newInstance(this.transformersMapProvider.get());
    }
}
