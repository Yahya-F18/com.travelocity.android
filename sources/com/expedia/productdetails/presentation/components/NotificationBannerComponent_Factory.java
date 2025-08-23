package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NotificationBannerComponent_Factory implements InterfaceC86007c<NotificationBannerComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NotificationBannerComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static NotificationBannerComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new NotificationBannerComponent_Factory(interfaceC83974a);
    }

    public static NotificationBannerComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new NotificationBannerComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationBannerComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
