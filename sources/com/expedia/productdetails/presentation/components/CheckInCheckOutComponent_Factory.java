package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CheckInCheckOutComponent_Factory implements InterfaceC86007c<CheckInCheckOutComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CheckInCheckOutComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CheckInCheckOutComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CheckInCheckOutComponent_Factory(interfaceC83974a);
    }

    public static CheckInCheckOutComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new CheckInCheckOutComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CheckInCheckOutComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
