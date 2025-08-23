package com.expedia.p125lx.common;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.LocationType;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpPriceBreakdownInfo;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import md0.EnumC48320i0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityOfferTicketType;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXHelperSource.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0015\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH&¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0007H&¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010)H&¢\u0006\u0004\b+\u0010,J#\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00192\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0019H&¢\u0006\u0004\b0\u00101J/\u00108\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0012H&¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u0004\u0018\u00010>2\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\bA\u0010@¨\u0006B"}, m122960d2 = {"Lcom/expedia/lx/common/LXHelperSource;", "", "", "rating", "", "getRatingSuperlativeText", "(D)Ljava/lang/String;", "", "approvedReviewCount", "approvedReviewCountText", "(ID)Ljava/lang/String;", "highlightedReviewCountText", "Lzj/m3;", "moneyObject", "getPriceText", "(Lzj/m3;)Ljava/lang/String;", "Lmd0/i0;", "type", "", "isAddOnDiscount", "(Lmd0/i0;)Z", "isMemberDiscount", "Lcom/expedia/bookings/platformfeatures/Money;", "getMoneyObject", "(Lzj/m3;)Lcom/expedia/bookings/platformfeatures/Money;", "", "Lmf/d$c;", "activities", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/lx/LocationType;", "Lcom/google/android/gms/maps/model/LatLng;", "sourceLocation", "Lcom/expedia/lx/common/LXSearchResultCard;", "setDistanceToNearestRedemptionPoint", "(Ljava/util/List;Lkotlin/Pair;)Ljava/util/List;", "badgeType", "getDealTypeForTracking", "(Lmd0/i0;)Ljava/lang/String;", "numberOfReviews", "formattedReviewCount", "(I)Ljava/lang/String;", "Lsk/i$a;", "activity", "hasCampaignDeal", "(Lsk/i$a;)Z", "Lwk/p5$b;", "ticketPrices", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpPriceBreakdownInfo;", "getVbpPrices", "(Ljava/util/List;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "isContDesc", "getToolbarSearchDateText", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "Lwk/v0;", "disclaimer", "getDisclaimerIconDialogText", "(Lwk/v0;)Ljava/lang/String;", "Lke/l;", "getOpenDialogAnalytics", "(Lwk/v0;)Lke/l;", "getCloseDialogAnalytics", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface LXHelperSource {
    @NotNull
    String approvedReviewCountText(int approvedReviewCount, double rating);

    @NotNull
    String formattedReviewCount(int numberOfReviews);

    ClientSideAnalytics getCloseDialogAnalytics(@NotNull ActivityDisclaimerDialogObject disclaimer);

    @NotNull
    String getDealTypeForTracking(EnumC48320i0 badgeType);

    String getDisclaimerIconDialogText(@NotNull ActivityDisclaimerDialogObject disclaimer);

    Money getMoneyObject(p813zj.Money moneyObject);

    ClientSideAnalytics getOpenDialogAnalytics(@NotNull ActivityDisclaimerDialogObject disclaimer);

    @NotNull
    String getPriceText(@NotNull p813zj.Money moneyObject);

    @NotNull
    String getRatingSuperlativeText(double rating);

    @NotNull
    String getToolbarSearchDateText(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean isContDesc);

    @NotNull
    List<VbpPriceBreakdownInfo> getVbpPrices(@NotNull List<ActivityOfferTicketType.Price> ticketPrices);

    boolean hasCampaignDeal(AndroidActivityDetailsActivityInfoQuery.Activity activity);

    @NotNull
    String highlightedReviewCountText(int approvedReviewCount, double rating);

    boolean isAddOnDiscount(EnumC48320i0 type);

    boolean isMemberDiscount(EnumC48320i0 type);

    @NotNull
    List<LXSearchResultCard> setDistanceToNearestRedemptionPoint(@NotNull List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> activities, Pair<? extends LocationType, LatLng> sourceLocation);
}
