package com.expedia.bookings.marketing.salesforce;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceNotificationChannelsForBelowO_Factory implements InterfaceC86007c<SalesforceNotificationChannelsForBelowO> {

    public static final class InstanceHolder {
        private static final SalesforceNotificationChannelsForBelowO_Factory INSTANCE = new SalesforceNotificationChannelsForBelowO_Factory();

        private InstanceHolder() {
        }
    }

    public static SalesforceNotificationChannelsForBelowO_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SalesforceNotificationChannelsForBelowO newInstance() {
        return new SalesforceNotificationChannelsForBelowO();
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceNotificationChannelsForBelowO get() {
        return newInstance();
    }
}
