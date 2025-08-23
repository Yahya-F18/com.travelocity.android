package com.expedia.bookings.androidcommon.engagement;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EgMagazineBlockComposer_Factory implements InterfaceC86007c<EgMagazineBlockComposer> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;

    public EgMagazineBlockComposer_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        this.navUtilsProvider = interfaceC83974a;
    }

    public static EgMagazineBlockComposer_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        return new EgMagazineBlockComposer_Factory(interfaceC83974a);
    }

    public static EgMagazineBlockComposer newInstance(INavUtilsWrapper iNavUtilsWrapper) {
        return new EgMagazineBlockComposer(iNavUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public EgMagazineBlockComposer get() {
        return newInstance(this.navUtilsProvider.get());
    }
}
