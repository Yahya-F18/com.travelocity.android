package com.expedia.productdetails.template;

import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsComponentManager_Factory implements InterfaceC86007c<ProductDetailsComponentManager> {
    private final InterfaceC83974a<Map<String, ProductDetailsComponent>> componentMapProvider;

    public ProductDetailsComponentManager_Factory(InterfaceC83974a<Map<String, ProductDetailsComponent>> interfaceC83974a) {
        this.componentMapProvider = interfaceC83974a;
    }

    public static ProductDetailsComponentManager_Factory create(InterfaceC83974a<Map<String, ProductDetailsComponent>> interfaceC83974a) {
        return new ProductDetailsComponentManager_Factory(interfaceC83974a);
    }

    public static ProductDetailsComponentManager newInstance(Map<String, ProductDetailsComponent> map) {
        return new ProductDetailsComponentManager(map);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsComponentManager get() {
        return newInstance(this.componentMapProvider.get());
    }
}
