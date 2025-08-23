package com.expedia.bookings.androidcommon.viewmodel;

import com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BlockingBannerDialogViewModelImpl_Factory implements InterfaceC86007c<BlockingBannerDialogViewModelImpl> {
    private final InterfaceC83974a<BlockingBannerTracking> blockingBannerTrackingProvider;

    public BlockingBannerDialogViewModelImpl_Factory(InterfaceC83974a<BlockingBannerTracking> interfaceC83974a) {
        this.blockingBannerTrackingProvider = interfaceC83974a;
    }

    public static BlockingBannerDialogViewModelImpl_Factory create(InterfaceC83974a<BlockingBannerTracking> interfaceC83974a) {
        return new BlockingBannerDialogViewModelImpl_Factory(interfaceC83974a);
    }

    public static BlockingBannerDialogViewModelImpl newInstance(BlockingBannerTracking blockingBannerTracking) {
        return new BlockingBannerDialogViewModelImpl(blockingBannerTracking);
    }

    @Override // xt3.InterfaceC83974a
    public BlockingBannerDialogViewModelImpl get() {
        return newInstance(this.blockingBannerTrackingProvider.get());
    }
}
