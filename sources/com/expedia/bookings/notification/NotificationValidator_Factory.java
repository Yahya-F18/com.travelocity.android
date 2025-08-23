package com.expedia.bookings.notification;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.utils.navigation.ItinProductFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationValidator_Factory implements InterfaceC86007c<NotificationValidator> {
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<InMemoryItins> inMemoryItinsProvider;
    private final InterfaceC83974a<ItinProductFinder> itinProductFinderProvider;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;

    public NotificationValidator_Factory(InterfaceC83974a<InMemoryItins> interfaceC83974a, InterfaceC83974a<ItinProductFinder> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4) {
        this.inMemoryItinsProvider = interfaceC83974a;
        this.itinProductFinderProvider = interfaceC83974a2;
        this.notificationManagerProvider = interfaceC83974a3;
        this.featureSourceProvider = interfaceC83974a4;
    }

    public static NotificationValidator_Factory create(InterfaceC83974a<InMemoryItins> interfaceC83974a, InterfaceC83974a<ItinProductFinder> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4) {
        return new NotificationValidator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static NotificationValidator newInstance(InMemoryItins inMemoryItins, ItinProductFinder itinProductFinder, INotificationManager iNotificationManager, FeatureSource featureSource) {
        return new NotificationValidator(inMemoryItins, itinProductFinder, iNotificationManager, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationValidator get() {
        return newInstance(this.inMemoryItinsProvider.get(), this.itinProductFinderProvider.get(), this.notificationManagerProvider.get(), this.featureSourceProvider.get());
    }
}
