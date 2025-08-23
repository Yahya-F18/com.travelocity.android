package com.expedia.analytics.legacy.carnival;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NoOpPushNotificationsBySalesforceProvider_Factory implements InterfaceC86007c<NoOpPushNotificationsBySalesforceProvider> {

    public static final class InstanceHolder {
        private static final NoOpPushNotificationsBySalesforceProvider_Factory INSTANCE = new NoOpPushNotificationsBySalesforceProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NoOpPushNotificationsBySalesforceProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpPushNotificationsBySalesforceProvider newInstance() {
        return new NoOpPushNotificationsBySalesforceProvider();
    }

    @Override // xt3.InterfaceC83974a
    public NoOpPushNotificationsBySalesforceProvider get() {
        return newInstance();
    }
}
