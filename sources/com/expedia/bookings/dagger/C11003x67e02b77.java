package com.expedia.bookings.dagger;

import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideHotelSortAndFilterManagerFactory */
/* loaded from: classes4.dex */
public final class C11003x67e02b77 implements InterfaceC86007c<HotelSortAndFilterManager> {
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;

    public C11003x67e02b77(InterfaceC83974a<HotelSearchManager> interfaceC83974a) {
        this.hotelSearchManagerProvider = interfaceC83974a;
    }

    public static C11003x67e02b77 create(InterfaceC83974a<HotelSearchManager> interfaceC83974a) {
        return new C11003x67e02b77(interfaceC83974a);
    }

    public static HotelSortAndFilterManager provideHotelSortAndFilterManager(HotelSearchManager hotelSearchManager) {
        return (HotelSortAndFilterManager) C86010f.m270122e(PackageModuleV2.INSTANCE.provideHotelSortAndFilterManager(hotelSearchManager));
    }

    @Override // xt3.InterfaceC83974a
    public HotelSortAndFilterManager get() {
        return provideHotelSortAndFilterManager(this.hotelSearchManagerProvider.get());
    }
}
