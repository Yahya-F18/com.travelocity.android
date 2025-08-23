package com.expedia.bookings.dagger;

import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelInitializer;
import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelsForBelowO;
import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelsForOAndAbove;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideSalesforceNotificationChannelInitializer$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10996xe445a4fb implements InterfaceC86007c<SalesforceNotificationChannelInitializer> {
    private final InterfaceC83974a<SalesforceNotificationChannelsForBelowO> channelInitializerForBelowOProvider;
    private final InterfaceC83974a<SalesforceNotificationChannelsForOAndAbove> channelInitializerForOAndAboveProvider;
    private final NotificationModule module;

    public C10996xe445a4fb(NotificationModule notificationModule, InterfaceC83974a<SalesforceNotificationChannelsForOAndAbove> interfaceC83974a, InterfaceC83974a<SalesforceNotificationChannelsForBelowO> interfaceC83974a2) {
        this.module = notificationModule;
        this.channelInitializerForOAndAboveProvider = interfaceC83974a;
        this.channelInitializerForBelowOProvider = interfaceC83974a2;
    }

    public static C10996xe445a4fb create(NotificationModule notificationModule, InterfaceC83974a<SalesforceNotificationChannelsForOAndAbove> interfaceC83974a, InterfaceC83974a<SalesforceNotificationChannelsForBelowO> interfaceC83974a2) {
        return new C10996xe445a4fb(notificationModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: provideSalesforceNotificationChannelInitializer$project_travelocityRelease */
    public static SalesforceNotificationChannelInitializer m40801x3e151b07(NotificationModule notificationModule, SalesforceNotificationChannelsForOAndAbove salesforceNotificationChannelsForOAndAbove, SalesforceNotificationChannelsForBelowO salesforceNotificationChannelsForBelowO) {
        return (SalesforceNotificationChannelInitializer) C86010f.m270122e(notificationModule.m40796x3e151b07(salesforceNotificationChannelsForOAndAbove, salesforceNotificationChannelsForBelowO));
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceNotificationChannelInitializer get() {
        return m40801x3e151b07(this.module, this.channelInitializerForOAndAboveProvider.get(), this.channelInitializerForBelowOProvider.get());
    }
}
