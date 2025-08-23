package com.expedia.profile.common;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NoHistoryBuilder_Factory implements InterfaceC86007c<NoHistoryBuilder> {

    public static final class InstanceHolder {
        private static final NoHistoryBuilder_Factory INSTANCE = new NoHistoryBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static NoHistoryBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoHistoryBuilder newInstance() {
        return new NoHistoryBuilder();
    }

    @Override // xt3.InterfaceC83974a
    public NoHistoryBuilder get() {
        return newInstance();
    }
}
