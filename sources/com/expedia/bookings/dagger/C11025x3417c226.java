package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.productsearchforms.keyComponents.CarsSearchFormsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCarsSearchFormsKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11025x3417c226 implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<CarsSearchFormsKeyComponents> carsSearchFormsKeyComponentsProvider;

    public C11025x3417c226(InterfaceC83974a<CarsSearchFormsKeyComponents> interfaceC83974a) {
        this.carsSearchFormsKeyComponentsProvider = interfaceC83974a;
    }

    public static C11025x3417c226 create(InterfaceC83974a<CarsSearchFormsKeyComponents> interfaceC83974a) {
        return new C11025x3417c226(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideCarsSearchFormsKeyComponents(CarsSearchFormsKeyComponents carsSearchFormsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCarsSearchFormsKeyComponents(carsSearchFormsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCarsSearchFormsKeyComponents(this.carsSearchFormsKeyComponentsProvider.get());
    }
}
