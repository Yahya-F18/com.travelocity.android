package com.expedia.bookings.data.template;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BlockTypeHelperImpl_Factory implements InterfaceC86007c<BlockTypeHelperImpl> {

    public static final class InstanceHolder {
        private static final BlockTypeHelperImpl_Factory INSTANCE = new BlockTypeHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BlockTypeHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BlockTypeHelperImpl newInstance() {
        return new BlockTypeHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public BlockTypeHelperImpl get() {
        return newInstance();
    }
}
