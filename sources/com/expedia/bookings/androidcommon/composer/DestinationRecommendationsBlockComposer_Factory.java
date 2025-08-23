package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DestinationRecommendationsBlockComposer_Factory implements InterfaceC86007c<DestinationRecommendationsBlockComposer> {

    public static final class InstanceHolder {
        private static final DestinationRecommendationsBlockComposer_Factory INSTANCE = new DestinationRecommendationsBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static DestinationRecommendationsBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DestinationRecommendationsBlockComposer newInstance() {
        return new DestinationRecommendationsBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public DestinationRecommendationsBlockComposer get() {
        return newInstance();
    }
}
