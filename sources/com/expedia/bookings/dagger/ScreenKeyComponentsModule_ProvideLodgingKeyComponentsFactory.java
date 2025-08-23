package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideLodgingKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<LodgingSRPKeyComponents> lodgingComponentsProvider;

    public ScreenKeyComponentsModule_ProvideLodgingKeyComponentsFactory(InterfaceC83974a<LodgingSRPKeyComponents> interfaceC83974a) {
        this.lodgingComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideLodgingKeyComponentsFactory create(InterfaceC83974a<LodgingSRPKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideLodgingKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideLodgingKeyComponents(LodgingSRPKeyComponents lodgingSRPKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideLodgingKeyComponents(lodgingSRPKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideLodgingKeyComponents(this.lodgingComponentsProvider.get());
    }
}
