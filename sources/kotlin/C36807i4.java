package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCommissionInfo;
import p378kc.AffiliatesCommissionInfoItem;
import p378kc.AffiliatesLodgingCardCarouselItem;
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import p378kc.AffiliatesOutwardLinkAction;

/* compiled from: AffiliatesStatsDataExt.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\n\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006*\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lkc/gi$c;", "Lkc/d7;", "e", "(Lkc/gi$c;)Lkc/d7;", "b", "Lkc/gi;", "", "g", "(Lkc/gi;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/gi$c;)Ljava/lang/String;", "Lke/n2;", PhoneLaunchActivity.TAG, "(Lkc/gi$c;)Lke/n2;", "d", "h", "(Lke/n2;)Ljava/lang/String;", "Lkc/yh;", "Lkc/lk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/yh;)Lkc/lk;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.i4 */
/* loaded from: classes18.dex */
public final class C36807i4 {
    /* renamed from: a */
    public static final AffiliatesOutwardLinkAction m110278a(@NotNull AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem) {
        Intrinsics.checkNotNullParameter(affiliatesLodgingCardCarouselItem, "<this>");
        return affiliatesLodgingCardCarouselItem.getCardLinkAction().getAffiliatesLinkAction().getAffiliatesOutwardLinkAction();
    }

    /* renamed from: b */
    public static final AffiliatesCommissionInfoItem m110279b(@NotNull AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
        Intrinsics.checkNotNullParameter(commissionInfo, "<this>");
        AffiliatesCommissionInfo.AvgBookingValue avgBookingValue = commissionInfo.getAffiliatesCommissionInfo().getAvgBookingValue();
        if (avgBookingValue != null) {
            return avgBookingValue.getAffiliatesCommissionInfoItem();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final String m110280c(@NotNull AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
        Intrinsics.checkNotNullParameter(commissionInfo, "<this>");
        return commissionInfo.getAffiliatesCommissionInfo().getTitle();
    }

    @NotNull
    /* renamed from: d */
    public static final String m110281d(@NotNull AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
        Intrinsics.checkNotNullParameter(commissionInfo, "<this>");
        return commissionInfo.getAffiliatesCommissionInfo().getBrandDomain();
    }

    /* renamed from: e */
    public static final AffiliatesCommissionInfoItem m110282e(@NotNull AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
        Intrinsics.checkNotNullParameter(commissionInfo, "<this>");
        AffiliatesCommissionInfo.EstimatedCommission estimatedCommission = commissionInfo.getAffiliatesCommissionInfo().getEstimatedCommission();
        if (estimatedCommission != null) {
            return estimatedCommission.getAffiliatesCommissionInfoItem();
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public static final Mark m110283f(@NotNull AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
        Intrinsics.checkNotNullParameter(commissionInfo, "<this>");
        return commissionInfo.getAffiliatesCommissionInfo().getBrandLogo().getMark();
    }

    @NotNull
    /* renamed from: g */
    public static final String m110284g(@NotNull AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse) {
        Intrinsics.checkNotNullParameter(affiliatesLodgingStatsSuccessResponse, "<this>");
        return affiliatesLodgingStatsSuccessResponse.getLodgingInfo().getAffiliatesStatsLodgingInfo().getPropertyName();
    }

    /* renamed from: h */
    public static final String m110285h(@NotNull Mark mark) {
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(mark, "<this>");
        Mark.Url url = mark.getUrl();
        if (url == null || (httpURI = url.getHttpURI()) == null) {
            return null;
        }
        return httpURI.getValue();
    }
}
