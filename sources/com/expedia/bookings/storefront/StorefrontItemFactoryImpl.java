package com.expedia.bookings.storefront;

import bg.InlineNotification;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.androidcommon.template.block.BlockInfoFactory;
import com.expedia.bookings.androidcommon.uilistitem.CreditCardPlacementItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.customer.TravelAdvisorBannerItemFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.data.template.BlockType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.engagement.EgMagazineItemFactory;
import com.expedia.bookings.engagement.TravelShopFactory;
import com.expedia.bookings.engagement.home.SweepstakesItemFactory;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.bookings.launch.CollectionsCarouselItemFactory;
import com.expedia.bookings.launch.HomeCollectionsAndRecommendations;
import com.expedia.bookings.launch.HomeContinueUserStateModules;
import com.expedia.bookings.launch.MojoCollection;
import com.expedia.bookings.launch.OneDLSupportedFeature;
import com.expedia.bookings.launch.OneKeyEnabledSource;
import com.expedia.bookings.launch.homeUtils.LogUtil;
import com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactory;
import com.expedia.bookings.launch.reviewcollection.RecentTripsReviewCollectionItemFactory;
import com.expedia.bookings.launch.template.TemplateID;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expedia.bookings.launch.template.TemplateState;
import com.expedia.bookings.launch.trip.SavedUpComingTripsItemFactory;
import com.expedia.bookings.launch.valueprop.ValuePropCarouselItemFactory;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactory;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory;
import com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactory;
import com.expedia.bookings.storefront.merch.MerchSectionFactory;
import com.expedia.bookings.storefront.mojo.MojoPlacement;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactory;
import com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactory;
import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactory;
import com.expedia.bookings.storefront.searchentry.GlobalNavHeaderWithFocusedSearchEntryFactory;
import com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactory;
import com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactory;
import com.expedia.bookings.storefront.uniquestays.UniqueStaysCarouselItemFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.vac.AIAgentItemFactory;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fo.DiscoveryRecentActivityModuleQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p326iw.OffersRecommendationsModuleQuery;
import uz2.AbstractC76863d;

/* compiled from: StorefrontItemFactory.kt */
@Metadata(m122959d1 = {"\u0000º\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001BÑ\u0002\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJo\u0010c\u001a\u00020b2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020V2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y28\u0010a\u001a4\u0012\u0013\u0012\u00110]¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(`\u0012\u0013\u0012\u00110V¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(X\u0012\u0006\u0012\u0004\u0018\u00010Z0\\2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bc\u0010dJ\u001d\u0010e\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0004\be\u0010fJ7\u0010j\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\b\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010i\u001a\u00020V2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bj\u0010kJ\u001d\u0010l\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0004\bl\u0010fJC\u0010q\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010m\u001a\u00020V2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020o0nH\u0002¢\u0006\u0004\bq\u0010rJ\u001f\u0010t\u001a\u00020V2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010s\u001a\u00020VH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020VH\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020VH\u0002¢\u0006\u0004\bx\u0010wJ\u000f\u0010y\u001a\u00020VH\u0002¢\u0006\u0004\by\u0010wJ\u001d\u0010z\u001a\u00020V2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0004\bz\u0010{Jl\u0010\u0082\u0001\u001a4\u0012\u0013\u0012\u00110]¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(`\u0012\u0013\u0012\u00110V¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(X\u0012\u0006\u0012\u0004\u0018\u00010Z0\\2\u0006\u0010}\u001a\u00020|2\b\u0010h\u001a\u0004\u0018\u00010g2\b\u0010\u007f\u001a\u0004\u0018\u00010~2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JD\u0010\u0086\u0001\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010W\u001a\u00020V2\u0006\u0010s\u001a\u00020V2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J,\u0010\u008b\u0001\u001a\u0004\u0018\u00010Z2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001JP\u0010\u0091\u0001\u001a\u00020b2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0007\u0010\u008f\u0001\u001a\u00020V2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010h\u001a\u0004\u0018\u00010g2\u0007\u0010\u0090\u0001\u001a\u00020VH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J:\u0010\u0095\u0001\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020\u00122\u0010\u0010\u0094\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0093\u0001\u0018\u00010n2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001f\u0010\u0097\u0001\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0005\b\u0097\u0001\u0010fJ2\u0010\u0098\u0001\u001a\u00020b2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\b\u0010i\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001f\u0010\u009a\u0001\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0005\b\u009a\u0001\u0010fJ\u001f\u0010\u009b\u0001\u001a\u00020b2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002¢\u0006\u0005\b\u009b\u0001\u0010fJ\u0011\u0010\u009c\u0001\u001a\u00020VH\u0002¢\u0006\u0005\b\u009c\u0001\u0010wJ\u0086\u0002\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020Z0n2\u0006\u0010s\u001a\u00020V2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\f\u0010p\u001a\b\u0012\u0004\u0012\u00020o0n2\n\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0010\u0010¢\u0001\u001a\u000b\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010n2\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\b\u0010\u007f\u001a\u0004\u0018\u00010~2\b\u0010h\u001a\u0004\u0018\u00010g2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010n2\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00012\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\n\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00012\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00012\t\u0010°\u0001\u001a\u0004\u0018\u00010Z2\n\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\u0007\u0010}\u001a\u00030³\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¶\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010·\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¸\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010¹\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010º\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010»\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010¼\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010½\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010¾\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010¿\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010À\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010Á\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010Â\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Ã\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Ä\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Å\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010Æ\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010Ç\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010È\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010É\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Ê\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010Ë\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010Ì\u0001R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010Í\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010Î\u0001R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010Ï\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010Ð\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010Ñ\u0001R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010Ò\u0001R\u0015\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010Ó\u0001R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010Ô\u0001R\u0015\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010Õ\u0001R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010Ö\u0001R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010×\u0001R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010Ø\u0001R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010Ù\u0001R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010Ú\u0001R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010Û\u0001R\u0015\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010Ü\u0001R\u0015\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010Ý\u0001R\u0015\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010Þ\u0001¨\u0006ß\u0001"}, m122960d2 = {"Lcom/expedia/bookings/storefront/StorefrontItemFactoryImpl;", "Lcom/expedia/bookings/storefront/StorefrontItemFactory;", "Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "signInPromptItemFactory", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "globalNavHeaderFactory", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "merchItemFactory", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "marqueeItemFactory", "Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;", "valuePropCarouselItemFactory", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "bookedTripFilter", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "airAttachCardFactory", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "launchListLogic", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "referFriendSectionFactory", "Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "merchSectionFactory", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "priceInsightItemFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlTestEvaluator", "Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;", "rewardItemFactory", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "oneIdentityFactory", "Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;", "savedUpcomingTripsItemFactory", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "propertyTypesCarouselItemFactory", "Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "recentTripsReviewCollectionItemFactory", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "aiAgentItemFactory", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "engagementBucketingUtil", "Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;", "sweepstakesItemFactory", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;", "globalNavHeaderWithFocusedSearchEntryFactory", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "productSelectorItemFactory", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "collectionsCarouselItemFactory", "Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;", "uniqueStaysCarouselItemFactory", "Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;", "travelAdvisorBanner", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "isOneKeyEnabledSource", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "travelShopFactory", "Lcom/expedia/bookings/engagement/EgMagazineItemFactory;", "egMagazineItemFactory", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "abandonedCheckoutItemFactory", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "packagesCollectionCarouselItemFactory", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "flightsCollectionCarouselItemFactory", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "destinationRecommendationItemFactory", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "categoricalRecommendationsItemFactory", "Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;", "blockInfoFactory", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "collectionsBucketingHelper", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/launch/homeUtils/LogUtil;", "logUtil", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "settingUtils", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "mojoFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/launch/widget/LaunchListLogic;Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;Lcom/expedia/bookings/vac/AIAgentItemFactory;Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;Lcom/expedia/bookings/launch/OneKeyEnabledSource;Lcom/expedia/bookings/engagement/TravelShopFactory;Lcom/expedia/bookings/engagement/EgMagazineItemFactory;Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/launch/homeUtils/LogUtil;Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;)V", "", "isUpperPosition", "isWarmStart", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "res", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "getTemplateItem", "", "addDealsCollection", "(ZZLjava/util/List;Lkotlin/jvm/functions/Function2;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "addLTOCollectionHCOM", "(Ljava/util/List;)V", "Lcom/expedia/bookings/launch/MojoCollection;", "mojoCollection", "isNewPosition", "addNextUpcomingTripMojo", "(Ljava/util/List;Lcom/expedia/bookings/launch/MojoCollection;ZLcom/expedia/bookings/tnl/TnLEvaluator;)V", "addValueProps", "hasCurrentOrFutureTrip", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolders", "addLegacyAirAttach", "(Ljava/util/List;ZLcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Ljava/util/List;)V", "isSignedIn", "shouldShowManagedBanner", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Z)Z", "shouldForceShowManagedBanner", "()Z", "shouldShowPartnerGallery", "isOneKeyExperimentsOn", "checkHasSearchesOrTrips", "(Ljava/util/List;)Z", "Lcom/expedia/bookings/launch/template/TemplateState;", "templateState", "Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "homeContinueUserStateModules", "Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;", "homeCollectionsAndRecommendations", "buildGetTemplateItem", "(Lcom/expedia/bookings/launch/template/TemplateState;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;)Lkotlin/jvm/functions/Function2;", "Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;", "oneKeyLoyaltyBannerItem", "addOneKeyLoyaltyBanner", "(Ljava/util/List;ZZLcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "getCollectionCarouselItem", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "merchHero", "featureEnabled", "summerLTOBump", "merchMegaHeroBanner", "(Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;ZLjava/util/List;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/launch/MojoCollection;Z)V", "Lbg/a$j;", "referralSurfaceConfig", "shouldShowRAFTileAtBottomUsingSurface", "(Lcom/expedia/bookings/launch/widget/LaunchListLogic;Ljava/util/List;Ljava/util/List;)V", "addMojoValidatorPreview", "addCreditCardPlacementItem", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Ljava/util/List;Ljava/lang/Boolean;)V", "addRomieBanner", "addAiAgentBanner", "isAIAgentOn", "Lcom/expedia/bookings/launch/HomeFYBState;", "homeFYBV2State", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "priceInsight", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "priceInsightLivePrices", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "couponCard", "merchCampaigns", "Lcom/expedia/bookings/launch/DestinationDiscoveryModules;", "destinationDiscoveryState", "Lcom/expedia/bookings/launch/ReferralCollectionState;", "referralCollectionState", "Lzf/a$b;", "inlineNotificationData", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "upcomingSavedTripsAndReviewCollections", "storiesCard", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "locationInfoItem", "", "storefrontItems", "(ZLcom/expedia/bookings/launch/HomeFYBState;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;Ljava/util/List;Lcom/expedia/bookings/launch/DestinationDiscoveryModules;Lcom/expedia/bookings/launch/ReferralCollectionState;Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;Lzf/a$b;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;Ljava/lang/Object;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;", "Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "Lcom/expedia/bookings/engagement/EgMagazineItemFactory;", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "Lcom/expedia/bookings/androidcommon/template/block/BlockInfoFactory;", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/launch/homeUtils/LogUtil;", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StorefrontItemFactoryImpl implements StorefrontItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final AbandonedCheckoutItemFactory abandonedCheckoutItemFactory;

    @NotNull
    private final AIAgentItemFactory aiAgentItemFactory;

    @NotNull
    private final AirAttachCardFactory airAttachCardFactory;

    @NotNull
    private final BlockInfoFactory blockInfoFactory;

    @NotNull
    private final BookedTripFilter bookedTripFilter;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CategoricalRecommendationsItemFactory categoricalRecommendationsItemFactory;

    @NotNull
    private final CollectionsBucketingHelper collectionsBucketingHelper;

    @NotNull
    private final CollectionsCarouselItemFactory collectionsCarouselItemFactory;

    @NotNull
    private final DestinationRecommendationItemFactory destinationRecommendationItemFactory;

    @NotNull
    private final EgMagazineItemFactory egMagazineItemFactory;

    @NotNull
    private final EngagementBucketingUtil engagementBucketingUtil;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory;

    @NotNull
    private final GlobalNavHeaderFactory globalNavHeaderFactory;

    @NotNull
    private final GlobalNavHeaderWithFocusedSearchEntryFactory globalNavHeaderWithFocusedSearchEntryFactory;

    @NotNull
    private final OneKeyEnabledSource isOneKeyEnabledSource;

    @NotNull
    private final LaunchListLogic launchListLogic;

    @NotNull
    private final LogUtil logUtil;

    @NotNull
    private final MarqueeItemFactory marqueeItemFactory;

    @NotNull
    private final MerchItemFactory merchItemFactory;

    @NotNull
    private final MerchSectionFactory merchSectionFactory;

    @NotNull
    private final SDUIMojoDataFactory mojoFactory;

    @NotNull
    private final OneIdentityItemFactory oneIdentityFactory;

    @NotNull
    private final PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory;

    @NotNull
    private final PriceInsightItemFactory priceInsightItemFactory;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final ProductSelectorItemFactory productSelectorItemFactory;

    @NotNull
    private final PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory;

    @NotNull
    private final RecentTripsReviewCollectionItemFactory recentTripsReviewCollectionItemFactory;

    @NotNull
    private final ReferFriendSectionFactory referFriendSectionFactory;

    @NotNull
    private final LaunchRewardsDataItemFactory rewardItemFactory;

    @NotNull
    private final SavedUpComingTripsItemFactory savedUpcomingTripsItemFactory;

    @NotNull
    private final SettingUtilsWrapper settingUtils;

    @NotNull
    private final SignInPromptItemFactory signInPromptItemFactory;

    @NotNull
    private final SweepstakesItemFactory sweepstakesItemFactory;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    @NotNull
    private final TravelAdvisorBannerItemFactory travelAdvisorBanner;

    @NotNull
    private final TravelShopFactory travelShopFactory;

    @NotNull
    private final UniqueStaysCarouselItemFactory uniqueStaysCarouselItemFactory;

    @NotNull
    private final ValuePropCarouselItemFactory valuePropCarouselItemFactory;

    /* compiled from: StorefrontItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BlockType.values().length];
            try {
                iArr[BlockType.ABANDONED_CHECKOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlockType.AI_AGENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlockType.AIR_ATTACH_LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlockType.AIR_PRICE_ALERT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlockType.ALTERNATE_PROPERTIES_RECOMMENDATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlockType.CATEGORICAL_RECOMMENDATIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlockType.COUPON_CREDITS_CARD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlockType.CREDIT_CARD_PLACEMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlockType.DEALS_COLLECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlockType.DESTINATION_RECOMMENDATIONS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlockType.EG_MAGAZINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlockType.FLIGHTS_COLLECTION_CAROUSEL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlockType.GLOBAL_NAVIGATION_HEADER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlockType.GLOBAL_NAVIGATION_WITH_FOCUSED_SEARCH_ENTRY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlockType.HOTEL_OF_THE_YEAR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlockType.INSURANCE_PRODUCT_COLLECTION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlockType.JOIN_LOYALTY_REWARDS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlockType.LIMITED_TIME_OFFERS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlockType.LX_ACTIVITY_RECOMMENDATION.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlockType.MANAGED_BANNER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlockType.MARQUEE_CARD.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlockType.MERCH_HERO_MOJO.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlockType.MERCH_TILES_MOJO.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlockType.MESO_VIDEO_AD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlockType.MOJO_RECENT_SEARCHES.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlockType.MOJO_SAVE_TRIPS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlockType.MOJO_SLIM_CARD_MESSAGING.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlockType.AEROFOIL_MERCH_HERO.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlockType.MOJO_YOUR_NEXT_UPCOMING.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[BlockType.ONE_KEY_LOYALTY_BANNER.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[BlockType.ONE_IDENTITY_ANNOUNCEMENT_BANNER.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[BlockType.PACKAGES_COLLECTION.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[BlockType.PROPERTY_TYPES.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[BlockType.RECENT_CAROUSEL_SEARCHES.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[BlockType.RECENTLY_VIEWED_PROPERTIES.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[BlockType.REFER_A_FRIEND.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[BlockType.TRIPS_REVIEW_CAROUSEL.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[BlockType.MOJO_SNOW_FLAKE.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[BlockType.SEARCH_ENTRY.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[BlockType.SIGN_IN_CARD.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[BlockType.SPONSORED_CONTENT_PARTNER_GALLERY.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[BlockType.SPONSORED_CONTENT_MULTI_LISTING_AD.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[BlockType.STORIES_CAROUSEL.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[BlockType.SWEEPSTAKES_BANNER.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[BlockType.TRAVEL_ADVISOR_BANNER.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[BlockType.TRAVEL_GUIDE.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[BlockType.TRAVEL_SHOPS.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[BlockType.UNIQUE_STAYS.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[BlockType.SIGN_IN.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TemplateID.values().length];
            try {
                iArr2[TemplateID.BOOKED_SAVED_TRIPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr2[TemplateID.RECENT_SEARCHES.ordinal()] = 2;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr2[TemplateID.RECENTLY_VIEWED_PROPERTIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr2[TemplateID.ALTERNATE_PROPERTY_RECOMMENDATIONS.ordinal()] = 4;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr2[TemplateID.DESTINATION_RECOMMENDATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr2[TemplateID.DEALS_COLLECTIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr2[TemplateID.PROPERTY_THEMES.ordinal()] = 7;
            } catch (NoSuchFieldError unused56) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public StorefrontItemFactoryImpl(@NotNull SignInPromptItemFactory signInPromptItemFactory, @NotNull GlobalNavHeaderFactory globalNavHeaderFactory, @NotNull MerchItemFactory merchItemFactory, @NotNull MarqueeItemFactory marqueeItemFactory, @NotNull ValuePropCarouselItemFactory valuePropCarouselItemFactory, @NotNull BookedTripFilter bookedTripFilter, @NotNull AirAttachCardFactory airAttachCardFactory, @NotNull FeatureSource featureSource, @NotNull LaunchListLogic launchListLogic, @NotNull ReferFriendSectionFactory referFriendSectionFactory, @NotNull MerchSectionFactory merchSectionFactory, @NotNull PriceInsightItemFactory priceInsightItemFactory, @NotNull TnLEvaluator tnlTestEvaluator, @NotNull LaunchRewardsDataItemFactory rewardItemFactory, @NotNull OneIdentityItemFactory oneIdentityFactory, @NotNull SavedUpComingTripsItemFactory savedUpcomingTripsItemFactory, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory, @NotNull RecentTripsReviewCollectionItemFactory recentTripsReviewCollectionItemFactory, @NotNull AIAgentItemFactory aiAgentItemFactory, @NotNull EngagementBucketingUtil engagementBucketingUtil, @NotNull SweepstakesItemFactory sweepstakesItemFactory, @NotNull GlobalNavHeaderWithFocusedSearchEntryFactory globalNavHeaderWithFocusedSearchEntryFactory, @NotNull ProductSelectorItemFactory productSelectorItemFactory, @NotNull CollectionsCarouselItemFactory collectionsCarouselItemFactory, @NotNull UniqueStaysCarouselItemFactory uniqueStaysCarouselItemFactory, @NotNull TravelAdvisorBannerItemFactory travelAdvisorBanner, @NotNull OneKeyEnabledSource isOneKeyEnabledSource, @NotNull TravelShopFactory travelShopFactory, @NotNull EgMagazineItemFactory egMagazineItemFactory, @NotNull AbandonedCheckoutItemFactory abandonedCheckoutItemFactory, @NotNull PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory, @NotNull FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, @NotNull DestinationRecommendationItemFactory destinationRecommendationItemFactory, @NotNull CategoricalRecommendationsItemFactory categoricalRecommendationsItemFactory, @NotNull BlockInfoFactory blockInfoFactory, @NotNull CollectionsBucketingHelper collectionsBucketingHelper, @NotNull BuildConfigProvider buildConfigProvider, @NotNull LogUtil logUtil, @NotNull SettingUtilsWrapper settingUtils, @NotNull SDUIMojoDataFactory mojoFactory) {
        Intrinsics.checkNotNullParameter(signInPromptItemFactory, "signInPromptItemFactory");
        Intrinsics.checkNotNullParameter(globalNavHeaderFactory, "globalNavHeaderFactory");
        Intrinsics.checkNotNullParameter(merchItemFactory, "merchItemFactory");
        Intrinsics.checkNotNullParameter(marqueeItemFactory, "marqueeItemFactory");
        Intrinsics.checkNotNullParameter(valuePropCarouselItemFactory, "valuePropCarouselItemFactory");
        Intrinsics.checkNotNullParameter(bookedTripFilter, "bookedTripFilter");
        Intrinsics.checkNotNullParameter(airAttachCardFactory, "airAttachCardFactory");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(launchListLogic, "launchListLogic");
        Intrinsics.checkNotNullParameter(referFriendSectionFactory, "referFriendSectionFactory");
        Intrinsics.checkNotNullParameter(merchSectionFactory, "merchSectionFactory");
        Intrinsics.checkNotNullParameter(priceInsightItemFactory, "priceInsightItemFactory");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        Intrinsics.checkNotNullParameter(rewardItemFactory, "rewardItemFactory");
        Intrinsics.checkNotNullParameter(oneIdentityFactory, "oneIdentityFactory");
        Intrinsics.checkNotNullParameter(savedUpcomingTripsItemFactory, "savedUpcomingTripsItemFactory");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(propertyTypesCarouselItemFactory, "propertyTypesCarouselItemFactory");
        Intrinsics.checkNotNullParameter(recentTripsReviewCollectionItemFactory, "recentTripsReviewCollectionItemFactory");
        Intrinsics.checkNotNullParameter(aiAgentItemFactory, "aiAgentItemFactory");
        Intrinsics.checkNotNullParameter(engagementBucketingUtil, "engagementBucketingUtil");
        Intrinsics.checkNotNullParameter(sweepstakesItemFactory, "sweepstakesItemFactory");
        Intrinsics.checkNotNullParameter(globalNavHeaderWithFocusedSearchEntryFactory, "globalNavHeaderWithFocusedSearchEntryFactory");
        Intrinsics.checkNotNullParameter(productSelectorItemFactory, "productSelectorItemFactory");
        Intrinsics.checkNotNullParameter(collectionsCarouselItemFactory, "collectionsCarouselItemFactory");
        Intrinsics.checkNotNullParameter(uniqueStaysCarouselItemFactory, "uniqueStaysCarouselItemFactory");
        Intrinsics.checkNotNullParameter(travelAdvisorBanner, "travelAdvisorBanner");
        Intrinsics.checkNotNullParameter(isOneKeyEnabledSource, "isOneKeyEnabledSource");
        Intrinsics.checkNotNullParameter(travelShopFactory, "travelShopFactory");
        Intrinsics.checkNotNullParameter(egMagazineItemFactory, "egMagazineItemFactory");
        Intrinsics.checkNotNullParameter(abandonedCheckoutItemFactory, "abandonedCheckoutItemFactory");
        Intrinsics.checkNotNullParameter(packagesCollectionCarouselItemFactory, "packagesCollectionCarouselItemFactory");
        Intrinsics.checkNotNullParameter(flightsCollectionCarouselItemFactory, "flightsCollectionCarouselItemFactory");
        Intrinsics.checkNotNullParameter(destinationRecommendationItemFactory, "destinationRecommendationItemFactory");
        Intrinsics.checkNotNullParameter(categoricalRecommendationsItemFactory, "categoricalRecommendationsItemFactory");
        Intrinsics.checkNotNullParameter(blockInfoFactory, "blockInfoFactory");
        Intrinsics.checkNotNullParameter(collectionsBucketingHelper, "collectionsBucketingHelper");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(logUtil, "logUtil");
        Intrinsics.checkNotNullParameter(settingUtils, "settingUtils");
        Intrinsics.checkNotNullParameter(mojoFactory, "mojoFactory");
        this.signInPromptItemFactory = signInPromptItemFactory;
        this.globalNavHeaderFactory = globalNavHeaderFactory;
        this.merchItemFactory = merchItemFactory;
        this.marqueeItemFactory = marqueeItemFactory;
        this.valuePropCarouselItemFactory = valuePropCarouselItemFactory;
        this.bookedTripFilter = bookedTripFilter;
        this.airAttachCardFactory = airAttachCardFactory;
        this.featureSource = featureSource;
        this.launchListLogic = launchListLogic;
        this.referFriendSectionFactory = referFriendSectionFactory;
        this.merchSectionFactory = merchSectionFactory;
        this.priceInsightItemFactory = priceInsightItemFactory;
        this.tnlTestEvaluator = tnlTestEvaluator;
        this.rewardItemFactory = rewardItemFactory;
        this.oneIdentityFactory = oneIdentityFactory;
        this.savedUpcomingTripsItemFactory = savedUpcomingTripsItemFactory;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.propertyTypesCarouselItemFactory = propertyTypesCarouselItemFactory;
        this.recentTripsReviewCollectionItemFactory = recentTripsReviewCollectionItemFactory;
        this.aiAgentItemFactory = aiAgentItemFactory;
        this.engagementBucketingUtil = engagementBucketingUtil;
        this.sweepstakesItemFactory = sweepstakesItemFactory;
        this.globalNavHeaderWithFocusedSearchEntryFactory = globalNavHeaderWithFocusedSearchEntryFactory;
        this.productSelectorItemFactory = productSelectorItemFactory;
        this.collectionsCarouselItemFactory = collectionsCarouselItemFactory;
        this.uniqueStaysCarouselItemFactory = uniqueStaysCarouselItemFactory;
        this.travelAdvisorBanner = travelAdvisorBanner;
        this.isOneKeyEnabledSource = isOneKeyEnabledSource;
        this.travelShopFactory = travelShopFactory;
        this.egMagazineItemFactory = egMagazineItemFactory;
        this.abandonedCheckoutItemFactory = abandonedCheckoutItemFactory;
        this.packagesCollectionCarouselItemFactory = packagesCollectionCarouselItemFactory;
        this.flightsCollectionCarouselItemFactory = flightsCollectionCarouselItemFactory;
        this.destinationRecommendationItemFactory = destinationRecommendationItemFactory;
        this.categoricalRecommendationsItemFactory = categoricalRecommendationsItemFactory;
        this.blockInfoFactory = blockInfoFactory;
        this.collectionsBucketingHelper = collectionsBucketingHelper;
        this.buildConfigProvider = buildConfigProvider;
        this.logUtil = logUtil;
        this.settingUtils = settingUtils;
        this.mojoFactory = mojoFactory;
    }

    private final void addAiAgentBanner(List<StorefrontItem> res) {
        CollectionsExtKt.addIfNonNull(res, this.aiAgentItemFactory.createAiAgentEntryItem());
    }

    private final void addCreditCardPlacementItem(TnLEvaluator tnlTestEvaluator, List<StorefrontItem> res, Boolean isNewPosition) {
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.HCOM_DAY1_OKCC_PLACEMENT, false, 2, null);
        if ((isNewPosition == null || ((zIsVariant$default && Intrinsics.m123810e(isNewPosition, Boolean.TRUE)) || (!zIsVariant$default && Intrinsics.m123810e(isNewPosition, Boolean.FALSE)))) && TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.ONE_KEY_CREDIT_CARD_ANDROID_SWITCH, false, 2, null)) {
            CollectionsExtKt.addIfNonNull(res, new CreditCardPlacementItem(null, 1, null));
        }
    }

    private final void addDealsCollection(boolean isUpperPosition, boolean isWarmStart, List<StorefrontItem> res, Function2<? super Integer, ? super Boolean, ? extends StorefrontItem> getTemplateItem, TnLEvaluator tnlTestEvaluator) {
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.HCOM_DAY1_MOVE_POSITION_UP_FOR_L_M_DEALS_COLLECTION, false, 2, null);
        if (tnlTestEvaluator.isVariant(TnLMVTValue.BEX_RECENT_SEARCH_CONTEXTUALISED_LODGING_DEALS_COLLECTION, true) && isWarmStart) {
            return;
        }
        if (!(zIsVariant$default && isUpperPosition) && (zIsVariant$default || isUpperPosition)) {
            return;
        }
        CollectionsExtKt.addIfNonNull(res, getTemplateItem.invoke(5, Boolean.valueOf(isWarmStart)));
    }

    private final void addLTOCollectionHCOM(List<StorefrontItem> res) {
        if (this.productFlavourFeatureConfig.isHcomBrand()) {
            CollectionsExtKt.addIfNonNull(res, CollectionsCarouselItemFactory.DefaultImpls.createOneDLCollectionsCarouselItem$default(this.collectionsCarouselItemFactory, OneDLSupportedFeature.BLACK_FRIDAY_LTO_HOME, false, false, 6, null));
        }
    }

    private final void addLegacyAirAttach(List<StorefrontItem> res, boolean hasCurrentOrFutureTrip, AirAttachCardFactory airAttachCardFactory, TnLEvaluator tnlTestEvaluator, List<TripFolder> tripFolders) {
        if (hasCurrentOrFutureTrip && TnLEvaluator.DefaultImpls.isControl$default(tnlTestEvaluator, TnLMVTValue.MOJO_ATTACH_LOB_ON_HOME, false, 2, null)) {
            CollectionsExtKt.addIfNonNull(res, airAttachCardFactory.airAttachCard(tripFolders));
        }
    }

    private final void addMojoValidatorPreview(List<StorefrontItem> res) {
        if (this.settingUtils.get("mojoValidator", "") == "" || !this.buildConfigProvider.getIsDebug()) {
            return;
        }
        SDUIMojoDataFactory sDUIMojoDataFactory = this.mojoFactory;
        String str = this.settingUtils.get("mojoValidator", "");
        Intrinsics.m123813h(str, "null cannot be cast to non-null type kotlin.String");
        CollectionsExtKt.addIfNonNull(res, new MojoItem(sDUIMojoDataFactory.createMojoData(str).getElement(), null, null, null, false, false, null, null, 238, null));
    }

    private final void addNextUpcomingTripMojo(List<StorefrontItem> res, MojoCollection mojoCollection, boolean isNewPosition, TnLEvaluator tnlTestEvaluator) {
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.HCOM_DAY1_SWAP_POSITION_OF_FYB_WITH_NEXT_UPCOMING_TRIP, false, 2, null);
        if (!(zIsVariant$default && isNewPosition) && (zIsVariant$default || isNewPosition)) {
            return;
        }
        CollectionsExtKt.addIfNonNull(res, mojoCollection != null ? mojoCollection.getMojoNextUpcomingAndTrips() : null);
    }

    private final void addOneKeyLoyaltyBanner(List<StorefrontItem> res, boolean isUpperPosition, boolean isSignedIn, OneKeyLoyaltyBannerItem oneKeyLoyaltyBannerItem, TnLEvaluator tnlTestEvaluator) {
        boolean z14 = false;
        if (TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.HCOM_DAY1_HIDE_ONE_KEY_SIGN_IN_BANNER, false, 2, null) && isSignedIn) {
            return;
        }
        if (this.productFlavourFeatureConfig.isExpediaBrand() && isSignedIn) {
            z14 = true;
        }
        if ((!isUpperPosition || z14) && (isUpperPosition || !z14)) {
            return;
        }
        CollectionsExtKt.addIfNonNull(res, oneKeyLoyaltyBannerItem);
    }

    private final void addRomieBanner(List<StorefrontItem> res) {
        if (this.tnlTestEvaluator.isVariant(TnLMVTValue.AI_AGENT_HOME_FAB_HCOM, true) || this.tnlTestEvaluator.isVariant(TnLMVTValue.AI_AGENT_HOME_FAB_EXPEDIA, true)) {
            return;
        }
        TnLEvaluator tnLEvaluator = this.tnlTestEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.ROMIE_PLACEMENT_BEX;
        if (tnLEvaluator.isVariantOne(tnLMVTValue, true)) {
            CollectionsExtKt.addIfNonNull(res, this.aiAgentItemFactory.createRomieEntryItem());
        }
        if (this.tnlTestEvaluator.isVariantTwo(tnLMVTValue, true)) {
            CollectionsExtKt.addIfNonNull(res, this.aiAgentItemFactory.createRomieEntryItem());
        }
    }

    private final void addValueProps(List<StorefrontItem> res) {
        if (this.tnlTestEvaluator.isControl(TnLMVTValue.MOJO_SLIM_BRAND_MESSAGING, true)) {
            CollectionsExtKt.addIfNonNull(res, this.valuePropCarouselItemFactory.createValuePropCarouselItem());
        }
    }

    private final Function2<Integer, Boolean, StorefrontItem> buildGetTemplateItem(final TemplateState templateState, final MojoCollection mojoCollection, final HomeContinueUserStateModules homeContinueUserStateModules, final HomeCollectionsAndRecommendations homeCollectionsAndRecommendations) {
        return new Function2() { // from class: com.expedia.bookings.storefront.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StorefrontItemFactoryImpl.buildGetTemplateItem$lambda$11(templateState, mojoCollection, homeContinueUserStateModules, homeCollectionsAndRecommendations, this, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StorefrontItem buildGetTemplateItem$lambda$11(TemplateState templateState, MojoCollection mojoCollection, HomeContinueUserStateModules homeContinueUserStateModules, HomeCollectionsAndRecommendations homeCollectionsAndRecommendations, StorefrontItemFactoryImpl storefrontItemFactoryImpl, int i14, boolean z14) {
        MojoItem mojoSavedTrips;
        RecentSearchCarouselItem recentSearchesCarousel;
        RecentlyViewedPropertiesV2Item recentlyViewedV2;
        PersonalizedOffersRecommendationItem personalizedOffersRecommendationItem;
        DestinationRecommendationItem destinationRecommendationItemCreateDestinationRecommendationItem;
        String payloadId = templateState.getPayloadId();
        TemplateID slot = templateState.getTemplateOrder().getSlot(i14, z14);
        switch (slot == null ? -1 : WhenMappings.$EnumSwitchMapping$1[slot.ordinal()]) {
            case 1:
                if (mojoCollection == null || (mojoSavedTrips = mojoCollection.getMojoSavedTrips()) == null) {
                    return null;
                }
                return MojoItem.copy$default(mojoSavedTrips, null, null, slot.getId(), payloadId, false, false, null, null, 243, null);
            case 2:
                if (homeContinueUserStateModules == null || (recentSearchesCarousel = homeContinueUserStateModules.getRecentSearchesCarousel()) == null) {
                    return null;
                }
                return RecentSearchCarouselItem.copy$default(recentSearchesCarousel, null, null, slot.getId(), payloadId, false, 19, null);
            case 3:
                if (homeContinueUserStateModules == null || (recentlyViewedV2 = homeContinueUserStateModules.getRecentlyViewedV2()) == null) {
                    return null;
                }
                return RecentlyViewedPropertiesV2Item.copy$default(recentlyViewedV2, null, slot.getId(), false, payloadId, null, null, false, 117, null);
            case 4:
                if (homeCollectionsAndRecommendations == null || (personalizedOffersRecommendationItem = homeCollectionsAndRecommendations.getPersonalizedOffersRecommendationItem()) == null) {
                    return null;
                }
                return PersonalizedOffersRecommendationItem.copy$default(personalizedOffersRecommendationItem, null, false, null, slot.getId(), payloadId, false, false, 103, null);
            case 5:
                if (storefrontItemFactoryImpl.productFlavourFeatureConfig.isVrBrand() || !storefrontItemFactoryImpl.destinationRecommendationItemFactory.getIsBrandRolledOut() || (destinationRecommendationItemCreateDestinationRecommendationItem = storefrontItemFactoryImpl.destinationRecommendationItemFactory.createDestinationRecommendationItem()) == null) {
                    return null;
                }
                return DestinationRecommendationItem.copy$default(destinationRecommendationItemCreateDestinationRecommendationItem, null, null, null, slot.getId(), null, false, 55, null);
            case 6:
                return storefrontItemFactoryImpl.getCollectionCarouselItem(slot.getId(), payloadId);
            case 7:
                return storefrontItemFactoryImpl.propertyTypesCarouselItemFactory.createPropertyTypesCarouselItem(slot.getId(), payloadId);
            default:
                return null;
        }
    }

    private final boolean checkHasSearchesOrTrips(List<StorefrontItem> res) {
        boolean z14 = false;
        for (StorefrontItem storefrontItem : res) {
            if (!(storefrontItem instanceof SavedUpcomingTripItem) && !(storefrontItem instanceof PriceInsightItem)) {
                if (storefrontItem instanceof MojoItem) {
                    MojoItem mojoItem = (MojoItem) storefrontItem;
                    if (mojoItem.getElement() == null || (!Intrinsics.m123810e(mojoItem.getId(), MojoPlacement.NEXT_UPCOMING_STACK_AND_TRIP_ATTACH.getValue()) && !Intrinsics.m123810e(mojoItem.getId(), MojoPlacement.SAVED_TRIPS.getValue()))) {
                    }
                } else if (storefrontItem instanceof RecentlyViewedPropertiesV2Item) {
                    RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item = (RecentlyViewedPropertiesV2Item) storefrontItem;
                    if (recentlyViewedPropertiesV2Item.getData() instanceof AbstractC76863d.Success) {
                        DiscoveryRecentActivityModuleQuery.Data dataMo240752a = recentlyViewedPropertiesV2Item.getData().mo240752a();
                        if ((dataMo240752a != null ? dataMo240752a.getRecentActivitiesModule() : null) != null) {
                        }
                    }
                } else if (storefrontItem instanceof RecentSearchCarouselItem) {
                    RecentSearchCarouselItem recentSearchCarouselItem = (RecentSearchCarouselItem) storefrontItem;
                    if (recentSearchCarouselItem.getData() == null || !(recentSearchCarouselItem.getData() instanceof SDUITripsRecentSearchesSuccess)) {
                    }
                } else if ((storefrontItem instanceof PersonalizedOffersRecommendationItem) && !this.productFlavourFeatureConfig.isVrBrand()) {
                    PersonalizedOffersRecommendationItem personalizedOffersRecommendationItem = (PersonalizedOffersRecommendationItem) storefrontItem;
                    if (personalizedOffersRecommendationItem.getResult() instanceof AbstractC76863d.Success) {
                        OffersRecommendationsModuleQuery.Data dataMo240752a2 = personalizedOffersRecommendationItem.getResult().mo240752a();
                        if ((dataMo240752a2 != null ? dataMo240752a2.getPersonalizedOffersRecommendation() : null) != null) {
                        }
                    }
                }
            }
            z14 = true;
        }
        return z14;
    }

    private final StorefrontItem getCollectionCarouselItem(String templateComponentId, String payloadId) {
        if (this.collectionsBucketingHelper.show1DLLastMinuteDeals()) {
            DiscoveryCollectionCarouselItem discoveryCollectionCarouselItemCreateOneDLCollectionsCarouselItem$default = CollectionsCarouselItemFactory.DefaultImpls.createOneDLCollectionsCarouselItem$default(this.collectionsCarouselItemFactory, OneDLSupportedFeature.LAST_MINUTE_WEEKEND_IN, false, false, 6, null);
            if (discoveryCollectionCarouselItemCreateOneDLCollectionsCarouselItem$default != null) {
                return DiscoveryCollectionCarouselItem.copy$default(discoveryCollectionCarouselItemCreateOneDLCollectionsCarouselItem$default, null, null, null, templateComponentId, payloadId, false, false, null, MFADialogViewModel.CHALLENGE, null);
            }
            return null;
        }
        DiscoveryCollectionCarouselItem discoveryCollectionCarouselItemCreateCollectionsCarouselItem = this.collectionsCarouselItemFactory.createCollectionsCarouselItem();
        if (discoveryCollectionCarouselItemCreateCollectionsCarouselItem != null) {
            return DiscoveryCollectionCarouselItem.copy$default(discoveryCollectionCarouselItemCreateCollectionsCarouselItem, null, null, null, templateComponentId, payloadId, false, false, null, MFADialogViewModel.CHALLENGE, null);
        }
        return null;
    }

    private final boolean isAIAgentOn() {
        TnLEvaluator tnLEvaluator = this.tnlTestEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.AI_AGENT_HOME_FAB_HCOM;
        if (!tnLEvaluator.isVariantOne(tnLMVTValue, true) && !this.tnlTestEvaluator.isVariantTwo(tnLMVTValue, true) && !this.tnlTestEvaluator.isVariantNth(tnLMVTValue, 3, true)) {
            TnLEvaluator tnLEvaluator2 = this.tnlTestEvaluator;
            TnLMVTValue tnLMVTValue2 = TnLMVTValue.AI_AGENT_HOME_FAB_EXPEDIA;
            if (!tnLEvaluator2.isVariantOne(tnLMVTValue2, true) && !this.tnlTestEvaluator.isVariantTwo(tnLMVTValue2, true) && !this.tnlTestEvaluator.isVariantNth(tnLMVTValue2, 3, true)) {
                return false;
            }
        }
        return true;
    }

    private final boolean isOneKeyExperimentsOn() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.ONE_KEY_ANONYMOUS_BEX_ANDROID, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, null);
    }

    private final void merchMegaHeroBanner(MerchandisingCampaign merchHero, boolean featureEnabled, List<StorefrontItem> res, TnLEvaluator tnlTestEvaluator, MojoCollection mojoCollection, boolean summerLTOBump) {
        if (summerLTOBump == tnlTestEvaluator.isVariant(TnLMVTValue.SUMMER_LTO_MERCH_HERO_UP, true)) {
            if (tnlTestEvaluator.isVariant(TnLMVTValue.AEROFOIL_HERO, true)) {
                CollectionsExtKt.addIfNonNull(res, mojoCollection != null ? mojoCollection.getAerofoilHero() : null);
                return;
            }
            if (tnlTestEvaluator.isVariant(TnLMVTValue.MOJO_MERCH_HERO, true) || !featureEnabled) {
                CollectionsExtKt.addIfNonNull(res, mojoCollection != null ? mojoCollection.getMojoMerchHero() : null);
            } else if (merchHero != null) {
                res.add(this.merchItemFactory.createMerchItem(merchHero, true, 0));
            }
        }
    }

    private final boolean shouldForceShowManagedBanner() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.FORCE_UNAUTH_ONEKEY_MANAGED_BANNER, false, 2, null);
    }

    private final boolean shouldShowManagedBanner(TnLEvaluator tnlTestEvaluator, boolean isSignedIn) {
        if (!isSignedIn) {
            if (isOneKeyExperimentsOn() && shouldForceShowManagedBanner()) {
                return true;
            }
            if (!isOneKeyExperimentsOn() && TnLEvaluator.DefaultImpls.isVariant$default(tnlTestEvaluator, TnLMVTValue.MANAGED_BANNER, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldShowPartnerGallery() {
        return !TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.VRBO_FEATURE_GATE, false, 2, null) || this.tnlTestEvaluator.isVariant(TnLMVTValue.MESO_PARTNER_GALLERY_ON_HOME, true);
    }

    private final void shouldShowRAFTileAtBottomUsingSurface(LaunchListLogic launchListLogic, List<InlineNotification.SubBody> referralSurfaceConfig, List<StorefrontItem> res) {
        if (launchListLogic.shouldShowFriendReferralCardUsingSurface()) {
            C41068k.m123544E(res, this.referFriendSectionFactory.createReferFriendItem(referralSurfaceConfig, res));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARN: Type inference failed for: r12v83 */
    /* JADX WARN: Type inference failed for: r12v84, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r12v85 */
    @Override // com.expedia.bookings.storefront.StorefrontItemFactory
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.expedia.bookings.androidcommon.uilistitem.StorefrontItem> storefrontItems(boolean r44, @org.jetbrains.annotations.NotNull com.expedia.bookings.launch.HomeFYBState r45, @org.jetbrains.annotations.NotNull java.util.List<com.expedia.bookings.itin.tripstore.data.TripFolder> r46, com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem r47, java.util.List<com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem> r48, com.expedia.bookings.androidcommon.uilistitem.CouponCardItem r49, com.expedia.bookings.launch.HomeContinueUserStateModules r50, com.expedia.bookings.launch.MojoCollection r51, com.expedia.bookings.merchandising.data.MerchandisingCampaign r52, @org.jetbrains.annotations.NotNull java.util.List<com.expedia.bookings.merchandising.data.MerchandisingCampaign> r53, com.expedia.bookings.launch.DestinationDiscoveryModules r54, com.expedia.bookings.launch.ReferralCollectionState r55, com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem r56, p809zf.InlineNotificationQuery.Data r57, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem r58, com.expedia.bookings.launch.UpcomingSavedTripsAndReviewCollection r59, com.expedia.bookings.androidcommon.uilistitem.StorefrontItem r60, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem r61, com.expedia.bookings.launch.HomeCollectionsAndRecommendations r62, @org.jetbrains.annotations.NotNull java.lang.Object r63) {
        /*
            Method dump skipped, instructions count: 4056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.StorefrontItemFactoryImpl.storefrontItems(boolean, com.expedia.bookings.launch.HomeFYBState, java.util.List, com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem, java.util.List, com.expedia.bookings.androidcommon.uilistitem.CouponCardItem, com.expedia.bookings.launch.HomeContinueUserStateModules, com.expedia.bookings.launch.MojoCollection, com.expedia.bookings.merchandising.data.MerchandisingCampaign, java.util.List, com.expedia.bookings.launch.DestinationDiscoveryModules, com.expedia.bookings.launch.ReferralCollectionState, com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem, zf.a$b, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem, com.expedia.bookings.launch.UpcomingSavedTripsAndReviewCollection, com.expedia.bookings.androidcommon.uilistitem.StorefrontItem, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem, com.expedia.bookings.launch.HomeCollectionsAndRecommendations, java.lang.Object):java.util.List");
    }
}
