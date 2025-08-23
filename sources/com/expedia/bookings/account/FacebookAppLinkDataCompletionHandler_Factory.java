package com.expedia.bookings.account;

import android.content.Context;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FacebookAppLinkDataCompletionHandler_Factory implements InterfaceC86007c<FacebookAppLinkDataCompletionHandler> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;

    public FacebookAppLinkDataCompletionHandler_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.intentFactoryProvider = interfaceC83974a2;
        this.platformEntryDataCollectorProvider = interfaceC83974a3;
    }

    public static FacebookAppLinkDataCompletionHandler_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a3) {
        return new FacebookAppLinkDataCompletionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FacebookAppLinkDataCompletionHandler newInstance(Context context, EGIntentFactory eGIntentFactory, PlatformEntryDataCollector platformEntryDataCollector) {
        return new FacebookAppLinkDataCompletionHandler(context, eGIntentFactory, platformEntryDataCollector);
    }

    @Override // xt3.InterfaceC83974a
    public FacebookAppLinkDataCompletionHandler get() {
        return newInstance(this.contextProvider.get(), this.intentFactoryProvider.get(), this.platformEntryDataCollectorProvider.get());
    }
}
