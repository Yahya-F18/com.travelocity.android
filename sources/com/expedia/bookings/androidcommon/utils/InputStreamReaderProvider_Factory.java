package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class InputStreamReaderProvider_Factory implements InterfaceC86007c<InputStreamReaderProvider> {

    public static final class InstanceHolder {
        private static final InputStreamReaderProvider_Factory INSTANCE = new InputStreamReaderProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static InputStreamReaderProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InputStreamReaderProvider newInstance() {
        return new InputStreamReaderProvider();
    }

    @Override // xt3.InterfaceC83974a
    public InputStreamReaderProvider get() {
        return newInstance();
    }
}
