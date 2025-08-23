package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UiInflater_Factory implements InterfaceC86007c<UiInflater> {

    public static final class InstanceHolder {
        private static final UiInflater_Factory INSTANCE = new UiInflater_Factory();

        private InstanceHolder() {
        }
    }

    public static UiInflater_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UiInflater newInstance() {
        return new UiInflater();
    }

    @Override // xt3.InterfaceC83974a
    public UiInflater get() {
        return newInstance();
    }
}
