package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class InputHolderImpl_Factory implements InterfaceC86007c<InputHolderImpl> {

    public static final class InstanceHolder {
        private static final InputHolderImpl_Factory INSTANCE = new InputHolderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static InputHolderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InputHolderImpl newInstance() {
        return new InputHolderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public InputHolderImpl get() {
        return newInstance();
    }
}
