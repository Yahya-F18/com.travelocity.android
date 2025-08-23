package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CheaperDatesComponent_Factory implements InterfaceC86007c<CheaperDatesComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CheaperDatesComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CheaperDatesComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CheaperDatesComponent_Factory(interfaceC83974a);
    }

    public static CheaperDatesComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new CheaperDatesComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CheaperDatesComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
