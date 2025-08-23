package com.expedia.hotels.infosite.details;

import android.content.Context;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oq2.ShareBannerData;
import oq2.SocialShareButtonBannerData;

/* compiled from: HotelDetailView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailView$showBannerTopOrBottom$content$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ String $bannerPosition;
    final /* synthetic */ String $pageName;
    final /* synthetic */ ShareParams $shareBannerParams;
    final /* synthetic */ SocialShareButtonBannerData $socialShareButtonBannerData;
    final /* synthetic */ HotelDetailView this$0;

    public HotelDetailView$showBannerTopOrBottom$content$1(HotelDetailView hotelDetailView, String str, SocialShareButtonBannerData socialShareButtonBannerData, String str2, ShareParams shareParams) {
        this.this$0 = hotelDetailView;
        this.$pageName = str;
        this.$socialShareButtonBannerData = socialShareButtonBannerData;
        this.$bannerPosition = str2;
        this.$shareBannerParams = shareParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(ShareParams shareParams, HotelDetailView hotelDetailView, String str) {
        if (shareParams != null) {
            ShareScreenshot shareScreenshot = hotelDetailView.getViewmodel().getShareScreenshot();
            Context context = hotelDetailView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            shareScreenshot.showIntentWithText(context, shareParams, str);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-510686631, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.showBannerTopOrBottom.<anonymous> (HotelDetailView.kt:438)");
        }
        ShareBannerData shareBannerData = this.this$0.getViewmodel().getShareBannerProvider().getShareBannerData();
        ShareBannerViewModel shareBannerViewModel = this.this$0.getViewmodel().getShareBannerProvider().getShareBannerViewModel();
        String str = this.$pageName;
        SocialShareButtonBannerData socialShareButtonBannerData = this.$socialShareButtonBannerData;
        String str2 = this.$bannerPosition;
        interfaceC3048a.mo12271u(-1651095176);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$shareBannerParams) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$pageName);
        final ShareParams shareParams = this.$shareBannerParams;
        final HotelDetailView hotelDetailView = this.this$0;
        final String str3 = this.$pageName;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HotelDetailView$showBannerTopOrBottom$content$1.invoke$lambda$2$lambda$1(shareParams, hotelDetailView, str3);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        ShareBannerComponentKt.ShareBannerComponent(shareBannerData, shareBannerViewModel, str, socialShareButtonBannerData, null, null, null, str2, (Function0) objMo12199O, interfaceC3048a, ShareBannerData.f231588e | (SocialShareButtonBannerData.f231712e << 9), 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
