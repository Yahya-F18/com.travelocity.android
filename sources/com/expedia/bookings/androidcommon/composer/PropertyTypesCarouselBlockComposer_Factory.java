package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PropertyTypesCarouselBlockComposer_Factory implements InterfaceC86007c<PropertyTypesCarouselBlockComposer> {

    public static final class InstanceHolder {
        private static final PropertyTypesCarouselBlockComposer_Factory INSTANCE = new PropertyTypesCarouselBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static PropertyTypesCarouselBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PropertyTypesCarouselBlockComposer newInstance() {
        return new PropertyTypesCarouselBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public PropertyTypesCarouselBlockComposer get() {
        return newInstance();
    }
}
