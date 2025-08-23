package com.expedia.bookings.storefront;

import android.content.Context;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import ao2.AbstractC4997p;
import ao2.C5012w0;
import aw3.InterfaceC5604i;
import b02.C5821d;
import b02.CatRecsUIConfiguration;
import bo2.C6792h;
import c02.AbstractC7318s;
import cd3.AbstractC7990d;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.action.CategoricalRecommendationsAction;
import com.expedia.bookings.androidcommon.action.DestinationRecommendationAction;
import com.expedia.bookings.androidcommon.action.DuetSurveyAction;
import com.expedia.bookings.androidcommon.action.MerchAction;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import com.expedia.bookings.androidcommon.action.NavigateToTravelTriviaAction;
import com.expedia.bookings.androidcommon.action.NavigateToTripsScreenAction;
import com.expedia.bookings.androidcommon.action.OffersRecommendationAction;
import com.expedia.bookings.androidcommon.action.PriceInsightAction;
import com.expedia.bookings.androidcommon.action.PriceInsightActionType;
import com.expedia.bookings.androidcommon.action.ReviewFormClickAction;
import com.expedia.bookings.androidcommon.action.ReviewSheetAction;
import com.expedia.bookings.androidcommon.action.ReviewSheetActionType;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt;
import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.sharedui.TripsFullBleedImageCardItem;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.AbandonedCheckoutItem;
import com.expedia.bookings.androidcommon.uilistitem.Action;
import com.expedia.bookings.androidcommon.uilistitem.AirAttachCardItem;
import com.expedia.bookings.androidcommon.uilistitem.CategoricalRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.androidcommon.uilistitem.CreditCardPlacementItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.EgMagazineItem;
import com.expedia.bookings.androidcommon.uilistitem.EmptyStickyHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.FlightsCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV1Item;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV2Item;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderWithFocusedSearchEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel;
import com.expedia.bookings.androidcommon.uilistitem.LaunchRewardItem;
import com.expedia.bookings.androidcommon.uilistitem.LxActivityRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.ManagedBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.MarqueeItem;
import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.PackagesCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.PickUpWhereYouLeftOffHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PropertyTypesCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentTripsReviewCollectionItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.androidcommon.uilistitem.ReferFriendCardItem;
import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItem;
import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.bookings.androidcommon.uilistitem.SignInPromptItem;
import com.expedia.bookings.androidcommon.uilistitem.SponsoredContentMultiListingAdItem;
import com.expedia.bookings.androidcommon.uilistitem.SponsoredContentPartnerGalleryItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.StoriesCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.SweepstakesBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.TemplateListItem;
import com.expedia.bookings.androidcommon.uilistitem.TravelAdvisorBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.TravelStoryCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.TripsSectionItem;
import com.expedia.bookings.androidcommon.uilistitem.TypographyListItem;
import com.expedia.bookings.androidcommon.uilistitem.ValuePropCarouselItem;
import com.expedia.bookings.androidcommon.util.ScreenSizeBorderRatioByPage;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.storefront.StorefrontScreenKt;
import com.expedia.bookings.storefront.sheets.LatestTripReviewCollectionSheet;
import com.expedia.bookings.storefront.sheets.StorefrontSheetId;
import com.expedia.bookings.storefront.sheets.StorefrontSheetItem;
import com.expedia.bookings.utils.CacheableSignalProvider;
import com.expedia.bookings.utils.HomeScreenTestingTags;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateScopeElement;
import cu3.C20691b;
import db2.C21542d0;
import du3.C23268a;
import dy2.C23689e;
import f00.ReviewCollectionSheet;
import fo.DiscoveryRecommendationsModuleQuery;
import hz2.C33416e;
import im1.C34934j;
import im1.InterfaceC34928d;
import im1.MerchTileVO;
import iy2.C35796e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jl2.AbstractC37071a;
import jl2.C37086h0;
import ke.ClientSideAnalytics;
import kotlin.C20482l0;
import kotlin.C38614f;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l12.C42740k;
import l12.SweepstakesBannerData;
import m02.C45743c2;
import md0.nh0;
import md0.s73;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import my2.C53377i;
import n02.InterfaceC53526a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p02.InterfaceC59147a;
import p326iw.OffersRecommendationsModuleQuery;
import p396l2.C42759h;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78228k;
import vq1.C78233p;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xp1.C83579g;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import zz1.DiscoveryCardsProperties;

/* compiled from: StorefrontScreen.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u000f*\u00020\u000f2\b\b\u0003\u0010\u0018\u001a\u00020\u00172\b\b\u0003\u0010\u0019\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010 \u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eH\u0001¢\u0006\u0004\b \u0010!\"\u0014\u0010#\u001a\u00020\"8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006(²\u0006\u000e\u0010%\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/storefront/StorefrontState;", "state", "Law3/i;", "Lcom/expedia/bookings/storefront/effect/StorefrontEffect;", "effectFlow", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "blockComposer", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "", "onAction", "", "onImpression", "StorefrontScreen", "(Lcom/expedia/bookings/storefront/StorefrontState;Law3/i;Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "StorefrontListItems", "(Lcom/expedia/bookings/storefront/StorefrontState;Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "item", "StorefrontListItem", "(Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "top", "horizontal", "storefrontPadding", "(Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateListItem;", "templateListItem", "", "listItems", "InfoSheetContent", "(Lcom/expedia/bookings/androidcommon/uilistitem/TemplateListItem;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "", "SWEEPSTAKES_BANNER_ID", "Ljava/lang/String;", "selectedTabIndex", "Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "cardItems", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StorefrontScreenKt {

    @NotNull
    public static final String SWEEPSTAKES_BANNER_ID = "SweepstakesBanner";

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItem$10 */
    public static final class C1264410 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ StorefrontItem $item;
        final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C1264410(StorefrontItem storefrontItem, Function1<? super StorefrontAction, Unit> function1) {
            this.$item = storefrontItem;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, AbstractC7318s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new DestinationRecommendationAction(it));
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
                C3049b.m12472S(-1182920528, i14, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous> (StorefrontScreen.kt:733)");
            }
            AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result = ((LxActivityRecommendationsItem) this.$item).getResult();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            ScreenSizeBorderRatioByPage screenSizeBorderRatioByPage = ScreenSizeBorderRatioByPage.HOME;
            DiscoveryModuleProperties discoveryModuleProperties = new DiscoveryModuleProperties(null, null, null, false, screenSizeBorderRatioByPage.getBorderRatio(), C42759h.m134760k(c18518c.m48144E5(interfaceC3048a, i15)), InterfaceC59147a.a.f235200a, 15, null);
            DiscoveryCardsProperties discoveryCardsProperties = new DiscoveryCardsProperties(nh0.f196373g, null, null, null, null, false, screenSizeBorderRatioByPage.getBorderRatio(), false, null, false, null, null, null, false, 16318, null);
            interfaceC3048a.mo12271u(-610146898);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<StorefrontAction, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.storefront.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorefrontScreenKt.C1264410.invoke$lambda$1$lambda$0(function1, (AbstractC7318s) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C45743c2.m144136d(modifierM7352o, result, discoveryCardsProperties, discoveryModuleProperties, (Function1) objMo12199O, interfaceC3048a, (DiscoveryModuleProperties.f235206h << 9) | (AbstractC76863d.f311893d << 3) | (DiscoveryCardsProperties.f368057o << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItem$11 */
    public static final class C1264511 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ StorefrontItem $item;
        final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C1264511(StorefrontItem storefrontItem, Function1<? super StorefrontAction, Unit> function1) {
            this.$item = storefrontItem;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(StorefrontItem storefrontItem, InterfaceC74590v interfaceC74590v) {
            ClientSideAnalytics impression = ((SweepstakesBannerItem) storefrontItem).getBannerData().getAnalytics().getImpression();
            if (impression != null) {
                C38614f.m115481a(impression, interfaceC74590v);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(StorefrontItem storefrontItem, InterfaceC74590v interfaceC74590v, Function1 function1) {
            ClientSideAnalytics click = ((SweepstakesBannerItem) storefrontItem).getBannerData().getAnalytics().getClick();
            if (click != null) {
                C38614f.m115481a(click, interfaceC74590v);
            }
            function1.invoke(NavigateToTravelTriviaAction.INSTANCE);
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
                C3049b.m12472S(-933642127, i14, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous> (StorefrontScreen.kt:755)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            ClientSideAnalytics load = ((SweepstakesBannerItem) this.$item).getBannerData().getAnalytics().getLoad();
            if (load != null) {
                C38614f.m115481a(load, tracking);
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, StorefrontPaddingKt.StorefrontPadding(this.$item, interfaceC3048a, 0));
            interfaceC3048a.mo12271u(-610127869);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$item) | interfaceC3048a.mo12203Q(tracking);
            final StorefrontItem storefrontItem = this.$item;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.storefront.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StorefrontScreenKt.C1264511.invoke$lambda$1$lambda$0(storefrontItem, tracking);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7347j, StorefrontScreenKt.SWEEPSTAKES_BANNER_ID, null, false, false, false, null, (Function0) objMo12199O, 62, null);
            SweepstakesBannerData bannerData = ((SweepstakesBannerItem) this.$item).getBannerData();
            interfaceC3048a.mo12271u(-610121303);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$item) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12268t(this.$onAction);
            final StorefrontItem storefrontItem2 = this.$item;
            final Function1<StorefrontAction, Unit> function1 = this.$onAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.storefront.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StorefrontScreenKt.C1264511.invoke$lambda$3$lambda$2(storefrontItem2, tracking, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C42740k.m134671q(modifierM245735z, bannerData, (Function0) objMo12199O2, interfaceC3048a, SweepstakesBannerData.f170331g << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItem$7 */
    public static final class C126467 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53449i1<List<InsightCardContentItem>> $cardItems$delegate;
        final /* synthetic */ StorefrontItem $item;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C126467(StorefrontItem storefrontItem, Modifier modifier, Function1<? super StorefrontAction, Unit> function1, InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i1) {
            this.$item = storefrontItem;
            this.$modifier = modifier;
            this.$onAction = function1;
            this.$cardItems$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14) {
            Action action = ((InsightCardContentItem) StorefrontScreenKt.StorefrontListItem$lambda$35(interfaceC53449i1).get(i14)).getAction();
            Intrinsics.m123813h(action, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.StorefrontAction");
            function1.invoke(action);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14) {
            StorefrontScreenKt.StorefrontListItem$handleAction(function1, interfaceC53449i1, PriceInsightActionType.CARD_LOADED, i14);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14) {
            StorefrontScreenKt.StorefrontListItem$handleAction(function1, interfaceC53449i1, PriceInsightActionType.CARD_SWIPED, i14);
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
                C3049b.m12472S(1543095509, i14, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous> (StorefrontScreen.kt:677)");
            }
            interfaceC3048a.mo12271u(-610258300);
            Modifier modifierM7352o = StorefrontScreenKt.StorefrontListItem$lambda$35(this.$cardItems$delegate).size() == 1 ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null) : Modifier.INSTANCE;
            interfaceC3048a.mo12262r();
            String strValueOf = String.valueOf(((PriceInsightItem) this.$item).getHeading());
            List listStorefrontListItem$lambda$35 = StorefrontScreenKt.StorefrontListItem$lambda$35(this.$cardItems$delegate);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listStorefrontListItem$lambda$35, 10));
            Iterator it = listStorefrontListItem$lambda$35.iterator();
            while (it.hasNext()) {
                arrayList.add(((InsightCardContentItem) it.next()).getContent());
            }
            Boolean boolIsFnFVersion = ((PriceInsightItem) this.$item).isFnFVersion();
            boolean zBooleanValue = boolIsFnFVersion != null ? boolIsFnFVersion.booleanValue() : false;
            Modifier.Companion companion = Modifier.INSTANCE;
            Boolean boolIsFnFVersion2 = ((PriceInsightItem) this.$item).isFnFVersion();
            Modifier modifierThen = C78228k.m245698a(companion, boolIsFnFVersion2 != null ? boolIsFnFVersion2.booleanValue() : false, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt.StorefrontListItem.7.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a2, Integer num) {
                    return invoke(modifier, interfaceC3048a2, num.intValue());
                }

                public final Modifier invoke(Modifier composedConditional, InterfaceC3048a interfaceC3048a2, int i15) {
                    long jM47776nh;
                    Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                    interfaceC3048a2.mo12271u(-1214212354);
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1214212354, i15, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous>.<anonymous> (StorefrontScreen.kt:685)");
                    }
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(-943164372);
                        jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a2, C18516a.f60311b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-943161907);
                        jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a2, C18516a.f60311b);
                        interfaceC3048a2.mo12262r();
                    }
                    Modifier modifierM6778d = C1882e.m6778d(composedConditional, jM47776nh, null, 2, null);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    interfaceC3048a2.mo12262r();
                    return modifierM6778d;
                }
            }).then(this.$modifier);
            interfaceC3048a.mo12271u(-610234049);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$cardItems$delegate);
            final Function1<StorefrontAction, Unit> function1 = this.$onAction;
            final InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i1 = this.$cardItems$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.storefront.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorefrontScreenKt.C126467.invoke$lambda$2$lambda$1(function1, interfaceC53449i1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-610229463);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$cardItems$delegate) | interfaceC3048a.mo12268t(this.$onAction);
            final Function1<StorefrontAction, Unit> function13 = this.$onAction;
            final InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i12 = this.$cardItems$delegate;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.storefront.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorefrontScreenKt.C126467.invoke$lambda$4$lambda$3(function13, interfaceC53449i12, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function14 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-610227063);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$cardItems$delegate) | interfaceC3048a.mo12268t(this.$onAction);
            final Function1<StorefrontAction, Unit> function15 = this.$onAction;
            final InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i13 = this.$cardItems$delegate;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.storefront.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorefrontScreenKt.C126467.invoke$lambda$6$lambda$5(function15, interfaceC53449i13, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C37086h0.m110936C(modifierM7352o, strValueOf, arrayList, null, zBooleanValue, modifierThen, function12, function14, (Function1) objMo12199O3, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3 */
    public static final class C126493 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ BlockComposer $blockComposer;
        final /* synthetic */ Context $context;
        final /* synthetic */ LazyListState $lazyListState;
        final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;
        final /* synthetic */ Function1<Object, Unit> $onImpression;
        final /* synthetic */ StorefrontState $state;

        /* compiled from: StorefrontScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StorefrontSheetId.values().length];
                try {
                    iArr[StorefrontSheetId.LOADING_SHEET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StorefrontSheetId.LATEST_TRIP_REVIEW_COLLECTION_SHEET.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C126493(Context context, StorefrontState storefrontState, LazyListState lazyListState, Function1<Object, Unit> function1, BlockComposer blockComposer, Function1<? super StorefrontAction, Unit> function12) {
            this.$context = context;
            this.$state = storefrontState;
            this.$lazyListState = lazyListState;
            this.$onImpression = function1;
            this.$blockComposer = blockComposer;
            this.$onAction = function12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC53418c0 invoke$lambda$13$lambda$12(final InterfaceC4149x interfaceC4149x, final Context context, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.bookings.storefront.a0
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                    StorefrontScreenKt.C126493.invoke$lambda$13$lambda$12$lambda$10(context, interfaceC4149x2, aVar);
                }
            };
            interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
            return new InterfaceC53418c0() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$invoke$lambda$13$lambda$12$$inlined$onDispose$1
                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    interfaceC4149x.getLifecycle().mo18746d(interfaceC4139u);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$13$lambda$12$lambda$10(Context context, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC4126q.a.ON_DESTROY) {
                C35796e.INSTANCE.m107054d(context, "romie_chat_dismissed", false);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1436662945, i14, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous> (StorefrontScreen.kt:244)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            final StorefrontState storefrontState = this.$state;
            final LazyListState lazyListState = this.$lazyListState;
            final Function1<Object, Unit> function1 = this.$onImpression;
            final BlockComposer blockComposer = this.$blockComposer;
            final Function1<StorefrontAction, Unit> function12 = this.$onAction;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            final C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            final Function0<Unit> function0M122968b = pairM15574j.m122968b();
            final int i15 = 6;
            C3297c0.m13978a(C77028m.m241498f(modifierM7571f, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$invoke$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, c3673l0);
                }
            }, 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$invoke$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    int i17;
                    Object next;
                    InterfaceC3048a interfaceC3048a3;
                    C3662g c3662g;
                    C3662g c3662g2;
                    int i18;
                    Modifier modifierM15580o;
                    if (((i16 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo15579m();
                    final ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    interfaceC3048a2.mo12271u(-1300213176);
                    ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
                    final C3662g c3662gM15583a = c3648aM15582q.m15583a();
                    final C3662g c3662gM15584b = c3648aM15582q.m15584b();
                    C3662g c3662gM15585c = c3648aM15582q.m15585c();
                    C3662g c3662gM15586d = c3648aM15582q.m15586d();
                    C3662g c3662gM15587e = c3648aM15582q.m15587e();
                    C33416e c33416e = C33416e.f126056a;
                    final StorefrontState storefrontState2 = storefrontState;
                    final BlockComposer blockComposer2 = blockComposer;
                    final Function1 function13 = function12;
                    final Function1 function14 = function1;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2053678028, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                            invoke(interfaceC3048a4, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a4, int i19) {
                            if ((i19 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                interfaceC3048a4.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(2053678028, i19, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:248)");
                            }
                            LocalStateScopeElement localStateScopeElement = new LocalStateScopeElement();
                            localStateScopeElement.setProperties(CollectionsKt.m123352q1(storefrontState2.getMojoLocalStateProperties()));
                            final ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                            final C3662g c3662g3 = c3662gM15583a;
                            final StorefrontState storefrontState3 = storefrontState2;
                            final BlockComposer blockComposer3 = blockComposer2;
                            final Function1<StorefrontAction, Unit> function15 = function13;
                            final Function1<Object, Unit> function16 = function14;
                            ILocalStateContextKt.MJLocalStateScopeView(localStateScopeElement, null, C76975c.m241308e(-32996491, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$1.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a5, Integer num) {
                                    invoke(interfaceC3048a5, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a5, int i24) {
                                    if ((i24 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                        interfaceC3048a5.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-32996491, i24, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:254)");
                                    }
                                    InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a5.mo12231e(C66903q.m209713L());
                                    interfaceC3048a5.mo12271u(-1326418063);
                                    boolean zMo12268t = interfaceC3048a5.mo12268t(interfaceC77835d);
                                    Object objMo12199O4 = interfaceC3048a5.mo12199O();
                                    if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O4 = new CacheableSignalProvider(interfaceC77835d);
                                        interfaceC3048a5.mo12187I(objMo12199O4);
                                    }
                                    interfaceC3048a5.mo12262r();
                                    C53504v1<InterfaceC77835d> c53504v1M167645d = C66903q.m209713L().m167645d((CacheableSignalProvider) objMo12199O4);
                                    final ConstraintLayoutScope constraintLayoutScope4 = constraintLayoutScope3;
                                    final C3662g c3662g4 = c3662g3;
                                    final StorefrontState storefrontState4 = storefrontState3;
                                    final BlockComposer blockComposer4 = blockComposer3;
                                    final Function1<StorefrontAction, Unit> function17 = function15;
                                    final Function1<Object, Unit> function18 = function16;
                                    C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(1517504181, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt.StorefrontScreen.3.1.1.2.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a6, Integer num) {
                                            invoke(interfaceC3048a6, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a6, int i25) {
                                            if ((i25 & 3) == 2 && interfaceC3048a6.mo12229d()) {
                                                interfaceC3048a6.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(1517504181, i25, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:261)");
                                            }
                                            ConstraintLayoutScope constraintLayoutScope5 = constraintLayoutScope4;
                                            Modifier.Companion companion2 = Modifier.INSTANCE;
                                            C3662g c3662g5 = c3662g4;
                                            interfaceC3048a6.mo12271u(-1881017364);
                                            Object objMo12199O5 = interfaceC3048a6.mo12199O();
                                            if (objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                                                objMo12199O5 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$1$2$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                                        invoke2(c3660f);
                                                        return Unit.f159932a;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(C3660f constrainAs) {
                                                        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                                        constrainAs.m15651q(constrainAs.getParent().getStart(), constrainAs.getParent().getTop(), constrainAs.getParent().getEnd(), constrainAs.getParent().getBottom(), (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                                                        InterfaceC3691y.Companion companion3 = InterfaceC3691y.INSTANCE;
                                                        constrainAs.m15655v(companion3.m15785a());
                                                        constrainAs.m15652s(companion3.m15785a());
                                                    }
                                                };
                                                interfaceC3048a6.mo12187I(objMo12199O5);
                                            }
                                            interfaceC3048a6.mo12262r();
                                            StorefrontScreenKt.StorefrontListItems(storefrontState4, blockComposer4, function17, function18, constraintLayoutScope5.m15580o(companion2, c3662g5, (Function1) objMo12199O5), interfaceC3048a6, 0);
                                            Map<String, Element> mojoSheets = storefrontState4.getMojoSheets();
                                            final Function1<StorefrontAction, Unit> function19 = function17;
                                            Iterator<Map.Entry<String, Element>> it = mojoSheets.entrySet().iterator();
                                            while (it.hasNext()) {
                                                List listM123518e = C41062e.m123518e(it.next().getValue());
                                                interfaceC3048a6.mo12271u(889813995);
                                                boolean zMo12268t2 = interfaceC3048a6.mo12268t(function19);
                                                Object objMo12199O6 = interfaceC3048a6.mo12199O();
                                                if (zMo12268t2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                                                    objMo12199O6 = new Function1<Object, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$1$2$1$2$1$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                                                            invoke2(obj);
                                                            return Unit.f159932a;
                                                        }

                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(Object it4) {
                                                            Intrinsics.checkNotNullParameter(it4, "it");
                                                            function19.invoke((StorefrontAction) it4);
                                                        }
                                                    };
                                                    interfaceC3048a6.mo12187I(objMo12199O6);
                                                }
                                                interfaceC3048a6.mo12262r();
                                                MJRootViewKt.MJRootView(listM123518e, null, (Function1) objMo12199O6, interfaceC3048a6, 0, 2);
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a5, 54), interfaceC3048a5, C53504v1.f214261i | 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a4, 54), interfaceC3048a4, 384, 2);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54);
                    int i19 = C33416e.f126058c;
                    c33416e.m99020b(interfaceC76973aM241308e, interfaceC3048a2, (i19 << 3) | 6);
                    interfaceC3048a2.mo12271u(-457534863);
                    if (storefrontState.getListSheets().isEmpty()) {
                        i17 = 6;
                    } else {
                        final StorefrontSheetItem storefrontSheetItem = (StorefrontSheetItem) CollectionsKt.m123330f1(storefrontState.getListSheets(), new Comparator() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$invoke$lambda$9$$inlined$sortedBy$1
                            @Override // java.util.Comparator
                            public final int compare(T t14, T t15) {
                                return C20691b.m60631d(Integer.valueOf(((StorefrontSheetItem) t14).getId().ordinal()), Integer.valueOf(((StorefrontSheetItem) t15).getId().ordinal()));
                            }
                        }).get(0);
                        int i24 = StorefrontScreenKt.C126493.WhenMappings.$EnumSwitchMapping$0[storefrontSheetItem.getId().ordinal()];
                        if (i24 == 1) {
                            i17 = 6;
                            interfaceC3048a2.mo12271u(-1298498567);
                            C20482l0.m59713d(C71330i.m223057b(C10001R.string.loading_dialog_message_one_moment, interfaceC3048a2, 0), null, null, interfaceC3048a2, 0, 6);
                            interfaceC3048a2.mo12262r();
                        } else {
                            if (i24 != 2) {
                                interfaceC3048a2.mo12271u(-457530661);
                                interfaceC3048a2.mo12262r();
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC3048a2.mo12271u(-1298182057);
                            Intrinsics.m123813h(storefrontSheetItem, "null cannot be cast to non-null type com.expedia.bookings.storefront.sheets.LatestTripReviewCollectionSheet");
                            final C2844z0 state = ((LatestTripReviewCollectionSheet) storefrontSheetItem).getState();
                            i17 = 6;
                            final Function1 function15 = function12;
                            c33416e.m99020b(C76975c.m241308e(2089579848, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i25) {
                                    if ((i25 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(2089579848, i25, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:292)");
                                    }
                                    ReviewCollectionSheet sheet = ((LatestTripReviewCollectionSheet) storefrontSheetItem).getSheet();
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    C2844z0 c2844z0 = state;
                                    interfaceC3048a4.mo12271u(1486941717);
                                    boolean zMo12268t = interfaceC3048a4.mo12268t(function15);
                                    final Function1<StorefrontAction, Unit> function16 = function15;
                                    Object objMo12199O4 = interfaceC3048a4.mo12199O();
                                    if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O4 = new Function1<String, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$2$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                                invoke2(str);
                                                return Unit.f159932a;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(String it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                function16.invoke(new ReviewFormClickAction(it));
                                            }
                                        };
                                        interfaceC3048a4.mo12187I(objMo12199O4);
                                    }
                                    Function1 function17 = (Function1) objMo12199O4;
                                    interfaceC3048a4.mo12262r();
                                    interfaceC3048a4.mo12271u(1486946858);
                                    boolean zMo12268t2 = interfaceC3048a4.mo12268t(function15);
                                    final Function1<StorefrontAction, Unit> function18 = function15;
                                    Object objMo12199O5 = interfaceC3048a4.mo12199O();
                                    if (zMo12268t2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O5 = new Function0<Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$2$2$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.f159932a;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                function18.invoke(new ReviewSheetAction(ReviewSheetActionType.CLOSE));
                                            }
                                        };
                                        interfaceC3048a4.mo12187I(objMo12199O5);
                                    }
                                    interfaceC3048a4.mo12262r();
                                    C6792h.m29311j(sheet, companion2, c2844z0, function17, (Function0) objMo12199O5, interfaceC3048a4, 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, (i19 << 3) | 6);
                            interfaceC3048a2.mo12262r();
                        }
                    }
                    interfaceC3048a2.mo12262r();
                    Iterator<T> it = storefrontState.getListItems().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((StorefrontItem) next) instanceof TemplateListItem) {
                                break;
                            }
                        }
                    }
                    TemplateListItem templateListItem = next instanceof TemplateListItem ? (TemplateListItem) next : null;
                    interfaceC3048a2.mo12271u(-457487338);
                    if (!storefrontState.isTemplateAPIEnabled() || templateListItem == null) {
                        interfaceC3048a3 = interfaceC3048a2;
                        c3662g = c3662gM15585c;
                        c3662g2 = c3662gM15586d;
                        i18 = 0;
                    } else {
                        final float fM223050a = C71327f.m223050a(C18515R.dimen.button__floating_action__offset_right, interfaceC3048a2, 0);
                        final float fM48508y4 = C18518c.f60317a.m48508y4(interfaceC3048a2, C18518c.f60318b);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        interfaceC3048a2.mo12271u(-457478603);
                        boolean zMo12277w = interfaceC3048a2.mo12277w(fM223050a) | interfaceC3048a2.mo12277w(fM48508y4);
                        Object objMo12199O4 = interfaceC3048a2.mo12199O();
                        if (zMo12277w || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$modifier$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                    invoke2(c3660f);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(C3660f constrainAs) {
                                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), fM223050a, 0.0f, 4, null);
                                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), fM48508y4, 0.0f, 4, null);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a2.mo12262r();
                        Modifier modifierM15580o2 = constraintLayoutScope2.m15580o(companion2, c3662gM15587e, (Function1) objMo12199O4);
                        final TemplateListItem templateListItem2 = templateListItem;
                        final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048a2, 6, 14);
                        Object objMo12199O5 = interfaceC3048a2.mo12199O();
                        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                        if (objMo12199O5 == companion3.m12453a()) {
                            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                            interfaceC3048a2.mo12187I(c53498u);
                            objMo12199O5 = c53498u;
                        }
                        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O5).getCoroutineScope();
                        EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.c.f340277b, new AbstractC82436f.IconOnly(C18515R.drawable.icon__info_outline, "Get Template Sequence"), null, false, false, false, null, 124, null);
                        interfaceC3048a2.mo12271u(-457454479);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(c2738f2M10779j);
                        Object objMo12199O6 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O6 == companion3.m12453a()) {
                            objMo12199O6 = new Function0<Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$3$1

                                /* compiled from: StorefrontScreen.kt */
                                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                                @DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$3$1$1", m123675f = "StorefrontScreen.kt", m123676l = {330}, m123677m = "invokeSuspend")
                                /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$3$1$1 */
                                public static final class C126511 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ C2738f2 $sheetState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C126511(C2738f2 c2738f2, Continuation<? super C126511> continuation) {
                                        super(2, continuation);
                                        this.$sheetState = c2738f2;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new C126511(this.$sheetState, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objM68194g = C23268a.m68194g();
                                        int i14 = this.label;
                                        if (i14 == 0) {
                                            ResultKt.m122984b(obj);
                                            C2738f2 c2738f2 = this.$sheetState;
                                            this.label = 1;
                                            if (c2738f2.m10814n(this) == objM68194g) {
                                                return objM68194g;
                                            }
                                        } else {
                                            if (i14 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.m122984b(obj);
                                        }
                                        return Unit.f159932a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                                        return ((C126511) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    C84086k.m264625d(coroutineScope, null, null, new C126511(c2738f2M10779j, null), 3, null);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O6);
                        }
                        interfaceC3048a2.mo12262r();
                        EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O6, modifierM15580o2, null, interfaceC3048a2, 0, 8);
                        Modifier modifierM15206a = C3519q2.m15206a(companion2, "templateInfo_bottomSheet");
                        interfaceC3048a2.mo12271u(-457440319);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(c2738f2M10779j);
                        Object objMo12199O7 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O7 == companion3.m12453a()) {
                            objMo12199O7 = new Function0<Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$4$1

                                /* compiled from: StorefrontScreen.kt */
                                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                                @DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$4$1$1", m123675f = "StorefrontScreen.kt", m123676l = {341}, m123677m = "invokeSuspend")
                                /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$4$1$1 */
                                public static final class C126521 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ C2738f2 $sheetState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C126521(C2738f2 c2738f2, Continuation<? super C126521> continuation) {
                                        super(2, continuation);
                                        this.$sheetState = c2738f2;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new C126521(this.$sheetState, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objM68194g = C23268a.m68194g();
                                        int i14 = this.label;
                                        if (i14 == 0) {
                                            ResultKt.m122984b(obj);
                                            C2738f2 c2738f2 = this.$sheetState;
                                            this.label = 1;
                                            if (c2738f2.m10810j(this) == objM68194g) {
                                                return objM68194g;
                                            }
                                        } else {
                                            if (i14 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.m122984b(obj);
                                        }
                                        return Unit.f159932a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                                        return ((C126521) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    C84086k.m264625d(coroutineScope, null, null, new C126521(c2738f2M10779j, null), 3, null);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O7);
                        }
                        interfaceC3048a2.mo12262r();
                        final StorefrontState storefrontState3 = storefrontState;
                        c3662g2 = c3662gM15586d;
                        i18 = 0;
                        c3662g = c3662gM15585c;
                        C87004d.m273024e(new AbstractC7990d.b((Function0) objMo12199O7, "Close", false, C76975c.m241308e(-1501110544, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                invoke(interfaceC3048a4, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a4, int i25) {
                                if ((i25 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                    interfaceC3048a4.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1501110544, i25, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:344)");
                                }
                                StorefrontScreenKt.InfoSheetContent(templateListItem2, storefrontState3.getListItems(), interfaceC3048a4, 0, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54)), modifierM15206a, c2738f2M10779j, false, false, false, null, interfaceC3048a2, AbstractC7990d.b.f41029f | 24624 | (C2738f2.f14586e << 6), 104);
                        interfaceC3048a3 = interfaceC3048a2;
                    }
                    interfaceC3048a3.mo12262r();
                    if (storefrontState.isAIAgentFABEnabled()) {
                        interfaceC3048a3.mo12271u(-1295278504);
                        C18518c c18518c = C18518c.f60317a;
                        int i25 = C18518c.f60318b;
                        final float fM48128C5 = c18518c.m48128C5(interfaceC3048a3, i25);
                        final float fM48144E5 = c18518c.m48144E5(interfaceC3048a3, i25);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        interfaceC3048a3.mo12271u(-457419701);
                        boolean zMo12277w2 = interfaceC3048a3.mo12277w(fM48128C5) | interfaceC3048a3.mo12277w(fM48144E5);
                        Object objMo12199O8 = interfaceC3048a3.mo12199O();
                        if (zMo12277w2 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O8 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$modifier$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                    invoke2(c3660f);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(C3660f constrainAs) {
                                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), fM48128C5, 0.0f, 4, null);
                                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), fM48144E5, 0.0f, 4, null);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O8);
                        }
                        interfaceC3048a3.mo12262r();
                        modifierM15580o = constraintLayoutScope2.m15580o(companion4, c3662g, (Function1) objMo12199O8);
                        interfaceC3048a3.mo12262r();
                    } else {
                        interfaceC3048a3.mo12271u(-1294919617);
                        final float fM223050a2 = C71327f.m223050a(C18515R.dimen.button__floating_action__offset_right, interfaceC3048a3, i18);
                        final float fM223050a3 = C71327f.m223050a(C18515R.dimen.button__floating_action__offset_bottom, interfaceC3048a3, i18);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        interfaceC3048a3.mo12271u(-457402699);
                        boolean zMo12277w3 = interfaceC3048a3.mo12277w(fM223050a2) | interfaceC3048a3.mo12277w(fM223050a3);
                        Object objMo12199O9 = interfaceC3048a3.mo12199O();
                        if (zMo12277w3 || objMo12199O9 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O9 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$modifier$3$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                    invoke2(c3660f);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(C3660f constrainAs) {
                                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), fM223050a2, 0.0f, 4, null);
                                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), fM223050a3, 0.0f, 4, null);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O9);
                        }
                        interfaceC3048a3.mo12262r();
                        modifierM15580o = constraintLayoutScope2.m15580o(companion5, c3662g, (Function1) objMo12199O9);
                        interfaceC3048a3.mo12262r();
                    }
                    final Modifier modifier = modifierM15580o;
                    final StorefrontState storefrontState4 = storefrontState;
                    final Function1 function16 = function12;
                    final C3662g c3662g3 = c3662g;
                    kotlin.Function0.m31516e(C76975c.m241308e(142520718, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                            invoke(interfaceC3048a4, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a4, int i26) {
                            InterfaceC3048a interfaceC3048a5 = interfaceC3048a4;
                            if ((i26 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                interfaceC3048a5.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(142520718, i26, -1, "com.expedia.bookings.storefront.StorefrontScreen.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:370)");
                            }
                            interfaceC3048a5.mo12271u(1487052375);
                            if (storefrontState4.isAIAgentFABEnabled()) {
                                ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                                Modifier.Companion companion6 = Modifier.INSTANCE;
                                interfaceC3048a5.mo12271u(1487056572);
                                Object objMo12199O10 = interfaceC3048a5.mo12199O();
                                InterfaceC3048a.Companion companion7 = InterfaceC3048a.INSTANCE;
                                if (objMo12199O10 == companion7.m12453a()) {
                                    objMo12199O10 = new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$6$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                                            invoke2(interfaceC77038w);
                                            return Unit.f159932a;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(InterfaceC77038w semantics) {
                                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                            C77035t.m241598D0(semantics, true);
                                            C77035t.m241600E0(semantics, 0.2f);
                                        }
                                    };
                                    interfaceC3048a5.mo12187I(objMo12199O10);
                                }
                                interfaceC3048a5.mo12262r();
                                Modifier modifierM241498f = C77028m.m241498f(companion6, false, (Function1) objMo12199O10, 1, null);
                                C3662g c3662g4 = c3662gM15584b;
                                interfaceC3048a5.mo12271u(1487059959);
                                boolean zMo12268t = interfaceC3048a5.mo12268t(c3662g3);
                                final C3662g c3662g5 = c3662g3;
                                Object objMo12199O11 = interfaceC3048a5.mo12199O();
                                if (zMo12268t || objMo12199O11 == companion7.m12453a()) {
                                    objMo12199O11 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$6$2$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                            invoke2(c3660f);
                                            return Unit.f159932a;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(C3660f constrainAs) {
                                            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g5.getTop(), 0.0f, 0.0f, 6, null);
                                            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                                        }
                                    };
                                    interfaceC3048a5.mo12187I(objMo12199O11);
                                }
                                interfaceC3048a5.mo12262r();
                                Modifier modifierM15580o3 = constraintLayoutScope3.m15580o(modifierM241498f, c3662g4, (Function1) objMo12199O11);
                                C18518c c18518c2 = C18518c.f60317a;
                                int i27 = C18518c.f60318b;
                                C53377i.m167265g(C1998d1.m7352o(modifierM15580o3, c18518c2.m48152F5(interfaceC3048a5, i27), 0.0f, c18518c2.m48128C5(interfaceC3048a5, i27), C42759h.m134762p(c18518c2.m48120B5(interfaceC3048a5, i27) - C42759h.m134762p(2)), 2, null), "ai_agent_coach_mark_on_fab_key", ComposableSingletons$StorefrontScreenKt.INSTANCE.m279919getLambda2$project_travelocityRelease(), null, interfaceC3048a4, 432, 8);
                                interfaceC3048a5 = interfaceC3048a4;
                            }
                            interfaceC3048a5.mo12262r();
                            Modifier modifier2 = modifier;
                            interfaceC3048a5.mo12271u(1487084482);
                            boolean zMo12268t2 = interfaceC3048a5.mo12268t(function16);
                            final Function1<StorefrontAction, Unit> function17 = function16;
                            Object objMo12199O12 = interfaceC3048a5.mo12199O();
                            if (zMo12268t2 || objMo12199O12 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O12 = new Function0<Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$6$3$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.f159932a;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        NavigateToChatGptAction navigateToChatGptAction = NavigateToChatGptAction.INSTANCE;
                                        navigateToChatGptAction.setInitialPrompt("");
                                        function17.invoke(navigateToChatGptAction);
                                    }
                                };
                                interfaceC3048a5.mo12187I(objMo12199O12);
                            }
                            interfaceC3048a5.mo12262r();
                            C23689e.m69638c(modifier2, "Home", null, (Function0) objMo12199O12, interfaceC3048a5, 48, 4);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a3, 54), interfaceC3048a3, i17);
                    List<StorefrontItem> listItems = storefrontState.getListItems();
                    interfaceC3048a3.mo12271u(-457354152);
                    boolean zMo12268t = interfaceC3048a3.mo12268t(lazyListState) | interfaceC3048a3.mo12203Q(storefrontState) | interfaceC3048a3.mo12268t(function1);
                    Object objMo12199O10 = interfaceC3048a3.mo12199O();
                    if (zMo12268t || objMo12199O10 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O10 = new StorefrontScreenKt$StorefrontScreen$3$1$7$1(lazyListState, function1, storefrontState, null);
                        interfaceC3048a3.mo12187I(objMo12199O10);
                    }
                    interfaceC3048a3.mo12262r();
                    C90423g0.m167427g(listItems, (Function2) objMo12199O10, interfaceC3048a3, i18);
                    interfaceC3048a3.mo12271u(-457335768);
                    if (storefrontState.isBottomLoaderVisible()) {
                        final float fM223050a4 = C71327f.m223050a(C18515R.dimen.button__floating_action__offset_bottom, interfaceC3048a3, i18);
                        AbstractC68185j.b bVar = AbstractC68185j.b.f272771i;
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        interfaceC3048a3.mo12271u(-457324261);
                        boolean zMo12277w4 = interfaceC3048a3.mo12277w(fM223050a4);
                        Object objMo12199O11 = interfaceC3048a3.mo12199O();
                        if (zMo12277w4 || objMo12199O11 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O11 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$8$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                    invoke2(c3660f);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(C3660f constrainAs) {
                                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), fM223050a4, 0.0f, 4, null);
                                    InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O11);
                        }
                        interfaceC3048a3.mo12262r();
                        C18422e0.m45866b(bVar, C3519q2.m15206a(constraintLayoutScope2.m15580o(companion6, c3662g2, (Function1) objMo12199O11), CarsTestingTags.DISCLAIMER_DIALOG_LOADING_COMPONENT), null, interfaceC3048a2, AbstractC68185j.b.f272776n, 4);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12262r();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0M122968b.invoke();
                    }
                }
            }), interfaceC3321k0M122967a, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            interfaceC3048a.mo12271u(1617760569);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(interfaceC4149x);
            final Context context = this.$context;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookings.storefront.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorefrontScreenKt.C126493.invoke$lambda$13$lambda$12(interfaceC4149x, context, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O4, interfaceC3048a, 0);
            kotlin.Function0.m31516e(ComposableSingletons$StorefrontScreenKt.INSTANCE.m279921getLambda4$project_travelocityRelease(), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void InfoSheetContent(TemplateListItem templateListItem, @NotNull final List<? extends StorefrontItem> listItems, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final TemplateListItem templateListItem2;
        int i16;
        TemplateListItem templateListItem3;
        char c14;
        boolean z14;
        boolean zU;
        String strName;
        int i17;
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-992068740);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            templateListItem2 = templateListItem;
        } else if ((i14 & 6) == 0) {
            templateListItem2 = templateListItem;
            i16 = (interfaceC3048aMo12172C.mo12268t(templateListItem2) ? 4 : 2) | i14;
        } else {
            templateListItem2 = templateListItem;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(listItems) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Object obj = null;
            TemplateListItem templateListItem4 = i18 != 0 ? null : templateListItem2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992068740, i16, -1, "com.expedia.bookings.storefront.InfoSheetContent (StorefrontScreen.kt:795)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(ScrollKt.m6667f(BorderKt.m6646h(companion, C42759h.m134762p(1), C18516a.f60310a.m47281V0(interfaceC3048aMo12172C, C18516a.f60311b), null, 4, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-269930929);
            if (templateListItem4 == null) {
                templateListItem3 = templateListItem4;
            } else {
                EnumC52076d enumC52076d = EnumC52076d.f208149f;
                AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null);
                Modifier modifierMo7548c = c2044s.mo7548c(companion, companion2.m12804g());
                int i19 = AbstractC52073a.b.f208126f;
                templateListItem3 = templateListItem4;
                C18465v0.m46468a("Template Information \n (Some items that are not highlighted may be present in the list)", bVar, modifierMo7548c, 0, 0, null, interfaceC3048aMo12172C, (i19 << 3) | 6, 56);
                C18465v0.m46468a("State: " + templateListItem3.getUserColdOrWarmState() + ", \n " + templateListItem3.getUserSignedInState(), new AbstractC52073a.b(enumC52076d, EnumC52075c.f208136g, 0, null, 12, null), c2044s.mo7548c(companion, companion2.m12807j()), 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
                interfaceC3048aMo12172C.mo12271u(-269908960);
                List<String> templateListItem5 = templateListItem3.getTemplateListItem();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(templateListItem5, 10));
                int i24 = 0;
                for (Object obj2 : templateListItem5) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        C41063f.m123537x();
                    }
                    String str = (String) obj2;
                    List<? extends StorefrontItem> list = listItems;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                c14 = 2;
                                z14 = false;
                                break;
                            }
                            BlockViewType blockViewType = ((StorefrontItem) it.next()).getBlockViewType();
                            if (blockViewType == null || (strName = blockViewType.name()) == null) {
                                c14 = 2;
                                zU = false;
                            } else {
                                c14 = 2;
                                zU = StringsKt.m130301U(strName, str, false, 2, obj);
                            }
                            if (zU) {
                                z14 = true;
                                break;
                            }
                        }
                    } else {
                        z14 = false;
                        c14 = 2;
                    }
                    if (z14) {
                        interfaceC3048aMo12172C.mo12271u(998902854);
                        i17 = i25;
                        C18465v0.m46468a(i25 + ". " + str, new AbstractC52073a.b(null, EnumC52075c.f208136g, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "template_item_" + i24), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        i17 = i25;
                        interfaceC3048aMo12172C.mo12271u(999252658);
                        C18465v0.m46468a(i17 + ". " + str, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "template_item_" + i24), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    arrayList.add(Unit.f159932a);
                    i24 = i17;
                    obj = null;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            templateListItem2 = templateListItem3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return StorefrontScreenKt.InfoSheetContent$lambda$45(templateListItem2, listItems, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSheetContent$lambda$45(TemplateListItem templateListItem, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InfoSheetContent(templateListItem, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorefrontListItem(final StorefrontItem storefrontItem, BlockComposer blockComposer, final Function1<? super StorefrontAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        BlockComposer blockComposer2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048a4;
        final BlockComposer blockComposer3;
        BlockComposer blockComposer4 = blockComposer;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(407604953);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(storefrontItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(blockComposer4) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            blockComposer3 = blockComposer4;
            interfaceC3048a4 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(407604953, i15, -1, "com.expedia.bookings.storefront.StorefrontListItem (StorefrontScreen.kt:573)");
            }
            if ((storefrontItem instanceof GlobalNavHeaderWithFocusedSearchEntryItem) || (storefrontItem instanceof RecentSearchCarouselItem) || (storefrontItem instanceof SignInPromptItem) || (storefrontItem instanceof AirAttachCardItem) || (storefrontItem instanceof CouponCardItem) || (storefrontItem instanceof LaunchRewardItem) || (storefrontItem instanceof OneIdentityPreAnnouncementBannerItem) || (storefrontItem instanceof OneKeyLoyaltyBannerItem) || (storefrontItem instanceof GlobalNavHeaderV1Item) || (storefrontItem instanceof SearchEntryLobItem) || (storefrontItem instanceof AIAgentEntryItem) || (storefrontItem instanceof StoriesCarouselItem) || (storefrontItem instanceof TravelStoryCarouselItem) || (storefrontItem instanceof SavedUpcomingTripItem) || (storefrontItem instanceof ValuePropCarouselItem) || (storefrontItem instanceof PropertyTypesCarouselItem) || (storefrontItem instanceof RecentTripsReviewCollectionItem) || (storefrontItem instanceof MojoItem) || (storefrontItem instanceof InsuranceProductCollectionCarousel) || (storefrontItem instanceof AbandonedCheckoutItem) || (storefrontItem instanceof RecentlyViewedPropertiesV2Item) || (storefrontItem instanceof CreditCardPlacementItem) || (storefrontItem instanceof FlightsCollectionCarouselItem) || (storefrontItem instanceof MarqueeItem) || (storefrontItem instanceof TravelAdvisorBannerItem) || (storefrontItem instanceof GlobalNavHeaderV2Item) || (storefrontItem instanceof SponsoredContentPartnerGalleryItem) || (storefrontItem instanceof ManagedBannerItem) || (storefrontItem instanceof DestinationTravelShopItem) || (storefrontItem instanceof EgMagazineItem) || (storefrontItem instanceof DiscoveryCollectionCarouselItem) || (storefrontItem instanceof PackagesCollectionCarouselItem) || (storefrontItem instanceof SponsoredContentMultiListingAdItem) || (storefrontItem instanceof ReferFriendCardItem) || (storefrontItem instanceof DestinationRecommendationItem) || (storefrontItem instanceof PickUpWhereYouLeftOffHeaderItem)) {
                interfaceC3048aMo12172C.mo12271u(1446508407);
                int i16 = i15 & 14;
                Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), StorefrontPaddingKt.StorefrontPadding(storefrontItem, interfaceC3048aMo12172C, i16));
                Map<String, ? extends Object> mapM123590j = C41077t.m123590j();
                interfaceC3048aMo12172C.mo12271u(1709238358);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.storefront.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return StorefrontScreenKt.StorefrontListItem$lambda$24$lambda$23(function1, obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                BlockComposer blockComposer5 = blockComposer;
                blockComposer5.BlockContent(storefrontItem, modifierM7347j, mapM123590j, (Function1) objMo12199O, interfaceC3048aMo12172C, i16 | 384 | ((i15 << 9) & 57344));
                interfaceC3048aMo12172C.mo12262r();
                blockComposer2 = blockComposer5;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                if (storefrontItem instanceof DestinationTravelGuideItem) {
                    interfaceC3048aMo12172C.mo12271u(1447256251);
                    Modifier modifierM7347j2 = C1998d1.m7347j(Modifier.INSTANCE, StorefrontPaddingKt.StorefrontPadding(storefrontItem, interfaceC3048aMo12172C, 0));
                    Map<String, ? extends Object> mapM123590j2 = C41077t.m123590j();
                    interfaceC3048aMo12172C.mo12271u(1709261366);
                    boolean z15 = (i15 & 896) == 256;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.storefront.n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return StorefrontScreenKt.StorefrontListItem$lambda$26$lambda$25(function1, obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    blockComposer4.BlockContent(storefrontItem, modifierM7347j2, mapM123590j2, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i15 << 9) & 57344) | 384);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else if (storefrontItem instanceof MerchItem) {
                    interfaceC3048aMo12172C.mo12271u(1447602862);
                    MerchItem merchItem = (MerchItem) storefrontItem;
                    final boolean isHero = merchItem.getTile().getIsHero();
                    int i17 = isHero ? C18515R.dimen.spacing__0x : C18515R.dimen.spacing__6x;
                    int i18 = isHero ? C18515R.dimen.spacing__6x : C18515R.dimen.spacing__3x;
                    MerchTileVO tile = merchItem.getTile();
                    interfaceC3048aMo12172C.mo12271u(1709277457);
                    boolean zMo12274v = ((i15 & 14) == 4) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12274v(isHero);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12274v || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: com.expedia.bookings.storefront.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorefrontScreenKt.StorefrontListItem$lambda$29$lambda$28(storefrontItem, function1, isHero);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C34934j.m104448i(tile, (Function0) objMo12199O3, C3519q2.m15206a(storefrontPadding(Modifier.INSTANCE, i18, i17, interfaceC3048aMo12172C, 6, 0), HomeScreenTestingTags.TEST_TAG_MERCH_ITEM), null, Integer.valueOf(C10001R.drawable.bg_itin_placeholder_cloud), interfaceC3048aMo12172C, 0, 8);
                    InterfaceC3048a interfaceC3048a5 = interfaceC3048aMo12172C;
                    interfaceC3048a5.mo12262r();
                    interfaceC3048a3 = interfaceC3048a5;
                } else if (storefrontItem instanceof TypographyListItem) {
                    interfaceC3048aMo12172C.mo12271u(1448386046);
                    TypographyListItem typographyListItem = (TypographyListItem) storefrontItem;
                    C18400a1.m45685a(storefrontPadding(Modifier.INSTANCE, 0, 0, interfaceC3048aMo12172C, 6, 3), new EGDSTypographyAttributes(typographyListItem.getText(), null, true, null, null, 0, 58, null), typographyListItem.getStyle(), interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else if (storefrontItem instanceof TripsSectionItem) {
                    interfaceC3048aMo12172C.mo12271u(1448697255);
                    TripsSectionItem tripsSectionItem = (TripsSectionItem) storefrontItem;
                    String heading = tripsSectionItem.getHeading();
                    String subheading = tripsSectionItem.getSubheading();
                    TripsFullBleedImageCardItem card = tripsSectionItem.getCard();
                    ButtonListItem button = tripsSectionItem.getButton();
                    Modifier modifierStorefrontPadding = storefrontPadding(Modifier.INSTANCE, C18515R.dimen.spacing__6x, 0, interfaceC3048aMo12172C, 6, 2);
                    interfaceC3048aMo12172C.mo12271u(1709305412);
                    int i19 = i15 & 896;
                    int i24 = i15 & 14;
                    boolean z16 = (i19 == 256) | (i24 == 4);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: com.expedia.bookings.storefront.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorefrontScreenKt.StorefrontListItem$lambda$31$lambda$30(function1, storefrontItem);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    Function0 function0 = (Function0) objMo12199O4;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1709309320);
                    boolean z17 = (i19 == 256) | (i24 == 4);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (z17 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: com.expedia.bookings.storefront.q
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorefrontScreenKt.StorefrontListItem$lambda$33$lambda$32(function1, storefrontItem);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C21542d0.m63280c(heading, subheading, card, function0, modifierStorefrontPadding, button, (Function0) objMo12199O5, interfaceC3048aMo12172C, 0, 0);
                    InterfaceC3048a interfaceC3048a6 = interfaceC3048aMo12172C;
                    interfaceC3048a6.mo12262r();
                    interfaceC3048a3 = interfaceC3048a6;
                } else if (storefrontItem instanceof PriceInsightItem) {
                    interfaceC3048aMo12172C.mo12271u(1449268926);
                    PriceInsightItem priceInsightItem = (PriceInsightItem) storefrontItem;
                    int iHashCode = priceInsightItem.getCardData().hashCode();
                    interfaceC3048aMo12172C.mo12271u(1709317430);
                    boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(iHashCode);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12283y || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O6 = C53513x2.m167685f(priceInsightItem.getCardData(), null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O6;
                    interfaceC3048aMo12172C.mo12262r();
                    if (priceInsightItem.getCardData().size() != StorefrontListItem$lambda$35(interfaceC53449i1).size()) {
                        List<InsightCardContentItem> cardData = priceInsightItem.getCardData();
                        if (cardData.isEmpty()) {
                            cardData = CollectionsKt.m123358t1(StorefrontListItem$lambda$35(interfaceC53449i1));
                            cardData.clear();
                        }
                        interfaceC53449i1.setValue(cardData);
                    }
                    interfaceC3048aMo12172C.mo12271u(1709340761);
                    Boolean shouldAddBottomPadding = priceInsightItem.getShouldAddBottomPadding();
                    Modifier modifierM7352o = shouldAddBottomPadding != null ? shouldAddBottomPadding.booleanValue() : false ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null) : Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12262r();
                    s73 s73Var = s73.f199653k;
                    Boolean boolIsFnFVersion = priceInsightItem.isFnFVersion();
                    C83579g.m263434e(s73Var, boolIsFnFVersion != null ? boolIsFnFVersion.booleanValue() : false, C76975c.m241308e(1543095509, true, new C126467(storefrontItem, modifierM7352o, function1, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else if (storefrontItem instanceof PersonalizedOffersRecommendationItem) {
                    interfaceC3048aMo12172C.mo12271u(1451505917);
                    interfaceC3048aMo12172C.mo12271u(1709391096);
                    boolean z18 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                    if (z18 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O7 = new StorefrontScreenKt$StorefrontListItem$8$1(storefrontItem, function1, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(storefrontItem, (Function2) objMo12199O7, interfaceC3048aMo12172C, 0);
                    C83579g.m263434e(s73.f199654l, ((PersonalizedOffersRecommendationItem) storefrontItem).isFnFVersion(), C76975c.m241308e(1792373910, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt.StorefrontListItem.9

                        /* compiled from: StorefrontScreen.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItem$9$1, reason: invalid class name */
                        public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ StorefrontItem $item;
                            final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;

                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(StorefrontItem storefrontItem, Function1<? super StorefrontAction, Unit> function1) {
                                this.$item = storefrontItem;
                                this.$onAction = function1;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1(Function1 function1, StorefrontItem storefrontItem, AbstractC4997p action) {
                                Intrinsics.checkNotNullParameter(action, "action");
                                function1.invoke(new OffersRecommendationAction(action));
                                String templateComponentId = ((PersonalizedOffersRecommendationItem) storefrontItem).getTemplateComponentId();
                                if (templateComponentId != null && ((action instanceof AbstractC4997p.a) || (action instanceof AbstractC4997p.e))) {
                                    function1.invoke(new TemplateComponentAdaptexSuccessAction(templateComponentId));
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
                                    C3049b.m12472S(-75851282, i14, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous>.<anonymous> (StorefrontScreen.kt:715)");
                                }
                                AbstractC76863d<OffersRecommendationsModuleQuery.Data> result = ((PersonalizedOffersRecommendationItem) this.$item).getResult();
                                boolean showStarIcon = ((PersonalizedOffersRecommendationItem) this.$item).getShowStarIcon();
                                interfaceC3048a.mo12271u(-943115670);
                                boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$item);
                                final Function1<StorefrontAction, Unit> function1 = this.$onAction;
                                final StorefrontItem storefrontItem = this.$item;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.bookings.storefront.z
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return StorefrontScreenKt.C126479.AnonymousClass1.invoke$lambda$2$lambda$1(function1, storefrontItem, (AbstractC4997p) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                C5012w0.m23748d(result, showStarIcon, (Function1) objMo12199O, interfaceC3048a, AbstractC76863d.f311893d, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a7, Integer num) {
                            invoke(interfaceC3048a7, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a7, int i25) {
                            if ((i25 & 3) == 2 && interfaceC3048a7.mo12229d()) {
                                interfaceC3048a7.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1792373910, i25, -1, "com.expedia.bookings.storefront.StorefrontListItem.<anonymous> (StorefrontScreen.kt:714)");
                            }
                            C33416e.f126056a.m99020b(C76975c.m241308e(-75851282, true, new AnonymousClass1(storefrontItem, function1), interfaceC3048a7, 54), interfaceC3048a7, (C33416e.f126058c << 3) | 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else if (storefrontItem instanceof LxActivityRecommendationsItem) {
                    interfaceC3048aMo12172C.mo12271u(1452984679);
                    C33416e.f126056a.m99020b(C76975c.m241308e(-1182920528, true, new C1264410(storefrontItem, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else if (storefrontItem instanceof SweepstakesBannerItem) {
                    interfaceC3048aMo12172C.mo12271u(1709471786);
                    C33416e.f126056a.m99020b(C76975c.m241308e(-933642127, true, new C1264511(storefrontItem, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048aMo12172C.mo12271u(1454796846);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                }
                blockComposer2 = blockComposer;
                interfaceC3048a2 = interfaceC3048a3;
            }
            MiscExtensionsKt.getExhaustive(Unit.f159932a);
            blockComposer3 = blockComposer2;
            interfaceC3048a4 = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                blockComposer3 = blockComposer2;
                interfaceC3048a4 = interfaceC3048a2;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a4.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StorefrontScreenKt.StorefrontListItem$lambda$40(storefrontItem, blockComposer3, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorefrontListItem$handleAction(Function1<? super StorefrontAction, Unit> function1, InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i1, PriceInsightActionType priceInsightActionType, int i14) {
        if (i14 < StorefrontListItem$lambda$35(interfaceC53449i1).size() && (StorefrontListItem$lambda$35(interfaceC53449i1).get(i14).getContent() instanceof AbstractC37071a.PriceInsightsCardContent)) {
            function1.invoke(new PriceInsightAction(StorefrontListItem$lambda$35(interfaceC53449i1).get(i14), priceInsightActionType));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$24$lambda$23(Function1 function1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke((StorefrontAction) it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$26$lambda$25(Function1 function1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke((StorefrontAction) it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$29$lambda$28(StorefrontItem storefrontItem, Function1 function1, boolean z14) {
        InterfaceC34928d action = ((MerchItem) storefrontItem).getTile().getAction();
        if (action != null) {
            function1.invoke(new MerchAction(action, z14));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$31$lambda$30(Function1 function1, StorefrontItem storefrontItem) {
        NavigateToTripsScreenAction action = ((TripsSectionItem) storefrontItem).getCard().getAction();
        Intrinsics.m123813h(action, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.StorefrontAction");
        function1.invoke((StorefrontAction) action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$33$lambda$32(Function1 function1, StorefrontItem storefrontItem) {
        ButtonListItem button = ((TripsSectionItem) storefrontItem).getButton();
        Intrinsics.m123812g(button);
        AppAction action = button.getAction();
        Intrinsics.m123813h(action, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.StorefrontAction");
        function1.invoke((StorefrontAction) action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InsightCardContentItem> StorefrontListItem$lambda$35(InterfaceC53449i1<List<InsightCardContentItem>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItem$lambda$40(StorefrontItem storefrontItem, BlockComposer blockComposer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        StorefrontListItem(storefrontItem, blockComposer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorefrontListItems(final StorefrontState storefrontState, final BlockComposer blockComposer, Function1<? super StorefrontAction, Unit> function1, final Function1<? super StorefrontAction, Unit> function12, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        final LazyListState lazyListState;
        Object obj;
        int i15;
        boolean z14;
        final Function1<? super StorefrontAction, Unit> function13 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(337344586);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(storefrontState) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(blockComposer) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 8339) == 8338 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(337344586, i16, -1, "com.expedia.bookings.storefront.StorefrontListItems (StorefrontScreen.kt:455)");
            }
            final List<StorefrontItem> listItems = storefrontState.getListItems();
            final int i17 = 50;
            if (storefrontState.getUseLazyColumn() || storefrontState.isVrboCatRecsSequence()) {
                interfaceC3048aMo12172C.mo12271u(982233567);
                LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
                Object[] objArr = new Object[0];
                interfaceC3048aMo12172C.mo12271u(1417158454);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.storefront.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorefrontScreenKt.StorefrontListItems$lambda$5$lambda$4();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O2 = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
                final CatRecsUIConfiguration c5818aM26303a = CatRecsUIConfiguration.INSTANCE.m26303a(null, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, storefrontPadding(Modifier.INSTANCE, 0, 0, interfaceC3048aMo12172C, 6, 3), interfaceC3048aMo12172C, 196608, 11);
                Modifier modifierM15206a = C3519q2.m15206a(modifier, HomeScreenTestingTags.TEST_TAG_LIST_VIEW_HOME_SCREEN);
                InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__12x, interfaceC3048aMo12172C, 0), 7, null);
                interfaceC3048aMo12172C.mo12271u(1417177662);
                int i18 = i16 & 896;
                boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(listItems) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(c5818aM26303a) | (i18 == 256) | interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    lazyListState = lazyListStateM7737c;
                    i15 = 256;
                    z14 = false;
                    obj = new Function1() { // from class: com.expedia.bookings.storefront.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return StorefrontScreenKt.StorefrontListItems$lambda$13$lambda$12(listItems, c5818aM26303a, interfaceC53449i1, function13, lazyListState, coroutineScope, blockComposer, (InterfaceC2252x) obj2);
                        }
                    };
                    function13 = function13;
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    lazyListState = lazyListStateM7737c;
                    obj = objMo12199O3;
                    i15 = 256;
                    z14 = false;
                }
                interfaceC3048aMo12172C.mo12262r();
                int i19 = i15;
                C2080b.m7739a(modifierM15206a, lazyListState, interfaceC2006f1M7342e, false, null, null, null, false, (Function1) obj, interfaceC3048aMo12172C, 0, 248);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                if (!lazyListState.isScrollInProgress()) {
                    Unit unit = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12271u(1417245462);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(listItems) | interfaceC3048aMo12172C.mo12268t(lazyListState) | (i18 == i19 ? true : z14);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                        final int i24 = 50;
                        objMo12199O4 = new Function1() { // from class: com.expedia.bookings.storefront.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return StorefrontScreenKt.StorefrontListItems$lambda$16$lambda$15(listItems, lazyListState, i24, function13, (C53423d0) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167423c(unit, (Function1) objMo12199O4, interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(985476012);
                final ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(ScrollKt.m6667f(Modifier.INSTANCE, scrollStateM6664c, false, null, false, 14, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), HomeScreenTestingTags.TEST_TAG_LIST_VIEW_HOME_SCREEN);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(44468202);
                for (StorefrontItem storefrontItem : storefrontState.getListItems()) {
                    interfaceC3048aMo12172C.mo12209T(504851713, storefrontItem.getId());
                    StorefrontListItem(storefrontItem, blockComposer, function13, interfaceC3048aMo12172C, i16 & 1008);
                    interfaceC3048aMo12172C.mo12219Y();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                if (!scrollStateM6664c.isScrollInProgress()) {
                    Unit unit2 = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12271u(1417285143);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(scrollStateM6664c) | ((i16 & 896) == 256);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: com.expedia.bookings.storefront.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return StorefrontScreenKt.StorefrontListItems$lambda$21$lambda$20(scrollStateM6664c, i17, function13, (C53423d0) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167423c(unit2, (Function1) objMo12199O5, interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return StorefrontScreenKt.StorefrontListItems$lambda$22(storefrontState, blockComposer, function13, function12, modifier, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItems$lambda$13$lambda$12(List list, CatRecsUIConfiguration c5818a, final InterfaceC53449i1 interfaceC53449i1, final Function1 function1, final LazyListState lazyListState, final InterfaceC84103o0 interfaceC84103o0, final BlockComposer blockComposer, InterfaceC2252x interfaceC2252x) {
        InterfaceC2252x LazyColumn = interfaceC2252x;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            final StorefrontItem storefrontItem = (StorefrontItem) obj;
            if (storefrontItem instanceof EmptyStickyHeaderItem) {
                InterfaceC2252x.m8445d(LazyColumn, ((EmptyStickyHeaderItem) storefrontItem).getId(), null, ComposableSingletons$StorefrontScreenKt.INSTANCE.m279922getLambda5$project_travelocityRelease(), 2, null);
            } else if (storefrontItem instanceof CategoricalRecommendationsItem) {
                C5821d.m26313j(interfaceC2252x, ((CategoricalRecommendationsItem) storefrontItem).getResult(), c5818a, new Function1() { // from class: com.expedia.bookings.storefront.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StorefrontScreenKt.StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$8(function1, (AbstractC7318s) obj2);
                    }
                }, StorefrontListItems$lambda$6(interfaceC53449i1), new Function2() { // from class: com.expedia.bookings.storefront.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return StorefrontScreenKt.StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$9(lazyListState, i14, interfaceC84103o0, interfaceC53449i1, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                    }
                }, new Function1() { // from class: com.expedia.bookings.storefront.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StorefrontScreenKt.StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$10(function1, (InterfaceC53526a) obj2);
                    }
                });
            } else {
                InterfaceC2252x.m8447f(interfaceC2252x, storefrontItem.getId(), null, C76975c.m241306c(1297408510, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItems$1$1$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i16) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i16 & 17) == 16 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1297408510, i16, -1, "com.expedia.bookings.storefront.StorefrontListItems.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorefrontScreen.kt:504)");
                        }
                        StorefrontScreenKt.StorefrontListItem(storefrontItem, blockComposer, function1, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 2, null);
                LazyColumn = interfaceC2252x;
                i14 = i15;
            }
            LazyColumn = interfaceC2252x;
            i14 = i15;
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$10(Function1 function1, InterfaceC53526a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CategoricalRecommendationsAction.Analytics(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$8(Function1 function1, AbstractC7318s action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CategoricalRecommendationsAction.Interaction(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItems$lambda$13$lambda$12$lambda$11$lambda$9(LazyListState lazyListState, int i14, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, int i15, int i16) {
        StorefrontListItems$lambda$7(interfaceC53449i1, i15);
        if (lazyListState.m7712n() > i14 + i16) {
            C84086k.m264625d(interfaceC84103o0, null, null, new StorefrontScreenKt$StorefrontListItems$1$1$1$2$1(lazyListState, i14, i16, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 StorefrontListItems$lambda$16$lambda$15(final List list, final LazyListState lazyListState, final int i14, final Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC53418c0() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItems$lambda$16$lambda$15$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                if ((!list.isEmpty() ? (int) ((lazyListState.m7712n() / (list.size() - lazyListState.m7718t().mo7673h().size())) * 100) : 0) > i14) {
                    function1.invoke(DuetSurveyAction.INSTANCE);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 StorefrontListItems$lambda$21$lambda$20(final ScrollState scrollState, final int i14, final Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC53418c0() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItems$lambda$21$lambda$20$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                if ((scrollState.m6677i() > 0 ? (scrollState.m6678j() * 100) / scrollState.m6677i() : 0) > i14) {
                    function1.invoke(DuetSurveyAction.INSTANCE);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontListItems$lambda$22(StorefrontState storefrontState, BlockComposer blockComposer, Function1 function1, Function1 function12, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        StorefrontListItems(storefrontState, blockComposer, function1, function12, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 StorefrontListItems$lambda$5$lambda$4() {
        return C53513x2.m167685f(0, null, 2, null);
    }

    private static final int StorefrontListItems$lambda$6(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    private static final void StorefrontListItems$lambda$7(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StorefrontScreen(@org.jetbrains.annotations.NotNull final com.expedia.bookings.storefront.StorefrontState r36, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5604i<? extends com.expedia.bookings.storefront.effect.StorefrontEffect> r37, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.template.block.composer.BlockComposer r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r39, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.StorefrontScreenKt.StorefrontScreen(com.expedia.bookings.storefront.StorefrontState, aw3.i, com.expedia.bookings.androidcommon.template.block.composer.BlockComposer, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontScreen$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorefrontScreen$lambda$3(StorefrontState storefrontState, InterfaceC5604i interfaceC5604i, BlockComposer blockComposer, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        StorefrontScreen(storefrontState, interfaceC5604i, blockComposer, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final Modifier storefrontPadding(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        interfaceC3048a.mo12271u(1504901702);
        if ((i17 & 1) != 0) {
            i14 = C18515R.dimen.spacing__6x;
        }
        if ((i17 & 2) != 0) {
            i15 = C18515R.dimen.spacing__6x;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1504901702, i16, -1, "com.expedia.bookings.storefront.storefrontPadding (StorefrontScreen.kt:782)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
        int i18 = (i16 >> 6) & 14;
        Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, C71327f.m223050a(i15, interfaceC3048a, i18), C71327f.m223050a(i14, interfaceC3048a, (i16 >> 3) & 14), C71327f.m223050a(i15, interfaceC3048a, i18), 0.0f, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }
}
