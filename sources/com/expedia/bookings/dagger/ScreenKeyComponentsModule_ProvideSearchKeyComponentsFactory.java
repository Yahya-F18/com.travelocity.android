package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.search.performance.SearchKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideSearchKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<SearchKeyComponents> searchKeyComponentProvider;

    public ScreenKeyComponentsModule_ProvideSearchKeyComponentsFactory(InterfaceC83974a<SearchKeyComponents> interfaceC83974a) {
        this.searchKeyComponentProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideSearchKeyComponentsFactory create(InterfaceC83974a<SearchKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideSearchKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideSearchKeyComponents(SearchKeyComponents searchKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideSearchKeyComponents(searchKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideSearchKeyComponents(this.searchKeyComponentProvider.get());
    }
}
