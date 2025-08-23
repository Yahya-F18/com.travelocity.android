package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RedirectMorNavigator_Factory implements InterfaceC86007c<RedirectMorNavigator> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public RedirectMorNavigator_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.buildConfigProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static RedirectMorNavigator_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new RedirectMorNavigator_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RedirectMorNavigator newInstance(BuildConfigProvider buildConfigProvider, StringSource stringSource) {
        return new RedirectMorNavigator(buildConfigProvider, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public RedirectMorNavigator get() {
        return newInstance(this.buildConfigProvider.get(), this.stringSourceProvider.get());
    }
}
