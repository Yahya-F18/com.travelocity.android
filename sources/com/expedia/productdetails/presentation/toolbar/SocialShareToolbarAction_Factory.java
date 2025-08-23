package com.expedia.productdetails.presentation.toolbar;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SocialShareToolbarAction_Factory implements InterfaceC86007c<SocialShareToolbarAction> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SocialShareToolbarAction_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SocialShareToolbarAction_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SocialShareToolbarAction_Factory(interfaceC83974a);
    }

    public static SocialShareToolbarAction newInstance(TnLEvaluator tnLEvaluator) {
        return new SocialShareToolbarAction(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SocialShareToolbarAction get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
