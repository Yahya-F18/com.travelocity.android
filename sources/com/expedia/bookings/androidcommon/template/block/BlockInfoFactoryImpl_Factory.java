package com.expedia.bookings.androidcommon.template.block;

import com.expedia.bookings.data.template.BlockTypeHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BlockInfoFactoryImpl_Factory implements InterfaceC86007c<BlockInfoFactoryImpl> {
    private final InterfaceC83974a<BlockTypeHelper> helperProvider;

    public BlockInfoFactoryImpl_Factory(InterfaceC83974a<BlockTypeHelper> interfaceC83974a) {
        this.helperProvider = interfaceC83974a;
    }

    public static BlockInfoFactoryImpl_Factory create(InterfaceC83974a<BlockTypeHelper> interfaceC83974a) {
        return new BlockInfoFactoryImpl_Factory(interfaceC83974a);
    }

    public static BlockInfoFactoryImpl newInstance(BlockTypeHelper blockTypeHelper) {
        return new BlockInfoFactoryImpl(blockTypeHelper);
    }

    @Override // xt3.InterfaceC83974a
    public BlockInfoFactoryImpl get() {
        return newInstance(this.helperProvider.get());
    }
}
