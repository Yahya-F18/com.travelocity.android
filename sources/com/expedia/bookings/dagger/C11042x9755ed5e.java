package com.expedia.bookings.dagger;

import ah3.C1009b;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideMerchandisingKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11042x9755ed5e implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<C1009b> merchandisingKeyComponentsProvider;

    public C11042x9755ed5e(InterfaceC83974a<C1009b> interfaceC83974a) {
        this.merchandisingKeyComponentsProvider = interfaceC83974a;
    }

    public static C11042x9755ed5e create(InterfaceC83974a<C1009b> interfaceC83974a) {
        return new C11042x9755ed5e(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideMerchandisingKeyComponents(C1009b c1009b) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideMerchandisingKeyComponents(c1009b));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideMerchandisingKeyComponents(this.merchandisingKeyComponentsProvider.get());
    }
}
