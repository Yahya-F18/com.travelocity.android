package com.expedia.bookings.marketing.salesforce;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.AppLocaleSource;
import com.expedia.bookings.utils.EGAccountIDSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceAttributeManagerImpl_Factory implements InterfaceC86007c<SalesforceAttributeManagerImpl> {
    private final InterfaceC83974a<AppLocaleSource> appLocaleSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<EGAccountIDSource> egAccountIdSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;
    private final InterfaceC83974a<PushNotificationsBySalesforceSource> pushNotificationsBySalesforceSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SalesforceAttributeManagerImpl_Factory(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<EGAccountIDSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<AppLocaleSource> interfaceC83974a6) {
        this.pushNotificationsBySalesforceSourceProvider = interfaceC83974a;
        this.egAccountIdSourceProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.pointOfSaleProvider = interfaceC83974a5;
        this.appLocaleSourceProvider = interfaceC83974a6;
    }

    public static SalesforceAttributeManagerImpl_Factory create(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<EGAccountIDSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<AppLocaleSource> interfaceC83974a6) {
        return new SalesforceAttributeManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static SalesforceAttributeManagerImpl newInstance(PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, EGAccountIDSource eGAccountIDSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, TnLEvaluator tnLEvaluator, PointOfSaleSource pointOfSaleSource, AppLocaleSource appLocaleSource) {
        return new SalesforceAttributeManagerImpl(pushNotificationsBySalesforceSource, eGAccountIDSource, deviceUserAgentIdProvider, tnLEvaluator, pointOfSaleSource, appLocaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceAttributeManagerImpl get() {
        return newInstance(this.pushNotificationsBySalesforceSourceProvider.get(), this.egAccountIdSourceProvider.get(), this.duaidProvider.get(), this.tnLEvaluatorProvider.get(), this.pointOfSaleProvider.get(), this.appLocaleSourceProvider.get());
    }
}
