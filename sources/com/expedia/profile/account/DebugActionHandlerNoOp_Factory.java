package com.expedia.profile.account;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DebugActionHandlerNoOp_Factory implements InterfaceC86007c<DebugActionHandlerNoOp> {

    public static final class InstanceHolder {
        private static final DebugActionHandlerNoOp_Factory INSTANCE = new DebugActionHandlerNoOp_Factory();

        private InstanceHolder() {
        }
    }

    public static DebugActionHandlerNoOp_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DebugActionHandlerNoOp newInstance() {
        return new DebugActionHandlerNoOp();
    }

    @Override // xt3.InterfaceC83974a
    public DebugActionHandlerNoOp get() {
        return newInstance();
    }
}
