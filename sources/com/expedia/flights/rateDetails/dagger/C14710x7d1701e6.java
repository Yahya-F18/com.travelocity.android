package com.expedia.flights.rateDetails.dagger;

import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.google.gson.C19427e;
import md0.NotificationOptionalContextInput;
import md0.xx1;
import vt3.C78331a;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideCustomerNotificationBannerVMFactory */
/* loaded from: classes5.dex */
public final class C14710x7d1701e6 implements InterfaceC86007c<CustomerNotificationBannerVM> {
    private final InterfaceC83974a<C78332b<CustomerNotificationsData>> customerNotificationsDataSubjectProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<xx1> lobProvider;
    private final FlightsRateDetailsCommonModule module;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;

    public C14710x7d1701e6(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4, InterfaceC83974a<xx1> interfaceC83974a5) {
        this.module = flightsRateDetailsCommonModule;
        this.customerNotificationsDataSubjectProvider = interfaceC83974a;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a2;
        this.notificationSpinnerServiceProvider = interfaceC83974a3;
        this.gsonProvider = interfaceC83974a4;
        this.lobProvider = interfaceC83974a5;
    }

    public static C14710x7d1701e6 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4, InterfaceC83974a<xx1> interfaceC83974a5) {
        return new C14710x7d1701e6(flightsRateDetailsCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CustomerNotificationBannerVM provideCustomerNotificationBannerVM(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, C78332b<CustomerNotificationsData> c78332b, C78331a<NotificationOptionalContextInput> c78331a, NotificationSpinnerService notificationSpinnerService, C19427e c19427e, xx1 xx1Var) {
        return (CustomerNotificationBannerVM) C86010f.m270122e(flightsRateDetailsCommonModule.provideCustomerNotificationBannerVM(c78332b, c78331a, notificationSpinnerService, c19427e, xx1Var));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotificationBannerVM get() {
        return provideCustomerNotificationBannerVM(this.module, this.customerNotificationsDataSubjectProvider.get(), this.notificationOptionalContextSubjectProvider.get(), this.notificationSpinnerServiceProvider.get(), this.gsonProvider.get(), this.lobProvider.get());
    }
}
