package com.expedia.bookings.engagement.google.dagger;

import android.content.IntentFilter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageModule_ProvideGoogleEngageIntentFilterFactory implements InterfaceC86007c<IntentFilter> {

    public static final class InstanceHolder {
        private static final GoogleEngageModule_ProvideGoogleEngageIntentFilterFactory INSTANCE = new GoogleEngageModule_ProvideGoogleEngageIntentFilterFactory();

        private InstanceHolder() {
        }
    }

    public static GoogleEngageModule_ProvideGoogleEngageIntentFilterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IntentFilter provideGoogleEngageIntentFilter() {
        return (IntentFilter) C86010f.m270122e(GoogleEngageModule.INSTANCE.provideGoogleEngageIntentFilter());
    }

    @Override // xt3.InterfaceC83974a
    public IntentFilter get() {
        return provideGoogleEngageIntentFilter();
    }
}
