package com.expedia.bookings.androidcommon.template.block.composer;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BlockComposerImpl_Factory implements InterfaceC86007c<BlockComposerImpl> {
    private final InterfaceC83974a<Map<BlockViewType, BlockComposer>> viewTypeMapProvider;

    public BlockComposerImpl_Factory(InterfaceC83974a<Map<BlockViewType, BlockComposer>> interfaceC83974a) {
        this.viewTypeMapProvider = interfaceC83974a;
    }

    public static BlockComposerImpl_Factory create(InterfaceC83974a<Map<BlockViewType, BlockComposer>> interfaceC83974a) {
        return new BlockComposerImpl_Factory(interfaceC83974a);
    }

    public static BlockComposerImpl newInstance(Map<BlockViewType, BlockComposer> map) {
        return new BlockComposerImpl(map);
    }

    @Override // xt3.InterfaceC83974a
    public BlockComposerImpl get() {
        return newInstance(this.viewTypeMapProvider.get());
    }
}
