package com.expedia.hotels.utils;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelPDPBannerHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\nR\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\r\u0010\nR\u001b\u0010\u000f\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\nR\u001b\u0010\u0011\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelPDPBannerHelperImpl;", "Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isScreenshotSharingHotelPDPBannerTop", "", "()Z", "isScreenshotSharingHotelPDPBannerTop$delegate", "Lkotlin/Lazy;", "isScreenShotSharingHotelPDPBannerBottom", "isScreenShotSharingHotelPDPBannerBottom$delegate", "isScreenshotSharingHotelDetails", "isScreenshotSharingHotelDetails$delegate", "isBannerFixControl", "isBannerFixControl$delegate", "isVrboHcomExpediaBrand", "isEnableScreenShotSharingBannerPDP", "isEnableScreenshotSharingHotelDetails", "showBannerTopOrBottom", "isVariantOne", "isVariantTwo", "isCrasherFixControl", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelPDPBannerHelperImpl implements HotelPDPBannerHelper {

    @NotNull
    public static final String BEX_FLAVOR = "expedia";

    @NotNull
    public static final String BOTTOM_BANNER = "BottomBanner";

    @NotNull
    public static final String HCOM_FLAVOR = "hcom";

    @NotNull
    public static final String TOP_BANNER = "TopBanner";

    @NotNull
    public static final String VRBO_FLAVOR = "vrbo";

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    /* renamed from: isBannerFixControl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isBannerFixControl;

    /* renamed from: isScreenShotSharingHotelPDPBannerBottom$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isScreenShotSharingHotelPDPBannerBottom;

    /* renamed from: isScreenshotSharingHotelDetails$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isScreenshotSharingHotelDetails;

    /* renamed from: isScreenshotSharingHotelPDPBannerTop$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isScreenshotSharingHotelPDPBannerTop;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    public HotelPDPBannerHelperImpl(@NotNull BuildConfigProvider buildConfigProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.buildConfigProvider = buildConfigProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.isScreenshotSharingHotelPDPBannerTop = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.utils.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelPDPBannerHelperImpl.isScreenshotSharingHotelPDPBannerTop_delegate$lambda$0(this.f53065d));
            }
        });
        this.isScreenShotSharingHotelPDPBannerBottom = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.utils.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelPDPBannerHelperImpl.isScreenShotSharingHotelPDPBannerBottom_delegate$lambda$1(this.f53066d));
            }
        });
        this.isScreenshotSharingHotelDetails = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.utils.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelPDPBannerHelperImpl.isScreenshotSharingHotelDetails_delegate$lambda$2(this.f53067d));
            }
        });
        this.isBannerFixControl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.utils.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelPDPBannerHelperImpl.isBannerFixControl_delegate$lambda$3(this.f53068d));
            }
        });
    }

    private final boolean isBannerFixControl() {
        return ((Boolean) this.isBannerFixControl.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBannerFixControl_delegate$lambda$3(HotelPDPBannerHelperImpl hotelPDPBannerHelperImpl) {
        return hotelPDPBannerHelperImpl.tnLEvaluator.isControl(TnLMVTValue.SCREENSHOT_SHARING_CRASHER_FIX, false);
    }

    private final boolean isScreenShotSharingHotelPDPBannerBottom() {
        return ((Boolean) this.isScreenShotSharingHotelPDPBannerBottom.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScreenShotSharingHotelPDPBannerBottom_delegate$lambda$1(HotelPDPBannerHelperImpl hotelPDPBannerHelperImpl) {
        return hotelPDPBannerHelperImpl.tnLEvaluator.isVariantTwo(TnLMVTValue.SCREENSHOT_SHARING_HOTEL_PDP_BANNER_TOP_OR_BOTTOM, true);
    }

    private final boolean isScreenshotSharingHotelDetails() {
        return ((Boolean) this.isScreenshotSharingHotelDetails.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScreenshotSharingHotelDetails_delegate$lambda$2(HotelPDPBannerHelperImpl hotelPDPBannerHelperImpl) {
        return hotelPDPBannerHelperImpl.tnLEvaluator.isVariant(TnLMVTValue.SCREENSHOT_SHARING_HOTEL_DETAILS, true);
    }

    private final boolean isScreenshotSharingHotelPDPBannerTop() {
        return ((Boolean) this.isScreenshotSharingHotelPDPBannerTop.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScreenshotSharingHotelPDPBannerTop_delegate$lambda$0(HotelPDPBannerHelperImpl hotelPDPBannerHelperImpl) {
        return hotelPDPBannerHelperImpl.tnLEvaluator.isVariantOne(TnLMVTValue.SCREENSHOT_SHARING_HOTEL_PDP_BANNER_TOP_OR_BOTTOM, true);
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isCrasherFixControl() {
        return isBannerFixControl();
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isEnableScreenShotSharingBannerPDP() {
        return isScreenshotSharingHotelPDPBannerTop() || isScreenShotSharingHotelPDPBannerBottom();
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isEnableScreenshotSharingHotelDetails() {
        return isScreenshotSharingHotelDetails();
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isVariantOne() {
        return isScreenshotSharingHotelPDPBannerTop();
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isVariantTwo() {
        return isScreenShotSharingHotelPDPBannerBottom();
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean isVrboHcomExpediaBrand() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo") || Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia") || Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom");
    }

    @Override // com.expedia.hotels.utils.HotelPDPBannerHelper
    public boolean showBannerTopOrBottom() {
        return (isEnableScreenShotSharingBannerPDP() || isScreenShotSharingHotelPDPBannerBottom()) && isVrboHcomExpediaBrand();
    }
}
