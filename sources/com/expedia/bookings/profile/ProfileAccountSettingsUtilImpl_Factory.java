package com.expedia.bookings.profile;

import com.expedia.bookings.utils.intent.IntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileAccountSettingsUtilImpl_Factory implements InterfaceC86007c<ProfileAccountSettingsUtilImpl> {
    private final InterfaceC83974a<IntentFactory> intentfactoryProvider;

    public ProfileAccountSettingsUtilImpl_Factory(InterfaceC83974a<IntentFactory> interfaceC83974a) {
        this.intentfactoryProvider = interfaceC83974a;
    }

    public static ProfileAccountSettingsUtilImpl_Factory create(InterfaceC83974a<IntentFactory> interfaceC83974a) {
        return new ProfileAccountSettingsUtilImpl_Factory(interfaceC83974a);
    }

    public static ProfileAccountSettingsUtilImpl newInstance(IntentFactory intentFactory) {
        return new ProfileAccountSettingsUtilImpl(intentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileAccountSettingsUtilImpl get() {
        return newInstance(this.intentfactoryProvider.get());
    }
}
