package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarouselComponent_Factory implements InterfaceC86007c<CarouselComponent> {

    public static final class InstanceHolder {
        private static final CarouselComponent_Factory INSTANCE = new CarouselComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static CarouselComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarouselComponent newInstance() {
        return new CarouselComponent();
    }

    @Override // xt3.InterfaceC83974a
    public CarouselComponent get() {
        return newInstance();
    }
}
