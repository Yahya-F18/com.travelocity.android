package com.expedia.flights.results.dagger;

import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager;
import com.google.gson.C19427e;
import kotlin.jvm.functions.Function0;
import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.dagger.FlightsResultModule_ProvideFlightCustomerNotificationViewModelFactoryFactory */
/* loaded from: classes5.dex */
public final class C14885x392bda7d implements InterfaceC86007c<Function0<FlightCustomerNotificationManager>> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;

    public C14885x392bda7d(FlightsResultModule flightsResultModule, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        this.module = flightsResultModule;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a;
        this.notificationSpinnerServiceProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
    }

    public static C14885x392bda7d create(FlightsResultModule flightsResultModule, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        return new C14885x392bda7d(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static Function0<FlightCustomerNotificationManager> provideFlightCustomerNotificationViewModelFactory(FlightsResultModule flightsResultModule, C78331a<NotificationOptionalContextInput> c78331a, NotificationSpinnerService notificationSpinnerService, C19427e c19427e) {
        return (Function0) C86010f.m270122e(flightsResultModule.provideFlightCustomerNotificationViewModelFactory(c78331a, notificationSpinnerService, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public Function0<FlightCustomerNotificationManager> get() {
        return provideFlightCustomerNotificationViewModelFactory(this.module, this.notificationOptionalContextSubjectProvider.get(), this.notificationSpinnerServiceProvider.get(), this.gsonProvider.get());
    }
}
