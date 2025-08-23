package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.productsearchresults.keyComponents.LodgingSearchResultsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideLodgingSearchResultsKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11041x85f5981e implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<LodgingSearchResultsKeyComponents> lodgingSearchResultsKeyComponentsProvider;

    public C11041x85f5981e(InterfaceC83974a<LodgingSearchResultsKeyComponents> interfaceC83974a) {
        this.lodgingSearchResultsKeyComponentsProvider = interfaceC83974a;
    }

    public static C11041x85f5981e create(InterfaceC83974a<LodgingSearchResultsKeyComponents> interfaceC83974a) {
        return new C11041x85f5981e(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideLodgingSearchResultsKeyComponents(LodgingSearchResultsKeyComponents lodgingSearchResultsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideLodgingSearchResultsKeyComponents(lodgingSearchResultsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideLodgingSearchResultsKeyComponents(this.lodgingSearchResultsKeyComponentsProvider.get());
    }
}
