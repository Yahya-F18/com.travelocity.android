package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.hotels.infosite.performance.PdpKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvidePdpKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<PdpKeyComponents> pdpKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvidePdpKeyComponentsFactory(InterfaceC83974a<PdpKeyComponents> interfaceC83974a) {
        this.pdpKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvidePdpKeyComponentsFactory create(InterfaceC83974a<PdpKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvidePdpKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> providePdpKeyComponents(PdpKeyComponents pdpKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.providePdpKeyComponents(pdpKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return providePdpKeyComponents(this.pdpKeyComponentsProvider.get());
    }
}
