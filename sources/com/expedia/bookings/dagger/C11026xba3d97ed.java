package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.productsearchresults.keyComponents.CarsSearchResultsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCarsSearchResultsKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11026xba3d97ed implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<CarsSearchResultsKeyComponents> carsSearchResultsKeyComponentsProvider;

    public C11026xba3d97ed(InterfaceC83974a<CarsSearchResultsKeyComponents> interfaceC83974a) {
        this.carsSearchResultsKeyComponentsProvider = interfaceC83974a;
    }

    public static C11026xba3d97ed create(InterfaceC83974a<CarsSearchResultsKeyComponents> interfaceC83974a) {
        return new C11026xba3d97ed(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideCarsSearchResultsKeyComponents(CarsSearchResultsKeyComponents carsSearchResultsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCarsSearchResultsKeyComponents(carsSearchResultsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCarsSearchResultsKeyComponents(this.carsSearchResultsKeyComponentsProvider.get());
    }
}
