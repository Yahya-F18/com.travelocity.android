package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationScreenshotSharingHelper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0013\u0010)\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b(\u0010'¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationScreenshotSharingHelper;", "", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinConfirmationType", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;)V", "", "isBexBrand", "()Z", "isHcomOrVrboBrand", "", "trackShareBannerImpressionEvent", "()V", "setShareBannerVisible", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "getShareBannerViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "isEnableScreenshotSharing", "isVariant1", "isVariant2", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "Loq2/a;", "shareBannerData", "Loq2/a;", "getShareBannerData", "()Loq2/a;", "", "customerPlacementId", "Ljava/lang/String;", "getCustomerPlacementId", "()Ljava/lang/String;", "getLob", "lob", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationScreenshotSharingHelper {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final String customerPlacementId;
    private final ItinConfirmationType itinConfirmationType;

    @NotNull
    private final ShareBannerData shareBannerData;

    @NotNull
    private final ShareBannerProvider shareBannerProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: ItinConfirmationScreenshotSharingHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItinConfirmationType.values().length];
            try {
                iArr[ItinConfirmationType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItinConfirmationType.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItinConfirmationType.f48941LX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItinConfirmationType.BUNDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ItinConfirmationScreenshotSharingHelper(@NotNull BuildConfigProvider buildConfigProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull ShareBannerProvider shareBannerProvider, ItinConfirmationType itinConfirmationType) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        this.buildConfigProvider = buildConfigProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.shareBannerProvider = shareBannerProvider;
        this.itinConfirmationType = itinConfirmationType;
        this.shareBannerData = shareBannerProvider.getShareBannerData();
        this.customerPlacementId = GrowthConstants.APP_SHARE_PREFIX + getLob() + "CKOCONFSCREENSHOTSHARELINK-AND";
    }

    private final boolean isBexBrand() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia");
    }

    private final boolean isHcomOrVrboBrand() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom") || Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo");
    }

    @NotNull
    public final String getCustomerPlacementId() {
        return this.customerPlacementId;
    }

    public final String getLob() {
        ItinConfirmationType itinConfirmationType = this.itinConfirmationType;
        int i14 = itinConfirmationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        if (i14 == 1) {
            return Constants.ITIN_CONFIRMATION_HOTEL_LOB;
        }
        if (i14 == 2) {
            return Constants.ITIN_CONFIRMATION_FLIGHT_LOB;
        }
        if (i14 == 3) {
            return "LX";
        }
        if (i14 != 4) {
            return null;
        }
        return Constants.ITIN_CONFIRMATION_PACKAGES_LOB;
    }

    @NotNull
    public final ShareBannerData getShareBannerData() {
        return this.shareBannerData;
    }

    @NotNull
    public final ShareBannerViewModel getShareBannerViewModel() {
        return this.shareBannerProvider.getShareBannerViewModel();
    }

    public final boolean isEnableScreenshotSharing() {
        return isVariant1() || isVariant2();
    }

    public final boolean isVariant1() {
        if (isBexBrand()) {
            return this.tnLEvaluator.isVariantOne(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_BEX, true);
        }
        if (isHcomOrVrboBrand()) {
            return this.tnLEvaluator.isVariantOne(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_HCOM_VRBO, true);
        }
        return false;
    }

    public final boolean isVariant2() {
        if (isBexBrand()) {
            return this.tnLEvaluator.isVariantTwo(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_BEX, true);
        }
        if (isHcomOrVrboBrand()) {
            return this.tnLEvaluator.isVariantTwo(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_HCOM_VRBO, true);
        }
        return false;
    }

    public final void setShareBannerVisible() {
        this.shareBannerProvider.getShareBannerViewModel().setShowValue(true);
    }

    public final void trackShareBannerImpressionEvent() {
        ShareBannerViewModel.DefaultImpls.trackImpressionEvent$default(this.shareBannerProvider.getShareBannerViewModel(), Constants.PAGE_NAME_ITIN_CONFIRMATION, getLob(), null, 4, null);
    }
}
