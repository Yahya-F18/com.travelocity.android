package com.expedia.productdetails.keyComponents;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsKeyComponentsProvider_Factory implements InterfaceC86007c<ProductDetailsKeyComponentsProvider> {
    private final InterfaceC83974a<Map<LineOfBusiness, ProductDetailLoBKeyComponents>> lobProductDetailsKeyComponentsMapProvider;

    public ProductDetailsKeyComponentsProvider_Factory(InterfaceC83974a<Map<LineOfBusiness, ProductDetailLoBKeyComponents>> interfaceC83974a) {
        this.lobProductDetailsKeyComponentsMapProvider = interfaceC83974a;
    }

    public static ProductDetailsKeyComponentsProvider_Factory create(InterfaceC83974a<Map<LineOfBusiness, ProductDetailLoBKeyComponents>> interfaceC83974a) {
        return new ProductDetailsKeyComponentsProvider_Factory(interfaceC83974a);
    }

    public static ProductDetailsKeyComponentsProvider newInstance(Map<LineOfBusiness, ProductDetailLoBKeyComponents> map) {
        return new ProductDetailsKeyComponentsProvider(map);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsKeyComponentsProvider get() {
        return newInstance(this.lobProductDetailsKeyComponentsMapProvider.get());
    }
}
