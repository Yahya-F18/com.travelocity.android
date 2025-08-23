package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DamageIncidentalComponent_Factory implements InterfaceC86007c<DamageIncidentalComponent> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;

    public DamageIncidentalComponent_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.featureConfigProvider = interfaceC83974a;
    }

    public static DamageIncidentalComponent_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new DamageIncidentalComponent_Factory(interfaceC83974a);
    }

    public static DamageIncidentalComponent newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new DamageIncidentalComponent(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public DamageIncidentalComponent get() {
        return newInstance(this.featureConfigProvider.get());
    }
}
