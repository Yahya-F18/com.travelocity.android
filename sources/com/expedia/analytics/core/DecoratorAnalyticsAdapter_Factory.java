package com.expedia.analytics.core;

import java.util.Set;
import pj0.InterfaceC60322c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DecoratorAnalyticsAdapter_Factory implements InterfaceC86007c<DecoratorAnalyticsAdapter> {
    private final InterfaceC83974a<Set<? extends InterfaceC60322c>> providersSetProvider;

    public DecoratorAnalyticsAdapter_Factory(InterfaceC83974a<Set<? extends InterfaceC60322c>> interfaceC83974a) {
        this.providersSetProvider = interfaceC83974a;
    }

    public static DecoratorAnalyticsAdapter_Factory create(InterfaceC83974a<Set<? extends InterfaceC60322c>> interfaceC83974a) {
        return new DecoratorAnalyticsAdapter_Factory(interfaceC83974a);
    }

    public static DecoratorAnalyticsAdapter newInstance(Set<? extends InterfaceC60322c> set) {
        return new DecoratorAnalyticsAdapter(set);
    }

    @Override // xt3.InterfaceC83974a
    public DecoratorAnalyticsAdapter get() {
        return newInstance(this.providersSetProvider.get());
    }
}
