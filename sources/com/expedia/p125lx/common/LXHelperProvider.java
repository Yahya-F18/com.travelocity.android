package com.expedia.p125lx.common;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.map.utils.MapUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.LXDistanceInfo;
import com.expedia.bookings.data.p075lx.LocationType;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpPriceBreakdownInfo;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.google.android.gms.maps.model.LatLng;
import ge.EgdsActionDialog;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41067j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC48320i0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.Activity;
import p707wk.ActivityBadge;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityLinkDialogTrigger;
import p707wk.ActivityOfferTicketType;
import p813zj.Coordinates;
import p813zj.Money;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXHelperProvider.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b+\u0010*J\u001b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b-\u0010.J9\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b/\u0010\u0012J\u0019\u00101\u001a\u00020\u001a2\b\u00100\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u001dH\u0016¢\u0006\u0004\b4\u00105J#\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0006H\u0016¢\u0006\u0004\b9\u0010\u000bJ\u0019\u0010<\u001a\u00020(2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J/\u0010B\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020(H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u0004\u0018\u00010\u001a2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u0004\u0018\u00010H2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bK\u0010JR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010L¨\u0006M"}, m122960d2 = {"Lcom/expedia/lx/common/LXHelperProvider;", "Lcom/expedia/lx/common/LXHelperSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "Lmf/d$c;", "activityTiles", "Lcom/expedia/lx/common/LXSearchResultCard;", "prepareActivities", "(Ljava/util/List;)Ljava/util/List;", "activities", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/lx/LocationType;", "Lcom/google/android/gms/maps/model/LatLng;", "sourceLocation", "prepareActivitiesWithDistance", "(Ljava/util/List;Lkotlin/Pair;)Ljava/util/List;", "Lof/a$l;", "destinationLocations", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "getDistance", "(Lkotlin/Pair;Ljava/util/List;)Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "", "rating", "", "getRatingSuperlativeText", "(D)Ljava/lang/String;", "", "approvedReviewCount", "approvedReviewCountText", "(ID)Ljava/lang/String;", "highlightedReviewCountText", "Lzj/m3;", "moneyObject", "getPriceText", "(Lzj/m3;)Ljava/lang/String;", "Lmd0/i0;", "type", "", "isAddOnDiscount", "(Lmd0/i0;)Z", "isMemberDiscount", "Lcom/expedia/bookings/platformfeatures/Money;", "getMoneyObject", "(Lzj/m3;)Lcom/expedia/bookings/platformfeatures/Money;", "setDistanceToNearestRedemptionPoint", "badgeType", "getDealTypeForTracking", "(Lmd0/i0;)Ljava/lang/String;", "numberOfReviews", "formattedReviewCount", "(I)Ljava/lang/String;", "Lwk/p5$b;", "ticketPrices", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpPriceBreakdownInfo;", "getVbpPrices", "Lsk/i$a;", "activity", "hasCampaignDeal", "(Lsk/i$a;)Z", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "isContDesc", "getToolbarSearchDateText", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "Lwk/v0;", "disclaimer", "getDisclaimerIconDialogText", "(Lwk/v0;)Ljava/lang/String;", "Lke/l;", "getOpenDialogAnalytics", "(Lwk/v0;)Lke/l;", "getCloseDialogAnalytics", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class LXHelperProvider implements LXHelperSource {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: LXHelperProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC48320i0.values().length];
            try {
                iArr[EnumC48320i0.f192636j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC48320i0.f192634h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LXHelperProvider(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final LXDistanceInfo getDistance(Pair<? extends LocationType, LatLng> sourceLocation, List<Activity.Location1> destinationLocations) {
        if (destinationLocations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = destinationLocations.iterator();
        while (it.hasNext()) {
            Coordinates coordinates = ((Activity.Location1) it.next()).getCoordinates();
            arrayList.add(Double.valueOf(MapUtils.getDistance(sourceLocation.m122971f().latitude, sourceLocation.m122971f().longitude, coordinates.getLatitude(), coordinates.getLongitude())));
        }
        C41067j.m123542C(arrayList);
        Double d14 = (Double) CollectionsKt.firstOrNull(arrayList);
        if (d14 == null) {
            return null;
        }
        double dDoubleValue = d14.doubleValue();
        LocationType locationTypeM122970e = sourceLocation.m122970e();
        LXUtils lXUtils = LXUtils.INSTANCE;
        return new LXDistanceInfo(locationTypeM122970e, LXUtils.getDistance$default(lXUtils, dDoubleValue, null, 2, null), lXUtils.getDefaultDistanceUnit());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<LXSearchResultCard> prepareActivities(List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> activityTiles) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = activityTiles.iterator();
        while (it.hasNext()) {
            arrayList.add(new LXSearchResultCard((AndroidActivityResultsActivitySearchQuery.ActivityGroup) it.next(), null, 2, 0 == true ? 1 : 0));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<LXSearchResultCard> prepareActivitiesWithDistance(List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> activities, Pair<? extends LocationType, LatLng> sourceLocation) {
        Activity.Redemption redemption;
        ArrayList arrayList = new ArrayList();
        for (AndroidActivityResultsActivitySearchQuery.ActivityGroup activityGroup : activities) {
            LXSearchResultCard lXSearchResultCard = new LXSearchResultCard(activityGroup, null, 2, 0 == true ? 1 : 0);
            Iterator<T> it = activityGroup.m164094b().iterator();
            while (it.hasNext()) {
                Activity activity = ((AndroidActivityResultsActivitySearchQuery.ActivityTile) it.next()).getActivity();
                lXSearchResultCard.setDistanceInfo(getDistance(sourceLocation, (activity == null || (redemption = activity.getRedemption()) == null) ? null : redemption.m179329a()));
                arrayList.add(lXSearchResultCard);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String approvedReviewCountText(int approvedReviewCount, double rating) {
        if (approvedReviewCount >= 1) {
            return this.stringSource.template(rating >= 3.0d ? C16007R.plurals.lx_n_reviews_TEMPLATE : C10001R.plurals.n_reviews_TEMPLATE, approvedReviewCount).putOptional(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, formattedReviewCount(approvedReviewCount)).format().toString();
        }
        return "";
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String formattedReviewCount(int numberOfReviews) {
        String str = NumberFormat.getInstance().format(numberOfReviews);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public ClientSideAnalytics getCloseDialogAnalytics(@NotNull ActivityDisclaimerDialogObject disclaimer) {
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        EgdsActionDialog.CloseAnalytics closeAnalytics = disclaimer.getDialog().getEgdsActionDialog().getCloseAnalytics();
        if (closeAnalytics != null) {
            return closeAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String getDealTypeForTracking(EnumC48320i0 badgeType) {
        int i14 = badgeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[badgeType.ordinal()];
        return i14 != 1 ? i14 != 2 ? ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE : "MIP" : Constants.MOD_PROMO_TYPE;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public String getDisclaimerIconDialogText(@NotNull ActivityDisclaimerDialogObject disclaimer) {
        String text;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        EgdsParagraph egdsParagraph = disclaimer.m252052a().get(0).getEgdsParagraph();
        if (egdsParagraph != null && (text = egdsParagraph.getText()) != null) {
            return text;
        }
        EgdsPlainText egdsPlainText = disclaimer.m252052a().get(0).getEgdsPlainText();
        if (egdsPlainText != null) {
            return egdsPlainText.getText();
        }
        return null;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public Money getMoneyObject(p813zj.Money moneyObject) {
        String code;
        String symbol;
        if (moneyObject == null) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(moneyObject.getAmount()));
        Money.CurrencyInfo currencyInfo = moneyObject.getCurrencyInfo();
        String str = "";
        if (currencyInfo == null || (code = currencyInfo.getCode()) == null) {
            code = "";
        }
        Money.CurrencyInfo currencyInfo2 = moneyObject.getCurrencyInfo();
        if (currencyInfo2 != null && (symbol = currencyInfo2.getSymbol()) != null) {
            str = symbol;
        }
        return new com.expedia.bookings.platformfeatures.Money(bigDecimal, code, str);
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public ClientSideAnalytics getOpenDialogAnalytics(@NotNull ActivityDisclaimerDialogObject disclaimer) {
        ActivityLinkDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        ActivityLinkDialogTrigger activityLinkDialogTrigger = disclaimer.getTrigger().getActivityLinkDialogTrigger();
        if (activityLinkDialogTrigger == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String getPriceText(@NotNull p813zj.Money moneyObject) {
        Intrinsics.checkNotNullParameter(moneyObject, "moneyObject");
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(moneyObject.getAmount()));
        boolean zIsDecimalPresent = LXUtils.INSTANCE.isDecimalPresent(moneyObject.getAmount());
        Money.CurrencyInfo currencyInfo = moneyObject.getCurrencyInfo();
        if (currencyInfo == null) {
            return "";
        }
        String formattedMoneyUsingCurrencySymbol = new com.expedia.bookings.platformfeatures.Money(bigDecimal, currencyInfo.getCode(), currencyInfo.getSymbol()).getFormattedMoneyUsingCurrencySymbol(zIsDecimalPresent);
        Intrinsics.checkNotNullExpressionValue(formattedMoneyUsingCurrencySymbol, "getFormattedMoneyUsingCurrencySymbol(...)");
        return formattedMoneyUsingCurrencySymbol;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String getRatingSuperlativeText(double rating) {
        return (rating < 3.0d || rating >= 3.5d) ? (rating < 3.5d || rating >= 4.0d) ? (rating < 4.0d || rating >= 4.5d) ? (4.5d > rating || rating > 5.0d) ? "" : this.stringSource.fetch(C16007R.string.lx_recommendation_superlativeAmazing) : this.stringSource.fetch(C16007R.string.lx_recommendation_superlativeGreat) : this.stringSource.fetch(C16007R.string.lx_recommendation_superlativeGood) : this.stringSource.fetch(C16007R.string.lx_recommendation_no_superlative);
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String getToolbarSearchDateText(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean isContDesc) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (endDate.isEqual(startDate)) {
            return LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        }
        return stringSource.template(isContDesc ? C10001R.string.start_to_end_date_range_cont_desc_TEMPLATE : C10001R.string.start_dash_end_date_range_TEMPLATE).put("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(startDate)).put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)).format().toString();
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public List<VbpPriceBreakdownInfo> getVbpPrices(@NotNull List<ActivityOfferTicketType.Price> ticketPrices) {
        Intrinsics.checkNotNullParameter(ticketPrices, "ticketPrices");
        ArrayList arrayList = new ArrayList();
        for (ActivityOfferTicketType.Price price : ticketPrices) {
            arrayList.add(new VbpPriceBreakdownInfo(price.getSelectedCount(), getPriceText(price.getPerTravelerPrice().getActivityPrice().getLead().getMoney())));
        }
        return arrayList;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public boolean hasCampaignDeal(AndroidActivityDetailsActivityInfoQuery.Activity activity) {
        AndroidActivityDetailsActivityInfoQuery.Badges badges;
        AndroidActivityDetailsActivityInfoQuery.Secondary secondary;
        ActivityBadge activityBadge;
        EnumC48320i0 type;
        if (activity == null || (badges = activity.getBadges()) == null || (secondary = badges.getSecondary()) == null || (activityBadge = secondary.getActivityBadge()) == null || (type = activityBadge.getType()) == null) {
            return false;
        }
        return type.equals(EnumC48320i0.f192633g);
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public String highlightedReviewCountText(int approvedReviewCount, double rating) {
        if (approvedReviewCount < 1) {
            return "";
        }
        return this.stringSource.template(C10001R.plurals.n_reviews_TEMPLATE, approvedReviewCount).putOptional(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, formattedReviewCount(approvedReviewCount)).format().toString();
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public boolean isAddOnDiscount(EnumC48320i0 type) {
        return type == EnumC48320i0.f192634h;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    public boolean isMemberDiscount(EnumC48320i0 type) {
        return type == EnumC48320i0.f192636j;
    }

    @Override // com.expedia.p125lx.common.LXHelperSource
    @NotNull
    public List<LXSearchResultCard> setDistanceToNearestRedemptionPoint(@NotNull List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> activities, Pair<? extends LocationType, LatLng> sourceLocation) {
        Intrinsics.checkNotNullParameter(activities, "activities");
        return sourceLocation == null ? prepareActivities(activities) : prepareActivitiesWithDistance(activities, sourceLocation);
    }
}
