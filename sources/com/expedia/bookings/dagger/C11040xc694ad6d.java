package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.productdetails.keyComponents.LodgingProductDetailsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideLodgingProductDetailsKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11040xc694ad6d implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<LodgingProductDetailsKeyComponents> lodgingProductDetailsKeyComponentsProvider;

    public C11040xc694ad6d(InterfaceC83974a<LodgingProductDetailsKeyComponents> interfaceC83974a) {
        this.lodgingProductDetailsKeyComponentsProvider = interfaceC83974a;
    }

    public static C11040xc694ad6d create(InterfaceC83974a<LodgingProductDetailsKeyComponents> interfaceC83974a) {
        return new C11040xc694ad6d(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideLodgingProductDetailsKeyComponents(LodgingProductDetailsKeyComponents lodgingProductDetailsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideLodgingProductDetailsKeyComponents(lodgingProductDetailsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideLodgingProductDetailsKeyComponents(this.lodgingProductDetailsKeyComponentsProvider.get());
    }
}
