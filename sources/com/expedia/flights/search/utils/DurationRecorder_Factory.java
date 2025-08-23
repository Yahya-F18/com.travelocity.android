package com.expedia.flights.search.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DurationRecorder_Factory implements InterfaceC86007c<DurationRecorder> {

    public static final class InstanceHolder {
        private static final DurationRecorder_Factory INSTANCE = new DurationRecorder_Factory();

        private InstanceHolder() {
        }
    }

    public static DurationRecorder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DurationRecorder newInstance() {
        return new DurationRecorder();
    }

    @Override // xt3.InterfaceC83974a
    public DurationRecorder get() {
        return newInstance();
    }
}
