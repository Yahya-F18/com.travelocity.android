package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ElementsToEGCItemsResolver_Factory implements InterfaceC86007c<ElementsToEGCItemsResolver> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>>> transformerMapProvider;

    public ElementsToEGCItemsResolver_Factory(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a, InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>>> interfaceC83974a2) {
        this.loggerProvider = interfaceC83974a;
        this.transformerMapProvider = interfaceC83974a2;
    }

    public static ElementsToEGCItemsResolver_Factory create(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a, InterfaceC83974a<Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>>> interfaceC83974a2) {
        return new ElementsToEGCItemsResolver_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ElementsToEGCItemsResolver newInstance(ProfileAnalyticsLogger profileAnalyticsLogger, Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>> map) {
        return new ElementsToEGCItemsResolver(profileAnalyticsLogger, map);
    }

    @Override // xt3.InterfaceC83974a
    public ElementsToEGCItemsResolver get() {
        return newInstance(this.loggerProvider.get(), this.transformerMapProvider.get());
    }
}
