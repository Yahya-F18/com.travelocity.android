package com.expedia.bookings.tripplanning.crosssell;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.packages.deeplink.PackageDeepLinkIntentBuilder;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.navigation.PackageNavUtilsWrapper;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: TripPlanningHotelXSellViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J.\u0010 \u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellViewModel;", "Landroid/view/View$OnClickListener;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "packageDeepLinkIntentBuilder", "Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;", "packageNavUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/PackageNavUtilsWrapper;", "tripPlanningHotelXSellTracking", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;Lcom/expedia/bookings/utils/navigation/PackageNavUtilsWrapper;Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellTracking;)V", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "adults", "", "Ljava/lang/Integer;", "children", "", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "hasXSell", "", "getHeading", "", "setSearchInfo", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningHotelXSellViewModel implements View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;
    private Integer adults;
    private List<Integer> children;
    private LocalDate endDate;

    @NotNull
    private final PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder;

    @NotNull
    private final PackageNavUtilsWrapper packageNavUtilsWrapper;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;
    private LocalDate startDate;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningHotelXSellTracking tripPlanningHotelXSellTracking;

    public TripPlanningHotelXSellViewModel(@NotNull StringSource stringSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder, @NotNull PackageNavUtilsWrapper packageNavUtilsWrapper, @NotNull TripPlanningHotelXSellTracking tripPlanningHotelXSellTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(packageDeepLinkIntentBuilder, "packageDeepLinkIntentBuilder");
        Intrinsics.checkNotNullParameter(packageNavUtilsWrapper, "packageNavUtilsWrapper");
        Intrinsics.checkNotNullParameter(tripPlanningHotelXSellTracking, "tripPlanningHotelXSellTracking");
        this.stringSource = stringSource;
        this.abTestEvaluator = abTestEvaluator;
        this.pointOfSaleSource = pointOfSaleSource;
        this.packageDeepLinkIntentBuilder = packageDeepLinkIntentBuilder;
        this.packageNavUtilsWrapper = packageNavUtilsWrapper;
        this.tripPlanningHotelXSellTracking = tripPlanningHotelXSellTracking;
    }

    @NotNull
    public final String getHeading() {
        if (!hasXSell()) {
            return "";
        }
        IPointOfSale pointOfSale = this.pointOfSaleSource.getPointOfSale();
        Integer tripOverviewHotelXSellAmount = pointOfSale.getTripOverviewHotelXSellAmount();
        Intrinsics.checkNotNullExpressionValue(tripOverviewHotelXSellAmount, "getTripOverviewHotelXSellAmount(...)");
        return this.stringSource.fetchWithPhrase(C9869R.string.trip_planning_hotel_xsell_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("amount", new Money(tripOverviewHotelXSellAmount.intValue(), pointOfSale.getTripOverviewHotelXSellCurrencyCode()).getApiFormattedPrice())));
    }

    public final boolean hasXSell() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest TripPlanningFolderHotelXSell = AbacusUtils.TripPlanningFolderHotelXSell;
        Intrinsics.checkNotNullExpressionValue(TripPlanningFolderHotelXSell, "TripPlanningFolderHotelXSell");
        boolean zIsVariant1 = aBTestEvaluator.isVariant1(TripPlanningFolderHotelXSell);
        IPointOfSale pointOfSale = this.pointOfSaleSource.getPointOfSale();
        if (!zIsVariant1 || !pointOfSale.supports(LineOfBusiness.PACKAGES)) {
            return false;
        }
        Integer tripOverviewHotelXSellAmount = pointOfSale.getTripOverviewHotelXSellAmount();
        return (tripOverviewHotelXSellAmount == null || tripOverviewHotelXSellAmount.intValue() != 0) && !Intrinsics.m123810e(pointOfSale.getTripOverviewHotelXSellCurrencyCode(), "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningHotelXSellTracking.trackHotelXSellClick();
        PackageDeepLink packageDeepLink = new PackageDeepLink();
        packageDeepLink.setStartDate(this.startDate);
        packageDeepLink.setEndDate(this.endDate);
        Integer num = this.adults;
        if (num != null) {
            packageDeepLink.setMultiRoomAdults(C41077t.m123595o(TuplesKt.m122991a(1, Integer.valueOf(num.intValue()))));
        }
        List<Integer> list = this.children;
        if (list != null) {
            packageDeepLink.setMultiRoomChildren(C41077t.m123595o(TuplesKt.m122991a(1, CollectionsKt.m123358t1(list))));
        }
        PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilderFrom = this.packageDeepLinkIntentBuilder.from(packageDeepLink);
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intent intentBuild = packageDeepLinkIntentBuilderFrom.build(context);
        PackageNavUtilsWrapper packageNavUtilsWrapper = this.packageNavUtilsWrapper;
        Context context2 = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        packageNavUtilsWrapper.goToPackages(context2, intentBuild);
    }

    public final void setSearchInfo(@NotNull LocalDate startDate, LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public final void setSearchInfo(@NotNull LocalDate startDate, LocalDate endDate, int adults, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(children, "children");
        this.startDate = startDate;
        this.endDate = endDate;
        this.adults = Integer.valueOf(adults);
        this.children = children;
    }
}
