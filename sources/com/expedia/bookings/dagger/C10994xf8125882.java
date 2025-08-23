package com.expedia.bookings.dagger;

import com.expedia.bookings.marketing.salesforce.SalesforceAttributeManager;
import com.expedia.bookings.marketing.salesforce.SalesforceAttributeManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideSalesforceAttributeManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10994xf8125882 implements InterfaceC86007c<SalesforceAttributeManager> {
    private final InterfaceC83974a<SalesforceAttributeManagerImpl> implProvider;
    private final NotificationModule module;

    public C10994xf8125882(NotificationModule notificationModule, InterfaceC83974a<SalesforceAttributeManagerImpl> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10994xf8125882 create(NotificationModule notificationModule, InterfaceC83974a<SalesforceAttributeManagerImpl> interfaceC83974a) {
        return new C10994xf8125882(notificationModule, interfaceC83974a);
    }

    public static SalesforceAttributeManager provideSalesforceAttributeManager$project_travelocityRelease(NotificationModule notificationModule, SalesforceAttributeManagerImpl salesforceAttributeManagerImpl) {
        return (SalesforceAttributeManager) C86010f.m270122e(notificationModule.provideSalesforceAttributeManager$project_travelocityRelease(salesforceAttributeManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceAttributeManager get() {
        return provideSalesforceAttributeManager$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
