package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.transformer.SDUIToComposableTransformer;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SDUIComposableCreator_Factory implements InterfaceC86007c<SDUIComposableCreator> {
    private final InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>>> transformersMapProvider;

    public SDUIComposableCreator_Factory(InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>>> interfaceC83974a) {
        this.transformersMapProvider = interfaceC83974a;
    }

    public static SDUIComposableCreator_Factory create(InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>>> interfaceC83974a) {
        return new SDUIComposableCreator_Factory(interfaceC83974a);
    }

    public static SDUIComposableCreator newInstance(Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>> map) {
        return new SDUIComposableCreator(map);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIComposableCreator get() {
        return newInstance(this.transformersMapProvider.get());
    }
}
