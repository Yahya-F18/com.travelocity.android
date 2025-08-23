package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenshotSharingHelper_Factory implements InterfaceC86007c<ItinConfirmationScreenshotSharingHelper> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ItinConfirmationType> itinConfirmationTypeProvider;
    private final InterfaceC83974a<ShareBannerProvider> shareBannerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ItinConfirmationScreenshotSharingHelper_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<ItinConfirmationType> interfaceC83974a4) {
        this.buildConfigProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.shareBannerProvider = interfaceC83974a3;
        this.itinConfirmationTypeProvider = interfaceC83974a4;
    }

    public static ItinConfirmationScreenshotSharingHelper_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<ItinConfirmationType> interfaceC83974a4) {
        return new ItinConfirmationScreenshotSharingHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ItinConfirmationScreenshotSharingHelper newInstance(BuildConfigProvider buildConfigProvider, TnLEvaluator tnLEvaluator, ShareBannerProvider shareBannerProvider, ItinConfirmationType itinConfirmationType) {
        return new ItinConfirmationScreenshotSharingHelper(buildConfigProvider, tnLEvaluator, shareBannerProvider, itinConfirmationType);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationScreenshotSharingHelper get() {
        return newInstance(this.buildConfigProvider.get(), this.tnLEvaluatorProvider.get(), this.shareBannerProvider.get(), this.itinConfirmationTypeProvider.get());
    }
}
