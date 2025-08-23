package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PropertySummaryAmenitiesComponent_Factory implements InterfaceC86007c<PropertySummaryAmenitiesComponent> {

    public static final class InstanceHolder {
        private static final PropertySummaryAmenitiesComponent_Factory INSTANCE = new PropertySummaryAmenitiesComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static PropertySummaryAmenitiesComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PropertySummaryAmenitiesComponent newInstance() {
        return new PropertySummaryAmenitiesComponent();
    }

    @Override // xt3.InterfaceC83974a
    public PropertySummaryAmenitiesComponent get() {
        return newInstance();
    }
}
