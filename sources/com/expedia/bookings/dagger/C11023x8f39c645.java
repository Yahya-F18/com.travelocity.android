package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideBookingServicingKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11023x8f39c645 implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;

    public C11023x8f39c645(InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a) {
        this.bookingServicingKeyComponentsProvider = interfaceC83974a;
    }

    public static C11023x8f39c645 create(InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a) {
        return new C11023x8f39c645(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideBookingServicingKeyComponents(BookingServicingKeyComponents bookingServicingKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideBookingServicingKeyComponents(bookingServicingKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideBookingServicingKeyComponents(this.bookingServicingKeyComponentsProvider.get());
    }
}
