package com.expedia.bookings.metrics;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DatadogPrivacyTrackingStateObserver_Factory implements InterfaceC86007c<DatadogPrivacyTrackingStateObserver> {
    private final InterfaceC83974a<InterfaceC84103o0> customCoroutineScopeProvider;
    private final InterfaceC83974a<PrivacyTrackingConfig> privacyTrackingConfigProvider;

    public DatadogPrivacyTrackingStateObserver_Factory(InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.privacyTrackingConfigProvider = interfaceC83974a;
        this.customCoroutineScopeProvider = interfaceC83974a2;
    }

    public static DatadogPrivacyTrackingStateObserver_Factory create(InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new DatadogPrivacyTrackingStateObserver_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DatadogPrivacyTrackingStateObserver newInstance(PrivacyTrackingConfig privacyTrackingConfig, InterfaceC84103o0 interfaceC84103o0) {
        return new DatadogPrivacyTrackingStateObserver(privacyTrackingConfig, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public DatadogPrivacyTrackingStateObserver get() {
        return newInstance(this.privacyTrackingConfigProvider.get(), this.customCoroutineScopeProvider.get());
    }
}
