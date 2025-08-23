package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem;
import com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.storefront.fastnfurious.FnFStoreFrontItemFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p809zf.InlineNotificationQuery;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class PhoneLaunchFragmentViewModelImpl$storefrontItems$1 extends FunctionReferenceImpl implements Function20<Boolean, HomeFYBState, List<? extends TripFolder>, PriceInsightItem, List<? extends PriceInsightLivePriceItem>, CouponCardItem, HomeContinueUserStateModules, MojoCollection, MerchandisingCampaign, List<? extends MerchandisingCampaign>, DestinationDiscoveryModules, ReferralCollectionState, OneKeyLoyaltyBannerItem, InlineNotificationQuery.Data, WarmStartNameItem, UpcomingSavedTripsAndReviewCollection, StorefrontItem, LocationInfoItem, HomeCollectionsAndRecommendations, Object, List<? extends StorefrontItem>> {
    public PhoneLaunchFragmentViewModelImpl$storefrontItems$1(Object obj) {
        super(20, obj, FnFStoreFrontItemFactory.class, "fnfStoreFrontItems", "fnfStoreFrontItems(ZLcom/expedia/bookings/launch/HomeFYBState;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;Ljava/util/List;Lcom/expedia/bookings/launch/DestinationDiscoveryModules;Lcom/expedia/bookings/launch/ReferralCollectionState;Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;Lcom/bex/graphqlmodels/legacy/spinner/notifications/InlineNotificationQuery$Data;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function20
    public /* bridge */ /* synthetic */ List<? extends StorefrontItem> invoke(Boolean bool, HomeFYBState homeFYBState, List<? extends TripFolder> list, PriceInsightItem priceInsightItem, List<? extends PriceInsightLivePriceItem> list2, CouponCardItem couponCardItem, HomeContinueUserStateModules homeContinueUserStateModules, MojoCollection mojoCollection, MerchandisingCampaign merchandisingCampaign, List<? extends MerchandisingCampaign> list3, DestinationDiscoveryModules destinationDiscoveryModules, ReferralCollectionState referralCollectionState, OneKeyLoyaltyBannerItem oneKeyLoyaltyBannerItem, InlineNotificationQuery.Data data, WarmStartNameItem warmStartNameItem, UpcomingSavedTripsAndReviewCollection upcomingSavedTripsAndReviewCollection, StorefrontItem storefrontItem, LocationInfoItem locationInfoItem, HomeCollectionsAndRecommendations homeCollectionsAndRecommendations, Object obj) {
        return invoke(bool.booleanValue(), homeFYBState, (List<TripFolder>) list, priceInsightItem, (List<PriceInsightLivePriceItem>) list2, couponCardItem, homeContinueUserStateModules, mojoCollection, merchandisingCampaign, (List<MerchandisingCampaign>) list3, destinationDiscoveryModules, referralCollectionState, oneKeyLoyaltyBannerItem, data, warmStartNameItem, upcomingSavedTripsAndReviewCollection, storefrontItem, locationInfoItem, homeCollectionsAndRecommendations, obj);
    }

    public final List<StorefrontItem> invoke(boolean z14, HomeFYBState p14, List<TripFolder> p24, PriceInsightItem priceInsightItem, List<PriceInsightLivePriceItem> list, CouponCardItem couponCardItem, HomeContinueUserStateModules homeContinueUserStateModules, MojoCollection mojoCollection, MerchandisingCampaign merchandisingCampaign, List<MerchandisingCampaign> p94, DestinationDiscoveryModules destinationDiscoveryModules, ReferralCollectionState referralCollectionState, OneKeyLoyaltyBannerItem oneKeyLoyaltyBannerItem, InlineNotificationQuery.Data data, WarmStartNameItem warmStartNameItem, UpcomingSavedTripsAndReviewCollection upcomingSavedTripsAndReviewCollection, StorefrontItem storefrontItem, LocationInfoItem locationInfoItem, HomeCollectionsAndRecommendations homeCollectionsAndRecommendations, Object p19) {
        Intrinsics.checkNotNullParameter(p14, "p1");
        Intrinsics.checkNotNullParameter(p24, "p2");
        Intrinsics.checkNotNullParameter(p94, "p9");
        Intrinsics.checkNotNullParameter(p19, "p19");
        return ((FnFStoreFrontItemFactory) this.receiver).fnfStoreFrontItems(z14, p14, p24, priceInsightItem, list, couponCardItem, homeContinueUserStateModules, mojoCollection, merchandisingCampaign, p94, destinationDiscoveryModules, referralCollectionState, oneKeyLoyaltyBannerItem, data, warmStartNameItem, upcomingSavedTripsAndReviewCollection, storefrontItem, locationInfoItem, homeCollectionsAndRecommendations, p19);
    }
}
