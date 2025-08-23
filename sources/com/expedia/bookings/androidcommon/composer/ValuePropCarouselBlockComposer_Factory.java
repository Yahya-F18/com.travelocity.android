package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ValuePropCarouselBlockComposer_Factory implements InterfaceC86007c<ValuePropCarouselBlockComposer> {

    public static final class InstanceHolder {
        private static final ValuePropCarouselBlockComposer_Factory INSTANCE = new ValuePropCarouselBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static ValuePropCarouselBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ValuePropCarouselBlockComposer newInstance() {
        return new ValuePropCarouselBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public ValuePropCarouselBlockComposer get() {
        return newInstance();
    }
}
