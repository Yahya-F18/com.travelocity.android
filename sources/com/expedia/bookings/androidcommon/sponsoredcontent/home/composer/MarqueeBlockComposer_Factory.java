package com.expedia.bookings.androidcommon.sponsoredcontent.home.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MarqueeBlockComposer_Factory implements InterfaceC86007c<MarqueeBlockComposer> {

    public static final class InstanceHolder {
        private static final MarqueeBlockComposer_Factory INSTANCE = new MarqueeBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static MarqueeBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MarqueeBlockComposer newInstance() {
        return new MarqueeBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public MarqueeBlockComposer get() {
        return newInstance();
    }
}
