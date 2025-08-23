package com.expedia.bookings.dagger;

import android.content.IntentFilter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BroadcastReceiverModule_ProvideTcfIntentFilterFactory implements InterfaceC86007c<IntentFilter> {

    public static final class InstanceHolder {
        private static final BroadcastReceiverModule_ProvideTcfIntentFilterFactory INSTANCE = new BroadcastReceiverModule_ProvideTcfIntentFilterFactory();

        private InstanceHolder() {
        }
    }

    public static BroadcastReceiverModule_ProvideTcfIntentFilterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IntentFilter provideTcfIntentFilter() {
        return (IntentFilter) C86010f.m270122e(BroadcastReceiverModule.INSTANCE.provideTcfIntentFilter());
    }

    @Override // xt3.InterfaceC83974a
    public IntentFilter get() {
        return provideTcfIntentFilter();
    }
}
