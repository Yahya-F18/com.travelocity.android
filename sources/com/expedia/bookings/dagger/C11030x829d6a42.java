package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.dealdiscovery.performance.DealDiscoveryKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideDealDiscoveryKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11030x829d6a42 implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<DealDiscoveryKeyComponents> dealDiscoveryKeyComponentsProvider;

    public C11030x829d6a42(InterfaceC83974a<DealDiscoveryKeyComponents> interfaceC83974a) {
        this.dealDiscoveryKeyComponentsProvider = interfaceC83974a;
    }

    public static C11030x829d6a42 create(InterfaceC83974a<DealDiscoveryKeyComponents> interfaceC83974a) {
        return new C11030x829d6a42(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideDealDiscoveryKeyComponents(DealDiscoveryKeyComponents dealDiscoveryKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideDealDiscoveryKeyComponents(dealDiscoveryKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideDealDiscoveryKeyComponents(this.dealDiscoveryKeyComponentsProvider.get());
    }
}
