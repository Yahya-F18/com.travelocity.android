package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GuestChoiceComponent_Factory implements InterfaceC86007c<GuestChoiceComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GuestChoiceComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static GuestChoiceComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new GuestChoiceComponent_Factory(interfaceC83974a);
    }

    public static GuestChoiceComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new GuestChoiceComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GuestChoiceComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
