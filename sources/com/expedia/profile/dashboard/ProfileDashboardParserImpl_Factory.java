package com.expedia.profile.dashboard;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileDashboardParserImpl_Factory implements InterfaceC86007c<ProfileDashboardParserImpl> {

    public static final class InstanceHolder {
        private static final ProfileDashboardParserImpl_Factory INSTANCE = new ProfileDashboardParserImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileDashboardParserImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileDashboardParserImpl newInstance() {
        return new ProfileDashboardParserImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDashboardParserImpl get() {
        return newInstance();
    }
}
