package com.expedia.bookings.engagement.google;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageBroadcastReceiverDelegate_Factory implements InterfaceC86007c<GoogleEngageBroadcastReceiverDelegate> {
    private final InterfaceC83974a<GoogleEngagePublishManager> googleEngagePublishManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GoogleEngageBroadcastReceiverDelegate_Factory(InterfaceC83974a<GoogleEngagePublishManager> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.googleEngagePublishManagerProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static GoogleEngageBroadcastReceiverDelegate_Factory create(InterfaceC83974a<GoogleEngagePublishManager> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new GoogleEngageBroadcastReceiverDelegate_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GoogleEngageBroadcastReceiverDelegate newInstance(GoogleEngagePublishManager googleEngagePublishManager, TnLEvaluator tnLEvaluator) {
        return new GoogleEngageBroadcastReceiverDelegate(googleEngagePublishManager, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageBroadcastReceiverDelegate get() {
        return newInstance(this.googleEngagePublishManagerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
