package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MojoBlockComposer_Factory implements InterfaceC86007c<MojoBlockComposer> {

    public static final class InstanceHolder {
        private static final MojoBlockComposer_Factory INSTANCE = new MojoBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static MojoBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MojoBlockComposer newInstance() {
        return new MojoBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public MojoBlockComposer get() {
        return newInstance();
    }
}
