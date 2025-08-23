package com.expedia.travellerwallet;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SharedUIWrapper_Factory implements InterfaceC86007c<SharedUIWrapper> {

    public static final class InstanceHolder {
        private static final SharedUIWrapper_Factory INSTANCE = new SharedUIWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static SharedUIWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SharedUIWrapper newInstance() {
        return new SharedUIWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIWrapper get() {
        return newInstance();
    }
}
