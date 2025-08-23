package com.expedia.bookings.androidcommon.viewmodel;

import androidx.view.AbstractC4086d1;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGViewModelFactory_Factory implements InterfaceC86007c<EGViewModelFactory> {
    private final InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> creatorsProvider;

    public EGViewModelFactory_Factory(InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> interfaceC83974a) {
        this.creatorsProvider = interfaceC83974a;
    }

    public static EGViewModelFactory_Factory create(InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> interfaceC83974a) {
        return new EGViewModelFactory_Factory(interfaceC83974a);
    }

    public static EGViewModelFactory newInstance(Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>> map) {
        return new EGViewModelFactory(map);
    }

    @Override // xt3.InterfaceC83974a
    public EGViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }
}
