package com.expedia.hotels.infosite.gallery.util;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelGalleryManager_Factory implements InterfaceC86007c<HotelGalleryManager> {

    public static final class InstanceHolder {
        private static final HotelGalleryManager_Factory INSTANCE = new HotelGalleryManager_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelGalleryManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelGalleryManager newInstance() {
        return new HotelGalleryManager();
    }

    @Override // xt3.InterfaceC83974a
    public HotelGalleryManager get() {
        return newInstance();
    }
}
