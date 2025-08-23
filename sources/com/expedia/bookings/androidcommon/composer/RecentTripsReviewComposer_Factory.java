package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RecentTripsReviewComposer_Factory implements InterfaceC86007c<RecentTripsReviewComposer> {

    public static final class InstanceHolder {
        private static final RecentTripsReviewComposer_Factory INSTANCE = new RecentTripsReviewComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static RecentTripsReviewComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecentTripsReviewComposer newInstance() {
        return new RecentTripsReviewComposer();
    }

    @Override // xt3.InterfaceC83974a
    public RecentTripsReviewComposer get() {
        return newInstance();
    }
}
