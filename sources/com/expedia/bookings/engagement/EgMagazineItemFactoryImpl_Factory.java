package com.expedia.bookings.engagement;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EgMagazineItemFactoryImpl_Factory implements InterfaceC86007c<EgMagazineItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;

    public EgMagazineItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlTestEvaluatorProvider = interfaceC83974a;
    }

    public static EgMagazineItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new EgMagazineItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static EgMagazineItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new EgMagazineItemFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public EgMagazineItemFactoryImpl get() {
        return newInstance(this.tnlTestEvaluatorProvider.get());
    }
}
