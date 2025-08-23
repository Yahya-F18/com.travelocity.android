package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.tracking.ReferAFriendTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesReferAFriendTrackingFactory implements InterfaceC86007c<ReferAFriendTracking> {
    private final InterfaceC83974a<ReferAFriendTrackingImpl> referAFriendTrackingProvider;

    public AppModule_ProvidesReferAFriendTrackingFactory(InterfaceC83974a<ReferAFriendTrackingImpl> interfaceC83974a) {
        this.referAFriendTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesReferAFriendTrackingFactory create(InterfaceC83974a<ReferAFriendTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvidesReferAFriendTrackingFactory(interfaceC83974a);
    }

    public static ReferAFriendTracking providesReferAFriendTracking(ReferAFriendTrackingImpl referAFriendTrackingImpl) {
        return (ReferAFriendTracking) C86010f.m270122e(AppModule.INSTANCE.providesReferAFriendTracking(referAFriendTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ReferAFriendTracking get() {
        return providesReferAFriendTracking(this.referAFriendTrackingProvider.get());
    }
}
