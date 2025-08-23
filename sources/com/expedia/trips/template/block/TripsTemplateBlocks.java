package com.expedia.trips.template.block;

import com.expedia.trips.template.block.catalog.BabyQuipRecommendationsBlock;
import com.expedia.trips.template.block.catalog.LegacyNonTemplateTripDetailsBlock;
import com.expedia.trips.template.block.catalog.LegacyTripItemDetailsSegmentsBlock;
import com.expedia.trips.template.block.catalog.LegacyTripListSegmentsBlock;
import com.expedia.trips.template.block.catalog.LegacyTripOverviewSegmentsBlock;
import com.expedia.trips.template.block.catalog.LegacyTripsFabBlock;
import com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock;
import com.expedia.trips.template.block.catalog.ManageExternalItemsBlock;
import com.expedia.trips.template.block.catalog.RequestToJoinTripBlock;
import com.expedia.trips.template.block.catalog.TripAcceptRequestToJoinBlock;
import com.expedia.trips.template.block.catalog.TripActionGroupBlock;
import com.expedia.trips.template.block.catalog.TripAssistGoalBlock;
import com.expedia.trips.template.block.catalog.TripAttachSavingsCollapsibleBannerBlock;
import com.expedia.trips.template.block.catalog.TripBookingConfirmationSheetBlock;
import com.expedia.trips.template.block.catalog.TripCollaborationEntryPointBlock;
import com.expedia.trips.template.block.catalog.TripDestinationGuideBlock;
import com.expedia.trips.template.block.catalog.TripEducationCardBlock;
import com.expedia.trips.template.block.catalog.TripFloatingMapButtonBlock;
import com.expedia.trips.template.block.catalog.TripHotMipBlock;
import com.expedia.trips.template.block.catalog.TripInsightsCardBlock;
import com.expedia.trips.template.block.catalog.TripItemBookingSummaryBlock;
import com.expedia.trips.template.block.catalog.TripItemCancellationPolicyBlock;
import com.expedia.trips.template.block.catalog.TripItemContextualCardBlock;
import com.expedia.trips.template.block.catalog.TripItemCustomerSupportBlock;
import com.expedia.trips.template.block.catalog.TripItemsBlock;
import com.expedia.trips.template.block.catalog.TripItineraryBlock;
import com.expedia.trips.template.block.catalog.TripListBlock;
import com.expedia.trips.template.block.catalog.TripListTabsBlock;
import com.expedia.trips.template.block.catalog.TripManageParticipantsBlock;
import com.expedia.trips.template.block.catalog.TripNotAuthorizedBlock;
import com.expedia.trips.template.block.catalog.TripOverviewInsureTechBlock;
import com.expedia.trips.template.block.catalog.TripOverviewTabsBlock;
import com.expedia.trips.template.block.catalog.TripOverviewTabsContainerBlock;
import com.expedia.trips.template.block.catalog.TripPageHeaderTitleBlock;
import com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock;
import com.expedia.trips.template.block.catalog.TripPersonalizedModuleListBlock;
import com.expedia.trips.template.block.catalog.TripPricingAndRewardsBlock;
import com.expedia.trips.template.block.catalog.TripRideShareFooterComponentBlock;
import com.expedia.trips.template.block.catalog.TripShareBannerBlock;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.expedia.trips.template.block.catalog.TripsCustomerNotificationBlock;
import com.expedia.trips.template.block.catalog.TripsInviteLandingViewBlock;
import com.expedia.trips.template.block.catalog.VoiceOfTheCustomerBlock;
import com.expedia.trips.template.block.catalog.layout.TripFloatingSectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripHorizontalSectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripPinnedSectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock;
import com.expedia.trips.template.block.catalog.layout.TripVerticalScrollableSectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripVerticalSectionBlock;
import com.expedia.trips.template.block.catalog.layout.TripsDefaultSectionBlock;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlocks.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/trips/template/block/TripsTemplateBlocks;", "", "<init>", "()V", "blockMap", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "getBlockMap", "()Ljava/util/Map;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsTemplateBlocks {

    @NotNull
    public static final TripsTemplateBlocks INSTANCE = new TripsTemplateBlocks();

    @NotNull
    private static final Map<TripsTemplateBlockType, TripsTemplateBlock> blockMap = C41077t.m123594n(TuplesKt.m122991a(TripsTemplateBlockType.TRIP_OVERLAY_SECTION_BLOCK, TripOverlaySectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_FLOATING_SECTION_BLOCK, TripFloatingSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_VERTICAL_SCROLLABLE_SECTION, TripVerticalScrollableSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_VERTICAL_SECTION_BLOCK, TripVerticalSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_HORIZONTAL_SECTION_BLOCK, TripHorizontalSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_PINNED_SECTION_BLOCK, TripPinnedSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_SINGLE_COLUMN_LAYOUT_BLOCK, TripSingleColumnLayoutBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_DEFAULT_SECTION_BLOCK, TripsDefaultSectionBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_NOT_AUTHORIZED_BLOCK, TripNotAuthorizedBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_CUSTOMER_NOTIFICATION_BLOCK, TripsCustomerNotificationBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIPS_PAGE_HEADER_TOOLBAR_BLOCK, TripPageHeaderToolbarBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIPS_PAGE_HEADER_TITLE_BLOCK, TripPageHeaderTitleBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.VOICE_OF_THE_CUSTOMER, VoiceOfTheCustomerBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.REQUEST_TO_JOIN_TRIP_BLOCK, RequestToJoinTripBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ACTION_GROUP_BLOCK, TripActionGroupBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.LEGACY_TRIP_OVERVIEW_SEGMENTS_BLOCK, LegacyTripOverviewSegmentsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.LEGACY_TRIP_ITEM_DETAILS_SEGMENT_BLOCK, LegacyTripItemDetailsSegmentsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.LEGACY_TRIP_LIST_SEGMENTS_BLOCK, LegacyTripListSegmentsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.LEGACY_TRIP_NAV_BAR, LegacyTripsNavBarBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.LEGACY_TRIP_FLOATING_ACTION_BUTTON_BLOCK, LegacyTripsFabBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_MANAGE_PARTICIPANTS_BLOCK, TripManageParticipantsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_OVERVIEW_TABS_BLOCK, TripOverviewTabsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_OVERVIEW_TABS_CONTAINER_BLOCK, TripOverviewTabsContainerBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEMS_BLOCK, TripItemsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_HOT_MIP_BLOCK, TripHotMipBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ATTACH_SAVINGS_COLLAPSIBLE_BANNER, TripAttachSavingsCollapsibleBannerBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_PERSONALIZED_MODULE_LIST, TripPersonalizedModuleListBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_COLLABORATION_ENTRYPOINT_BLOCK, TripCollaborationEntryPointBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.MANAGE_EXTERNAL_ITEMS_BLOCK, ManageExternalItemsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_DESTINATION_GUIDE_BLOCK, TripDestinationGuideBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_FLOATING_MAP_BUTTON_BLOCK, TripFloatingMapButtonBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_OVERVIEW_ITINERARY_BUILDER_BLOCK, TripItineraryBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_TAKE_OVER_BOTTOM_SHEET_BLOCK, TripTakeOverBottomSheetBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ACCEPT_REQUEST_TO_JOIN_BLOCK, TripAcceptRequestToJoinBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_SHARE_BANNER_BLOCK, TripShareBannerBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_INSIGHTS_CARD_BLOCK, TripInsightsCardBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_BABYQUIP_RECOMMENDATIONS_BLOCK, BabyQuipRecommendationsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_OVERVIEW_INSURE_TECH_BLOCK, TripOverviewInsureTechBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_INVITE_LANDING_BLOCK, TripsInviteLandingViewBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_CONTEXTUAL_CARD_BLOCK, TripItemContextualCardBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_CUSTOMER_SUPPORT_BLOCK, TripItemCustomerSupportBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_BOOKING_SUMMARY_BLOCK, TripItemBookingSummaryBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_DETAILS_NON_TEMPLATE_BLOCK, LegacyNonTemplateTripDetailsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_BOOKING_CONFIRMATION_SHEET, TripBookingConfirmationSheetBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_CANCELLATION_POLICY_BLOCK, TripItemCancellationPolicyBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_PRICING_AND_REWARDS_BLOCK, TripPricingAndRewardsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ASSIST_GOAL_BLOCK, TripAssistGoalBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_LIST_BLOCK, TripListBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_LIST_TABS_BLOCK, TripListTabsBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_EDUCATION_CARD_BLOCK, TripEducationCardBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_RIDE_SHARE_OFFERS_BLOCK, TripRideShareOfferComponentBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_RIDE_SHARE_FOOTER_BLOCK, TripRideShareFooterComponentBlock.INSTANCE), TuplesKt.m122991a(TripsTemplateBlockType.TRIP_ITEM_RIDE_SHARE_SUMMARY_BLOCK, TripRideShareSummaryComponentBlock.INSTANCE));
    public static final int $stable = 8;

    private TripsTemplateBlocks() {
    }

    @NotNull
    public final Map<TripsTemplateBlockType, TripsTemplateBlock> getBlockMap() {
        return blockMap;
    }
}
