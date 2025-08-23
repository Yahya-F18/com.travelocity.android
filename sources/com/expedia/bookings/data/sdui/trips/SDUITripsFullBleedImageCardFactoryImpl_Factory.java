package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFullBleedImageCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFullBleedImageCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUITripsEGDSBadgeFactory> egdsBadgeFactoryProvider;
    private final InterfaceC83974a<SDUITripsEGDSInviteButtonFactory> egdsInviteButtonFactoryProvider;
    private final InterfaceC83974a<SDUIEnrichedSecondaryFactory> enrichedSecondaryFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsFullBleedImageCardFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsEGDSInviteButtonFactory> interfaceC83974a4, InterfaceC83974a<SDUIEnrichedSecondaryFactory> interfaceC83974a5) {
        this.actionFactoryProvider = interfaceC83974a;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a2;
        this.egdsBadgeFactoryProvider = interfaceC83974a3;
        this.egdsInviteButtonFactoryProvider = interfaceC83974a4;
        this.enrichedSecondaryFactoryProvider = interfaceC83974a5;
    }

    public static SDUITripsFullBleedImageCardFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsEGDSInviteButtonFactory> interfaceC83974a4, InterfaceC83974a<SDUIEnrichedSecondaryFactory> interfaceC83974a5) {
        return new SDUITripsFullBleedImageCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SDUITripsFullBleedImageCardFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory, SDUITripsEGDSBadgeFactory sDUITripsEGDSBadgeFactory, SDUITripsEGDSInviteButtonFactory sDUITripsEGDSInviteButtonFactory, SDUIEnrichedSecondaryFactory sDUIEnrichedSecondaryFactory) {
        return new SDUITripsFullBleedImageCardFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUIImpressionAnalyticsFactory, sDUITripsEGDSBadgeFactory, sDUITripsEGDSInviteButtonFactory, sDUIEnrichedSecondaryFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFullBleedImageCardFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get(), this.egdsBadgeFactoryProvider.get(), this.egdsInviteButtonFactoryProvider.get(), this.enrichedSecondaryFactoryProvider.get());
    }
}
