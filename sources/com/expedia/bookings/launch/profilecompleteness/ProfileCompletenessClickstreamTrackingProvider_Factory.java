package com.expedia.bookings.launch.profilecompleteness;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileCompletenessClickstreamTrackingProvider_Factory implements InterfaceC86007c<ProfileCompletenessClickstreamTrackingProvider> {
    private final InterfaceC83974a<LoyaltyProfileCompletenessPayloadProvider> payloadProvider;
    private final InterfaceC83974a<Tracker> trackerProvider;

    public ProfileCompletenessClickstreamTrackingProvider_Factory(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<LoyaltyProfileCompletenessPayloadProvider> interfaceC83974a2) {
        this.trackerProvider = interfaceC83974a;
        this.payloadProvider = interfaceC83974a2;
    }

    public static ProfileCompletenessClickstreamTrackingProvider_Factory create(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<LoyaltyProfileCompletenessPayloadProvider> interfaceC83974a2) {
        return new ProfileCompletenessClickstreamTrackingProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfileCompletenessClickstreamTrackingProvider newInstance(Tracker tracker, LoyaltyProfileCompletenessPayloadProvider loyaltyProfileCompletenessPayloadProvider) {
        return new ProfileCompletenessClickstreamTrackingProvider(tracker, loyaltyProfileCompletenessPayloadProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessClickstreamTrackingProvider get() {
        return newInstance(this.trackerProvider.get(), this.payloadProvider.get());
    }
}
