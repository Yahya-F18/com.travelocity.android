package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerDependencySource;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel;
import com.expedia.bookings.itin.tripstore.data.AttachCardAction;
import com.expedia.bookings.itin.tripstore.data.AttachCardContent;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideImageChevronBannerViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10855xc4d0a547 implements InterfaceC86007c<Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel>> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<ImageChevronBannerDependencySource> imageChevronBannerDependencySourceProvider;
    private final ItinConfirmationScreenModule module;

    public C10855xc4d0a547(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ImageChevronBannerDependencySource> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.imageChevronBannerDependencySourceProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
    }

    public static C10855xc4d0a547 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ImageChevronBannerDependencySource> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        return new C10855xc4d0a547(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel> provideImageChevronBannerViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ImageChevronBannerDependencySource imageChevronBannerDependencySource, ItinConfirmationTracking itinConfirmationTracking) {
        return (Function2) C86010f.m270122e(itinConfirmationScreenModule.provideImageChevronBannerViewModelFactory$trips_release(imageChevronBannerDependencySource, itinConfirmationTracking));
    }

    @Override // xt3.InterfaceC83974a
    public Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel> get() {
        return provideImageChevronBannerViewModelFactory$trips_release(this.module, this.imageChevronBannerDependencySourceProvider.get(), this.confirmationTrackingProvider.get());
    }
}
