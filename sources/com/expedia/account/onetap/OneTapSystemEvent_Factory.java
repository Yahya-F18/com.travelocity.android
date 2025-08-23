package com.expedia.account.onetap;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTapSystemEvent_Factory implements InterfaceC86007c<OneTapSystemEvent> {

    public static final class InstanceHolder {
        private static final OneTapSystemEvent_Factory INSTANCE = new OneTapSystemEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static OneTapSystemEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneTapSystemEvent newInstance() {
        return new OneTapSystemEvent();
    }

    @Override // xt3.InterfaceC83974a
    public OneTapSystemEvent get() {
        return newInstance();
    }
}
