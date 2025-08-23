package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.launch.DefaultPrivacyTrackingConfig;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvidePrivacyTrackingConfigFactory implements InterfaceC86007c<PrivacyTrackingConfig> {
    private final InterfaceC83974a<DefaultPrivacyTrackingConfig> implProvider;

    public NetworkModule_ProvidePrivacyTrackingConfigFactory(InterfaceC83974a<DefaultPrivacyTrackingConfig> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvidePrivacyTrackingConfigFactory create(InterfaceC83974a<DefaultPrivacyTrackingConfig> interfaceC83974a) {
        return new NetworkModule_ProvidePrivacyTrackingConfigFactory(interfaceC83974a);
    }

    public static PrivacyTrackingConfig providePrivacyTrackingConfig(DefaultPrivacyTrackingConfig defaultPrivacyTrackingConfig) {
        return (PrivacyTrackingConfig) C86010f.m270122e(NetworkModule.INSTANCE.providePrivacyTrackingConfig(defaultPrivacyTrackingConfig));
    }

    @Override // xt3.InterfaceC83974a
    public PrivacyTrackingConfig get() {
        return providePrivacyTrackingConfig(this.implProvider.get());
    }
}
