package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GuestChoiceV2Component_Factory implements InterfaceC86007c<GuestChoiceV2Component> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GuestChoiceV2Component_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static GuestChoiceV2Component_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new GuestChoiceV2Component_Factory(interfaceC83974a);
    }

    public static GuestChoiceV2Component newInstance(TnLEvaluator tnLEvaluator) {
        return new GuestChoiceV2Component(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GuestChoiceV2Component get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
