package com.expedia.analytics.legacy.carnival;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PushProviderAttributeTrackerImpl_Factory implements InterfaceC86007c<PushProviderAttributeTrackerImpl> {
    private final InterfaceC83974a<PushNotificationsBySalesforceSource> pushNotificationsBySalesforceSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PushProviderAttributeTrackerImpl_Factory(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.pushNotificationsBySalesforceSourceProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static PushProviderAttributeTrackerImpl_Factory create(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new PushProviderAttributeTrackerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PushProviderAttributeTrackerImpl newInstance(PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, TnLEvaluator tnLEvaluator) {
        return new PushProviderAttributeTrackerImpl(pushNotificationsBySalesforceSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PushProviderAttributeTrackerImpl get() {
        return newInstance(this.pushNotificationsBySalesforceSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
