package com.expedia.analytics.dagger;

import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.analytics.dagger.AnalyticsModule_ProvidesShoppingCustomerNotificationTrackingFactory */
/* loaded from: classes3.dex */
public final class C9657x881f08e3 implements InterfaceC86007c<ShoppingCustomerNotificationTracking> {
    private final AnalyticsModule module;

    public C9657x881f08e3(AnalyticsModule analyticsModule) {
        this.module = analyticsModule;
    }

    public static C9657x881f08e3 create(AnalyticsModule analyticsModule) {
        return new C9657x881f08e3(analyticsModule);
    }

    public static ShoppingCustomerNotificationTracking providesShoppingCustomerNotificationTracking(AnalyticsModule analyticsModule) {
        return (ShoppingCustomerNotificationTracking) C86010f.m270122e(analyticsModule.providesShoppingCustomerNotificationTracking());
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingCustomerNotificationTracking get() {
        return providesShoppingCustomerNotificationTracking(this.module);
    }
}
