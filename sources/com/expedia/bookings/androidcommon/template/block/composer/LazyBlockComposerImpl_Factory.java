package com.expedia.bookings.androidcommon.template.block.composer;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LazyBlockComposerImpl_Factory implements InterfaceC86007c<LazyBlockComposerImpl> {
    private final InterfaceC83974a<Map<Class<? extends Block>, LazyBlockComposer>> creatorsProvider;
    private final InterfaceC83974a<Map<BlockViewType, LazyBlockComposer>> viewTypeMapProvider;

    public LazyBlockComposerImpl_Factory(InterfaceC83974a<Map<Class<? extends Block>, LazyBlockComposer>> interfaceC83974a, InterfaceC83974a<Map<BlockViewType, LazyBlockComposer>> interfaceC83974a2) {
        this.creatorsProvider = interfaceC83974a;
        this.viewTypeMapProvider = interfaceC83974a2;
    }

    public static LazyBlockComposerImpl_Factory create(InterfaceC83974a<Map<Class<? extends Block>, LazyBlockComposer>> interfaceC83974a, InterfaceC83974a<Map<BlockViewType, LazyBlockComposer>> interfaceC83974a2) {
        return new LazyBlockComposerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LazyBlockComposerImpl newInstance(Map<Class<? extends Block>, LazyBlockComposer> map, Map<BlockViewType, LazyBlockComposer> map2) {
        return new LazyBlockComposerImpl(map, map2);
    }

    @Override // xt3.InterfaceC83974a
    public LazyBlockComposerImpl get() {
        return newInstance(this.creatorsProvider.get(), this.viewTypeMapProvider.get());
    }
}
