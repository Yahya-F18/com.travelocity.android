package com.expedia.bookings.launch;

import com.expedia.bookings.server.OipCookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DefaultPrivacyTrackingConfig_Factory implements InterfaceC86007c<DefaultPrivacyTrackingConfig> {
    private final InterfaceC83974a<OipCookieManager> oipCookieManagerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> privacyTrackingScopeProvider;

    public DefaultPrivacyTrackingConfig_Factory(InterfaceC83974a<OipCookieManager> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.oipCookieManagerProvider = interfaceC83974a;
        this.privacyTrackingScopeProvider = interfaceC83974a2;
    }

    public static DefaultPrivacyTrackingConfig_Factory create(InterfaceC83974a<OipCookieManager> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new DefaultPrivacyTrackingConfig_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DefaultPrivacyTrackingConfig newInstance(OipCookieManager oipCookieManager, InterfaceC84103o0 interfaceC84103o0) {
        return new DefaultPrivacyTrackingConfig(oipCookieManager, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public DefaultPrivacyTrackingConfig get() {
        return newInstance(this.oipCookieManagerProvider.get(), this.privacyTrackingScopeProvider.get());
    }
}
