package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PickUpWhereYouLeftOffHeaderBlockComposer_Factory implements InterfaceC86007c<PickUpWhereYouLeftOffHeaderBlockComposer> {

    public static final class InstanceHolder {
        private static final PickUpWhereYouLeftOffHeaderBlockComposer_Factory INSTANCE = new PickUpWhereYouLeftOffHeaderBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static PickUpWhereYouLeftOffHeaderBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PickUpWhereYouLeftOffHeaderBlockComposer newInstance() {
        return new PickUpWhereYouLeftOffHeaderBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public PickUpWhereYouLeftOffHeaderBlockComposer get() {
        return newInstance();
    }
}
