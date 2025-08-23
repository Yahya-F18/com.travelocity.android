package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationRecyclerViewAdapterViewModelImpl_Factory implements InterfaceC86007c<ItinConfirmationRecyclerViewAdapterViewModelImpl> {
    private final InterfaceC83974a<IViewAdapterDelegate> attachBannerDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> carOnlineCheckinDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> celebratoryHeaderDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> collisionProtectionDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> couponInfoDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> dividerDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> earnedMessagingDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> failedSplitTicketDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> imageChevronBannerDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> itinAncillaryErrorDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> itineraryNumberTextDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> lxCrossSellDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> oneKeyBannerDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> oneKeyPrenotBannerDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> optionalityDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> pricingRewardsDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> productAddressDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> productTitleDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> productVendorDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> rafDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> rightChevronViewDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> shareItineraryButtonDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> slimConfirmationDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> spacingDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> timingInfoDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> timingInfoHeaderDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> tripsAttachSavingsDelegateProvider;
    private final InterfaceC83974a<IViewAdapterDelegate> walletButtonDelegateProvider;

    public ItinConfirmationRecyclerViewAdapterViewModelImpl_Factory(InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a2, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a3, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a4, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a5, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a6, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a7, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a8, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a9, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a10, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a11, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a12, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a13, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a14, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a15, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a16, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a17, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a18, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a19, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a20, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a21, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a22, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a23, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a24, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a25, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a26, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a27, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a28) {
        this.celebratoryHeaderDelegateProvider = interfaceC83974a;
        this.slimConfirmationDelegateProvider = interfaceC83974a2;
        this.productTitleDelegateProvider = interfaceC83974a3;
        this.itineraryNumberTextDelegateProvider = interfaceC83974a4;
        this.dividerDelegateProvider = interfaceC83974a5;
        this.timingInfoDelegateProvider = interfaceC83974a6;
        this.pricingRewardsDelegateProvider = interfaceC83974a7;
        this.failedSplitTicketDelegateProvider = interfaceC83974a8;
        this.spacingDelegateProvider = interfaceC83974a9;
        this.timingInfoHeaderDelegateProvider = interfaceC83974a10;
        this.imageChevronBannerDelegateProvider = interfaceC83974a11;
        this.rightChevronViewDelegateProvider = interfaceC83974a12;
        this.productVendorDelegateProvider = interfaceC83974a13;
        this.productAddressDelegateProvider = interfaceC83974a14;
        this.collisionProtectionDelegateProvider = interfaceC83974a15;
        this.couponInfoDelegateProvider = interfaceC83974a16;
        this.lxCrossSellDelegateProvider = interfaceC83974a17;
        this.carOnlineCheckinDelegateProvider = interfaceC83974a18;
        this.earnedMessagingDelegateProvider = interfaceC83974a19;
        this.rafDelegateProvider = interfaceC83974a20;
        this.oneKeyBannerDelegateProvider = interfaceC83974a21;
        this.shareItineraryButtonDelegateProvider = interfaceC83974a22;
        this.tripsAttachSavingsDelegateProvider = interfaceC83974a23;
        this.itinAncillaryErrorDelegateProvider = interfaceC83974a24;
        this.attachBannerDelegateProvider = interfaceC83974a25;
        this.walletButtonDelegateProvider = interfaceC83974a26;
        this.optionalityDelegateProvider = interfaceC83974a27;
        this.oneKeyPrenotBannerDelegateProvider = interfaceC83974a28;
    }

    public static ItinConfirmationRecyclerViewAdapterViewModelImpl_Factory create(InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a2, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a3, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a4, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a5, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a6, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a7, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a8, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a9, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a10, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a11, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a12, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a13, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a14, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a15, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a16, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a17, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a18, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a19, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a20, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a21, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a22, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a23, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a24, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a25, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a26, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a27, InterfaceC83974a<IViewAdapterDelegate> interfaceC83974a28) {
        return new ItinConfirmationRecyclerViewAdapterViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28);
    }

    public static ItinConfirmationRecyclerViewAdapterViewModelImpl newInstance(IViewAdapterDelegate iViewAdapterDelegate, IViewAdapterDelegate iViewAdapterDelegate2, IViewAdapterDelegate iViewAdapterDelegate3, IViewAdapterDelegate iViewAdapterDelegate4, IViewAdapterDelegate iViewAdapterDelegate5, IViewAdapterDelegate iViewAdapterDelegate6, IViewAdapterDelegate iViewAdapterDelegate7, IViewAdapterDelegate iViewAdapterDelegate8, IViewAdapterDelegate iViewAdapterDelegate9, IViewAdapterDelegate iViewAdapterDelegate10, IViewAdapterDelegate iViewAdapterDelegate11, IViewAdapterDelegate iViewAdapterDelegate12, IViewAdapterDelegate iViewAdapterDelegate13, IViewAdapterDelegate iViewAdapterDelegate14, IViewAdapterDelegate iViewAdapterDelegate15, IViewAdapterDelegate iViewAdapterDelegate16, IViewAdapterDelegate iViewAdapterDelegate17, IViewAdapterDelegate iViewAdapterDelegate18, IViewAdapterDelegate iViewAdapterDelegate19, IViewAdapterDelegate iViewAdapterDelegate20, IViewAdapterDelegate iViewAdapterDelegate21, IViewAdapterDelegate iViewAdapterDelegate22, IViewAdapterDelegate iViewAdapterDelegate23, IViewAdapterDelegate iViewAdapterDelegate24, IViewAdapterDelegate iViewAdapterDelegate25, IViewAdapterDelegate iViewAdapterDelegate26, IViewAdapterDelegate iViewAdapterDelegate27, IViewAdapterDelegate iViewAdapterDelegate28) {
        return new ItinConfirmationRecyclerViewAdapterViewModelImpl(iViewAdapterDelegate, iViewAdapterDelegate2, iViewAdapterDelegate3, iViewAdapterDelegate4, iViewAdapterDelegate5, iViewAdapterDelegate6, iViewAdapterDelegate7, iViewAdapterDelegate8, iViewAdapterDelegate9, iViewAdapterDelegate10, iViewAdapterDelegate11, iViewAdapterDelegate12, iViewAdapterDelegate13, iViewAdapterDelegate14, iViewAdapterDelegate15, iViewAdapterDelegate16, iViewAdapterDelegate17, iViewAdapterDelegate18, iViewAdapterDelegate19, iViewAdapterDelegate20, iViewAdapterDelegate21, iViewAdapterDelegate22, iViewAdapterDelegate23, iViewAdapterDelegate24, iViewAdapterDelegate25, iViewAdapterDelegate26, iViewAdapterDelegate27, iViewAdapterDelegate28);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRecyclerViewAdapterViewModelImpl get() {
        return newInstance(this.celebratoryHeaderDelegateProvider.get(), this.slimConfirmationDelegateProvider.get(), this.productTitleDelegateProvider.get(), this.itineraryNumberTextDelegateProvider.get(), this.dividerDelegateProvider.get(), this.timingInfoDelegateProvider.get(), this.pricingRewardsDelegateProvider.get(), this.failedSplitTicketDelegateProvider.get(), this.spacingDelegateProvider.get(), this.timingInfoHeaderDelegateProvider.get(), this.imageChevronBannerDelegateProvider.get(), this.rightChevronViewDelegateProvider.get(), this.productVendorDelegateProvider.get(), this.productAddressDelegateProvider.get(), this.collisionProtectionDelegateProvider.get(), this.couponInfoDelegateProvider.get(), this.lxCrossSellDelegateProvider.get(), this.carOnlineCheckinDelegateProvider.get(), this.earnedMessagingDelegateProvider.get(), this.rafDelegateProvider.get(), this.oneKeyBannerDelegateProvider.get(), this.shareItineraryButtonDelegateProvider.get(), this.tripsAttachSavingsDelegateProvider.get(), this.itinAncillaryErrorDelegateProvider.get(), this.attachBannerDelegateProvider.get(), this.walletButtonDelegateProvider.get(), this.optionalityDelegateProvider.get(), this.oneKeyPrenotBannerDelegateProvider.get());
    }
}
