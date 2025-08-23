package com.expedia.cars.search;

import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.C13193R;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.AppliedFiltersKt;
import com.expedia.cars.components.CarMapAppBarKt;
import com.expedia.cars.components.CarMessagingCardKt;
import com.expedia.cars.components.CarOfferCardKt;
import com.expedia.cars.components.CarSrpMapViewKt;
import com.expedia.cars.components.DynamicTitleComponentKt;
import com.expedia.cars.components.ErrorScreenKt;
import com.expedia.cars.components.ErrorWithRecommendationsComponentKt;
import com.expedia.cars.components.LoadingContentKt;
import com.expedia.cars.components.MoreCarsDialogComponentKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.components.ZeroOrRecommendedListComponentKt;
import com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBannerKt;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.map.CarMapData;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultsEffect;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.SearchResultsScreenKt;
import com.expedia.cars.search.sponsoredcontent.CarInterstitialContainerKt;
import com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.GsonExtensionsKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import hz2.C33416e;
import iz2.InterfaceC35840b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ks2.C41703n;
import ma.AbstractC46506w0;
import md0.CustomerNotificationOptionalContextInput;
import md0.EnumC47048bv;
import md0.InsurTechComponentPlacementContextInput;
import md0.InsurTechComponentPlacementInput;
import md0.SelectedValueInput;
import md0.ak2;
import md0.mt0;
import md0.pe1;
import md0.xx1;
import md0.ze2;
import md0.zl2;
import nq2.EnumC55896a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;
import p427m7.C46343a;
import p579rl.C65665c;
import p579rl.C65668f;
import p579rl.CarsSearchResultsQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import p813zj.InsurtechPrimingCarListingCard;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;
import s72.UISPrimePageIdentity;
import sb3.AbstractC68185j;
import tl.CarAction;
import tl.CarAnalytics;
import tl.CarMessagingCard;
import tl.CarOfferCard;
import tl.CarsDialog;
import uv1.C76619x0;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.BrandResultsListingCarsAdFragment;
import z20.SponsoredContentBeacon;
import z20.SponsoredContentPlacement;
import z92.C86964k;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ak\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aå\u0001\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0001¢\u0006\u0004\b\r\u0010+\u001a\u009d\u0001\u0010.\u001a\u00020\u0006*\u00020,2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b.\u0010/\u001a1\u00105\u001a\u00020\u00062\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b5\u00106\u001a\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b9\u0010:\u001a\u0085\u0001\u0010C\u001a\u00020\u00062\u0006\u0010;\u001a\u00020$2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00172\b\u0010>\u001a\u0004\u0018\u00010=2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010?\u001a\u00020\n2\b\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010B\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\bC\u0010D\u001aU\u0010J\u001a\u00020\u00062\u0006\u0010;\u001a\u00020$2\u0006\u0010E\u001a\u00020%2\u0016\u0010H\u001a\u0012\u0012\u0004\u0012\u00020\u00050Fj\b\u0012\u0004\u0012\u00020\u0005`G2\u0006\u0010I\u001a\u00020\n2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\bJ\u0010K\u001ac\u0010P\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\bP\u0010Q\u001a#\u0010U\u001a\u00020T\"\b\b\u0000\u0010S*\u00020R*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0007¢\u0006\u0004\bU\u0010V\u001a3\u0010Y\u001a\u00020\u00062\u0006\u0010W\u001a\u00020T2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010X\u001a\u00020$H\u0007¢\u0006\u0004\bY\u0010Z¨\u0006_²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0018\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\nX\u008a\u0084\u0002²\u0006\u000e\u0010[\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u00020\\8\nX\u008a\u0084\u0002²\u0006\u000e\u0010^\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;", "carSponsoredContentViewModelImpl", "Lcom/expedia/cars/search/CarSearchResultsViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "onNavigate", "Lkotlin/Function0;", "onBackPressed", "", "openCalendarDialog", "openWeb", "SearchScreen", "(Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;Lcom/expedia/cars/search/CarSearchResultsViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "isLoading", "ShowLoader", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/search/CarSearchResultViewState;", "state", "Lm7/a;", "Lrl/g$j;", "results", "Law3/i;", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "effect", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "action", "Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "screenState", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModel", "Ly0/x;", "", "Lcom/expedia/cars/search/CarBRLResultsState;", "carsBrlStateMap", "Lcom/expedia/cars/common/CarsInteraction;", "interaction", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "(Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;Lcom/expedia/cars/search/CarSearchResultViewState;Lm7/a;Law3/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln0/i1;Lcom/expedia/cars/map/CarMapSharedViewModel;Ly0/x;Lkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/lazy/x;", "carBrlResultMap", "scrollableContent", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/cars/search/CarSearchResultViewState;Lm7/a;Ly0/x;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln0/i1;Lcom/expedia/cars/map/CarMapSharedViewModel;Lkotlin/jvm/functions/Function1;Ls72/s;)V", "Lma/w0;", "Lmd0/ub0;", "contextInput", "Liz2/b;", "linkAction", "CustomerNotificationComponent", "(Lma/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzj/f1$a;", "insurtechPrimingCarListingCard", "InsurtechPrimingCard", "(Lzj/f1$a;Landroidx/compose/runtime/a;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "card", "Lrl/c;", "offerCard", "enableRecommendationContentOnCSR", "Lcom/expedia/cars/data/CarSearchParamsData;", Navigation.NAV_PRIMARY_PARAMS, "isCaliforniaPriceEnabled", "CarListingCard", "(ILrl/g$j;Lrl/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLcom/expedia/cars/data/CarSearchParamsData;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "carBrlResult", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "availableBrandsFromSearchResults", "shouldFilterCarBrl", "BrandResultsListingCars", "(ILcom/expedia/cars/search/CarBRLResultsState;Ljava/util/HashSet;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "observeEffect", "(Lcom/expedia/cars/search/CarSearchResultsEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "T", "Landroidx/compose/foundation/lazy/LazyListState;", "rememberLazyListState", "(Lm7/a;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/LazyListState;", "listState", "carResultCount", "LastVisibleItemInCarResultList", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/a;I)V", "hasAnnounced", "Lcom/expedia/cars/map/CarMapData;", "mapData", "adjustmentItemCount", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt {

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$CustomerNotificationComponent$1 */
    public static final class C139431 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ AbstractC46506w0<CustomerNotificationOptionalContextInput> $contextInput;
        final /* synthetic */ Function1<InterfaceC35840b, Unit> $linkAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C139431(AbstractC46506w0<CustomerNotificationOptionalContextInput> abstractC46506w0, Function1<? super InterfaceC35840b, Unit> function1) {
            this.$contextInput = abstractC46506w0;
            this.$linkAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, InterfaceC35840b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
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
                C3049b.m12472S(-1778043179, i14, -1, "com.expedia.cars.search.CustomerNotificationComponent.<anonymous> (SearchResultsScreen.kt:530)");
            }
            pe1 pe1Var = pe1.f197710o;
            mt0 mt0Var = mt0.f195966h;
            ze2 ze2Var = ze2.f207567g;
            EnumC81214a enumC81214a = EnumC81214a.f335355e;
            EnumC76865f enumC76865f = EnumC76865f.f311914f;
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(this.$contextInput.m146515a());
            interfaceC3048a.mo12271u(-949434749);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$linkAction);
            final Function1<InterfaceC35840b, Unit> function1 = this.$linkAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.search.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt.C139431.invoke$lambda$1$lambda$0(function1, (InterfaceC35840b) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76619x0.m240019b(null, pe1Var, mt0Var, ze2Var, abstractC46506w0M146519c, enumC81214a, enumC76865f, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, 1772976, 0, 3969);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$3 */
    public static final class C139463 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarSponsoredContentViewModel $carSponsoredContentViewModelImpl;
        final /* synthetic */ InterfaceC53426d3<SnapshotStateMap<Integer, CarBRLResultsState>> $carsBrlStateMap$delegate;
        final /* synthetic */ View $context;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ Function1<Boolean, Unit> $openCalendarDialog;
        final /* synthetic */ Function1<String, Unit> $openWeb;
        final /* synthetic */ C46343a<CarsSearchResultsQuery.CarSearchListing> $results;
        final /* synthetic */ InterfaceC53426d3<CarSearchResultViewState> $state$delegate;
        final /* synthetic */ CarSearchResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C139463(CarSponsoredContentViewModel carSponsoredContentViewModel, C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a, CarSearchResultsViewModel carSearchResultsViewModel, Function1<? super String, Unit> function1, Function0<Unit> function0, Function1<? super Boolean, Unit> function12, Function1<? super String, Unit> function13, View view, InterfaceC53426d3<CarSearchResultViewState> interfaceC53426d3, InterfaceC53426d3<SnapshotStateMap<Integer, CarBRLResultsState>> interfaceC53426d32) {
            this.$carSponsoredContentViewModelImpl = carSponsoredContentViewModel;
            this.$results = c46343a;
            this.$viewModel = carSearchResultsViewModel;
            this.$onNavigate = function1;
            this.$onBackPressed = function0;
            this.$openCalendarDialog = function12;
            this.$openWeb = function13;
            this.$context = view;
            this.$state$delegate = interfaceC53426d3;
            this.$carsBrlStateMap$delegate = interfaceC53426d32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CarSearchResultsViewModel carSearchResultsViewModel, View view, CarsInteraction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Intrinsics.m123813h(carSearchResultsViewModel, "null cannot be cast to non-null type com.expedia.cars.search.CarSearchResultsViewModelImpl");
            ((CarSearchResultsViewModelImpl) carSearchResultsViewModel).initiateSaveOnCarsEffect(view, it);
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
                C3049b.m12472S(-1485502811, i14, -1, "com.expedia.cars.search.SearchScreen.<anonymous> (SearchResultsScreen.kt:142)");
            }
            CarSponsoredContentViewModel carSponsoredContentViewModel = this.$carSponsoredContentViewModelImpl;
            CarSearchResultViewState carSearchResultViewStateSearchScreen$lambda$0 = SearchResultsScreenKt.SearchScreen$lambda$0(this.$state$delegate);
            C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a = this.$results;
            InterfaceC5604i<CarSearchResultsEffect> effect = this.$viewModel.getEffect();
            Function1<CarSearchResultsEvent, Unit> action = this.$viewModel.getAction();
            Function1<String, Unit> function1 = this.$onNavigate;
            Function0<Unit> function0 = this.$onBackPressed;
            Function1<Boolean, Unit> function12 = this.$openCalendarDialog;
            Function1<String, Unit> function13 = this.$openWeb;
            InterfaceC53449i1<ViewType> currentScreen = this.$viewModel.getCurrentScreen();
            CarMapSharedViewModel carsMapSharedViewModel = this.$viewModel.getCarsMapSharedViewModel();
            SnapshotStateMap snapshotStateMapSearchScreen$lambda$1 = SearchResultsScreenKt.SearchScreen$lambda$1(this.$carsBrlStateMap$delegate);
            interfaceC3048a.mo12271u(374912537);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12203Q(this.$context);
            final CarSearchResultsViewModel carSearchResultsViewModel = this.$viewModel;
            final View view = this.$context;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.search.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt.C139463.invoke$lambda$1$lambda$0(carSearchResultsViewModel, view, (CarsInteraction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            SearchResultsScreenKt.SearchScreen(carSponsoredContentViewModel, carSearchResultViewStateSearchScreen$lambda$0, c46343a, effect, action, function1, function0, function12, function13, currentScreen, carsMapSharedViewModel, snapshotStateMapSearchScreen$lambda$1, (Function1) objMo12199O, this.$viewModel.getPageIdentity(), interfaceC3048a, C46343a.f185816h << 6, UISPrimePageIdentity.f272094d << 9, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$6 */
    public static final class C139486 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ CarMapSharedViewModel $carsMapSharedViewModel;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ Function1<Boolean, Unit> $openCalendarDialog;
        final /* synthetic */ InterfaceC53449i1<Boolean> $progressBarVisibilityState;
        final /* synthetic */ InterfaceC53449i1<ViewType> $screenState;
        final /* synthetic */ CarSearchResultViewState $state;

        /* compiled from: SearchResultsScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$6$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ViewType.values().length];
                try {
                    iArr[ViewType.SRP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ViewType.MAP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C139486(InterfaceC53449i1<ViewType> interfaceC53449i1, CarSearchResultViewState carSearchResultViewState, InterfaceC53449i1<Boolean> interfaceC53449i12, Function1<? super String, Unit> function1, Function1<? super CarSearchResultsEvent, Unit> function12, Function1<? super Boolean, Unit> function13, Function0<Unit> function0, CarMapSharedViewModel carMapSharedViewModel) {
            this.$screenState = interfaceC53449i1;
            this.$state = carSearchResultViewState;
            this.$progressBarVisibilityState = interfaceC53449i12;
            this.$onNavigate = function1;
            this.$action = function12;
            this.$openCalendarDialog = function13;
            this.$onBackPressed = function0;
            this.$carsMapSharedViewModel = carMapSharedViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            function1.invoke(screen);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, CarSearchResultViewState carSearchResultViewState, boolean z14) {
            function1.invoke(new CarSearchResultsEvent.UpdateDropOffCheckBox(!carSearchResultViewState.isDropOffSameAsPickup()));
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
                C3049b.m12472S(2036422491, i14, -1, "com.expedia.cars.search.SearchScreen.<anonymous> (SearchResultsScreen.kt:218)");
            }
            int i15 = WhenMappings.$EnumSwitchMapping$0[this.$screenState.getValue().ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(-1260246544);
                CarSearchParamsData primaryParams = this.$state.getPrimaryParams();
                boolean fareFinderState = this.$state.getFareFinderState();
                CarsErrorContent error = this.$state.getError();
                FieldErrors fieldError = error != null ? error.getFieldError() : null;
                boolean zIsLoading = this.$state.isLoading();
                boolean zIsDropOffSameAsPickup = this.$state.isDropOffSameAsPickup();
                boolean showCloseButton = this.$state.getShowCloseButton();
                EnumC55896a searchEditClickType = this.$state.getSearchEditClickType();
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$progressBarVisibilityState;
                interfaceC3048a.mo12271u(374996561);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$onNavigate);
                final Function1<String, Unit> function1 = this.$onNavigate;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.search.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsScreenKt.C139486.invoke$lambda$1$lambda$0(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                Function1<CarSearchResultsEvent, Unit> function13 = this.$action;
                Function1<Boolean, Unit> function14 = this.$openCalendarDialog;
                Function0<Unit> function0 = this.$onBackPressed;
                interfaceC3048a.mo12271u(375013682);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$action) | interfaceC3048a.mo12268t(this.$state);
                final Function1<CarSearchResultsEvent, Unit> function15 = this.$action;
                final CarSearchResultViewState carSearchResultViewState = this.$state;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.search.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsScreenKt.C139486.invoke$lambda$3$lambda$2(function15, carSearchResultViewState, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                ToolBarKt.CarsSearchAppBar(interfaceC53449i1, primaryParams, function12, fareFinderState, function13, function14, function0, fieldError, zIsLoading, zIsDropOffSameAsPickup, showCloseButton, searchEditClickType, (Function1) objMo12199O2, interfaceC3048a, 0, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 2) {
                    interfaceC3048a.mo12271u(374986699);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(375019576);
                CarMapAppBarKt.CarMapAppBar(this.$carsMapSharedViewModel, this.$screenState, this.$action, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$8 */
    public static final class C139508 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ CarSponsoredContentViewModel $carSponsoredContentViewModelImpl;
        final /* synthetic */ SnapshotStateMap<Integer, CarBRLResultsState> $carsBrlStateMap;
        final /* synthetic */ CarMapSharedViewModel $carsMapSharedViewModel;
        final /* synthetic */ Function1<CarsInteraction, Unit> $interaction;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ UISPrimePageIdentity $pageIdentity;
        final /* synthetic */ InterfaceC53449i1<Boolean> $progressBarVisibilityState;
        final /* synthetic */ C46343a<CarsSearchResultsQuery.CarSearchListing> $results;
        final /* synthetic */ InterfaceC53449i1<ViewType> $screenState;
        final /* synthetic */ CarSearchResultViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C139508(InterfaceC53449i1<ViewType> interfaceC53449i1, CarSearchResultViewState carSearchResultViewState, Function1<? super CarSearchResultsEvent, Unit> function1, CarMapSharedViewModel carMapSharedViewModel, C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a, CarSponsoredContentViewModel carSponsoredContentViewModel, SnapshotStateMap<Integer, CarBRLResultsState> snapshotStateMap, Function1<? super String, Unit> function12, Function1<? super CarsInteraction, Unit> function13, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.$screenState = interfaceC53449i1;
            this.$state = carSearchResultViewState;
            this.$action = function1;
            this.$carsMapSharedViewModel = carMapSharedViewModel;
            this.$results = c46343a;
            this.$carSponsoredContentViewModelImpl = carSponsoredContentViewModel;
            this.$carsBrlStateMap = snapshotStateMap;
            this.$onNavigate = function12;
            this.$interaction = function13;
            this.$pageIdentity = uISPrimePageIdentity;
            this.$progressBarVisibilityState = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CarSearchResultViewState carSearchResultViewState, C46343a c46343a, SnapshotStateMap snapshotStateMap, Function1 function1, Function1 function12, InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, Function1 function13, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            SearchResultsScreenKt.scrollableContent(LazyColumn, carSearchResultViewState, c46343a, snapshotStateMap, function1, function12, interfaceC53449i1, carMapSharedViewModel, function13, uISPrimePageIdentity);
            return Unit.f159932a;
        }

        private static final CarMapData invoke$lambda$4(InterfaceC53426d3<CarMapData> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            CarSearchResultViewState carSearchResultViewState;
            C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a;
            Function1<CarSearchResultsEvent, Unit> function1;
            LazyListState lazyListState;
            InterfaceC3048a interfaceC3048a2;
            InterfaceC3048a interfaceC3048a3;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1269758420, i15, -1, "com.expedia.cars.search.SearchScreen.<anonymous> (SearchResultsScreen.kt:266)");
            }
            if (this.$screenState.getValue() == ViewType.SRP) {
                interfaceC3048a.mo12271u(-1257820515);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7347j = C1998d1.m7347j(companion, padding);
                final CarSearchResultViewState carSearchResultViewState2 = this.$state;
                final Function1<CarSearchResultsEvent, Unit> function12 = this.$action;
                final C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a2 = this.$results;
                final CarSponsoredContentViewModel carSponsoredContentViewModel = this.$carSponsoredContentViewModelImpl;
                final SnapshotStateMap<Integer, CarBRLResultsState> snapshotStateMap = this.$carsBrlStateMap;
                final Function1<String, Unit> function13 = this.$onNavigate;
                final InterfaceC53449i1<ViewType> interfaceC53449i1 = this.$screenState;
                final CarMapSharedViewModel carMapSharedViewModel = this.$carsMapSharedViewModel;
                final Function1<CarsInteraction, Unit> function14 = this.$interaction;
                final UISPrimePageIdentity uISPrimePageIdentity = this.$pageIdentity;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$progressBarVisibilityState;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                if (carSearchResultViewState2.getError() == null || carSearchResultViewState2.getError().getFieldError() != null) {
                    interfaceC3048a.mo12271u(-1467890195);
                    LazyListState lazyListStateRememberLazyListState = SearchResultsScreenKt.rememberLazyListState(c46343a2, interfaceC3048a, C46343a.f185816h);
                    if (carSearchResultViewState2.isLoading()) {
                        interfaceC3048a.mo12271u(-1467824754);
                        if (carSponsoredContentViewModel.getShowInterstitialAd() && carSponsoredContentViewModel.getIsInitialSearch() && carSearchResultViewState2.getPrimaryParams() != null) {
                            interfaceC3048a.mo12271u(-1467641482);
                            kotlin.Function0.m31516e(C76975c.m241308e(-1934825879, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$8$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1934825879, i16, -1, "com.expedia.cars.search.SearchScreen.<anonymous>.<anonymous>.<anonymous> (SearchResultsScreen.kt:292)");
                                    }
                                    CarSearchParamsData primaryParams = carSearchResultViewState2.getPrimaryParams();
                                    CarSponsoredContentViewModel carSponsoredContentViewModel2 = carSponsoredContentViewModel;
                                    final InterfaceC53449i1<Boolean> interfaceC53449i13 = interfaceC53449i12;
                                    CarInterstitialContainerKt.CarInterstitialContainer(primaryParams, carSponsoredContentViewModel2, C76975c.m241308e(-1773731399, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$8$1$1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a5, int i17) {
                                            if ((i17 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                                interfaceC3048a5.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(-1773731399, i17, -1, "com.expedia.cars.search.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsScreen.kt:296)");
                                            }
                                            interfaceC53449i13.setValue(Boolean.FALSE);
                                            LoadingContentKt.CarLoadingScreen(interfaceC3048a5, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a4, 54), interfaceC3048a4, 384);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a, 54), interfaceC3048a, 6);
                            carSponsoredContentViewModel.updateInitialSearch(false);
                            interfaceC3048a.mo12262r();
                        } else {
                            interfaceC3048a.mo12271u(-1466991288);
                            LoadingContentKt.CarLoadingScreen(interfaceC3048a, 0);
                            interfaceC3048a.mo12262r();
                        }
                        interfaceC3048a.mo12262r();
                        interfaceC3048a2 = interfaceC3048a;
                        lazyListState = lazyListStateRememberLazyListState;
                        function1 = function12;
                        carSearchResultViewState = carSearchResultViewState2;
                        c46343a = c46343a2;
                    } else {
                        interfaceC3048a.mo12271u(-1466843077);
                        InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                        Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                        interfaceC3048a.mo12271u(1753805594);
                        boolean zMo12268t = interfaceC3048a.mo12268t(carSearchResultViewState2) | interfaceC3048a.mo12203Q(c46343a2) | interfaceC3048a.mo12268t(snapshotStateMap) | interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12268t(function13) | interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12203Q(carMapSharedViewModel) | interfaceC3048a.mo12268t(function14) | interfaceC3048a.mo12203Q(uISPrimePageIdentity);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            Function1 function15 = new Function1() { // from class: com.expedia.cars.search.r0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SearchResultsScreenKt.C139508.invoke$lambda$2$lambda$1$lambda$0(carSearchResultViewState2, c46343a2, snapshotStateMap, function12, function13, interfaceC53449i1, carMapSharedViewModel, function14, uISPrimePageIdentity, (InterfaceC2252x) obj);
                                }
                            };
                            carSearchResultViewState = carSearchResultViewState2;
                            c46343a = c46343a2;
                            function1 = function12;
                            interfaceC3048a.mo12187I(function15);
                            objMo12199O = function15;
                        } else {
                            function1 = function12;
                            carSearchResultViewState = carSearchResultViewState2;
                            c46343a = c46343a2;
                        }
                        interfaceC3048a.mo12262r();
                        lazyListState = lazyListStateRememberLazyListState;
                        C2080b.m7739a(modifierM7571f, lazyListState, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 6, 248);
                        interfaceC3048a2 = interfaceC3048a;
                        interfaceC3048a2.mo12262r();
                    }
                    if (carSearchResultViewState.getFareFinderState() && ((lazyListState.isScrollInProgress() || carSearchResultViewState.isLoading()) && carSearchResultViewState.getData() != null)) {
                        function1.invoke(new CarSearchResultsEvent.UpdateFareFinderState(false, true, false, 4, null));
                    }
                    if (carSearchResultViewState.isSponsoredContentLazyLoadEnabled() && c46343a.m145986g() > 0) {
                        SearchResultsScreenKt.LastVisibleItemInCarResultList(lazyListState, function1, c46343a.m145986g(), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1753743041);
                    if (carSearchResultViewState2.getEnableRecommendationContentOnCSR()) {
                        interfaceC3048a.mo12271u(-1468508273);
                        ErrorWithRecommendationsComponentKt.ErrorWithRecommendationsComponent(function12, carSearchResultViewState2, interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                        interfaceC3048a3 = interfaceC3048a;
                    } else {
                        interfaceC3048a.mo12271u(-1468305130);
                        ErrorScreenKt.ErrorScreen(carSearchResultViewState2.getError(), carSearchResultViewState2.getFareFinderState(), function12, false, null, interfaceC3048a, 3072, 16);
                        interfaceC3048a3 = interfaceC3048a;
                        interfaceC3048a3.mo12262r();
                    }
                    interfaceC3048a3.mo12262r();
                    interfaceC3048a2 = interfaceC3048a3;
                }
                interfaceC3048a2.mo12244l();
                if (this.$state.getMoreCarsDialog().getShow() && this.$state.getMoreCarsDialog().getCarsDialog() != null) {
                    MoreCarsDialogComponentKt.MoreCarsDialogComponent(this.$state.getMoreCarsDialog().getCarsDialog(), this.$action, interfaceC3048a2, CarsDialog.f295235i);
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1254000416);
                interfaceC3048a.mo12271u(375190968);
                CarMapSharedViewModel carMapSharedViewModel2 = this.$carsMapSharedViewModel;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = carMapSharedViewModel2.getMapData();
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                CarSrpMapViewKt.CarSrpMapView(this.$screenState, this.$carsMapSharedViewModel, invoke$lambda$4((InterfaceC53426d3) objMo12199O2), this.$state.isCaliforniaPriceEnabled(), this.$action, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188796A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188829r.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47048bv.f188831t.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47048bv.f188809N.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.SearchResultsScreenKt$observeEffect$1", m123675f = "SearchResultsScreen.kt", m123676l = {702}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$observeEffect$1 */
    public static final class C139521 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ CarSearchResultsEffect $effect;
        final /* synthetic */ C2749h3 $snackBarHostState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C139521(C2749h3 c2749h3, CarSearchResultsEffect carSearchResultsEffect, Function1<? super CarSearchResultsEvent, Unit> function1, Continuation<? super C139521> continuation) {
            super(2, continuation);
            this.$snackBarHostState = c2749h3;
            this.$effect = carSearchResultsEffect;
            this.$action = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139521(this.$snackBarHostState, this.$effect, this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C139521 c139521;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.$snackBarHostState;
                String message = ((CarSearchResultsEffect.UserInactivityToast) this.$effect).getMessage();
                this.label = 1;
                c139521 = this;
                if (C2749h3.m10859e(c2749h3, message, null, null, c139521, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                c139521 = this;
            }
            c139521.$action.invoke(CarSearchResultsEvent.Refresh.INSTANCE);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139521) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$scrollableContent$1 */
    public static final class C139531 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarSearchResultViewState $state;

        public C139531(CarSearchResultViewState carSearchResultViewState) {
            this.$state = carSearchResultViewState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC35840b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1957822168, i14, -1, "com.expedia.cars.search.scrollableContent.<anonymous> (SearchResultsScreen.kt:378)");
            }
            CarSearchResultViewState carSearchResultViewState = this.$state;
            try {
                Result.Companion companion = Result.INSTANCE;
                AbstractC46506w0<CustomerNotificationOptionalContextInput> customerNotificationOptionalContextInput = carSearchResultViewState.getCustomerNotificationOptionalContextInput();
                interfaceC3048a.mo12271u(1889307445);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.search.s0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsScreenKt.C139531.invoke$lambda$2$lambda$1$lambda$0((InterfaceC35840b) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                SearchResultsScreenKt.CustomerNotificationComponent(customerNotificationOptionalContextInput, (Function1) objMo12199O, interfaceC3048a, 48);
                Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m122974b(ResultKt.m122983a(th4));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.SearchResultsScreenKt$scrollableContent$6 */
    public static final class C139566 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ UISPrimePageIdentity $pageIdentity;
        final /* synthetic */ CarSearchResultViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C139566(CarSearchResultViewState carSearchResultViewState, Function1<? super CarSearchResultsEvent, Unit> function1, UISPrimePageIdentity uISPrimePageIdentity) {
            this.$state = carSearchResultViewState;
            this.$action = function1;
            this.$pageIdentity = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(Function1 function1, CarAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function1.invoke(new CarSearchResultsEvent.HandleAction(action, null, 2, null));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(Function1 function1, OneKeyEvents action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function1.invoke(new CarSearchResultsEvent.OneKey(action));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Object next;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(item) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1928582083, i15, -1, "com.expedia.cars.search.scrollableContent.<anonymous> (SearchResultsScreen.kt:449)");
            }
            List<SelectedValueInput> listM146515a = this.$state.getShoppingSearchCriteriaInput().m150482g().m146515a();
            String value = null;
            if (listM146515a != null) {
                Iterator<T> it = listM146515a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), "useRewards")) {
                            break;
                        }
                    }
                }
                SelectedValueInput selectedValueInput = (SelectedValueInput) next;
                if (selectedValueInput != null) {
                    value = selectedValueInput.getValue();
                }
            }
            boolean zM123810e = Intrinsics.m123810e(value, ShoppingSearchCriteria.APPLY_REWARD_VALUE);
            CarSearchResultViewState carSearchResultViewState = this.$state;
            final Function1<CarSearchResultsEvent, Unit> function1 = this.$action;
            UISPrimePageIdentity uISPrimePageIdentity = this.$pageIdentity;
            try {
                Result.Companion companion = Result.INSTANCE;
                zl2 zl2Var = zl2.f207722r;
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null);
                ak2 packageType = carSearchResultViewState.getPackageType();
                interfaceC3048a.mo12271u(1889438566);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.search.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsScreenKt.C139566.invoke$lambda$5$lambda$2$lambda$1(function1, (CarAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1889443593);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.search.x0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsScreenKt.C139566.invoke$lambda$5$lambda$4$lambda$3(function1, (OneKeyEvents) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                CarsOneKeyLoyaltyBannerKt.CarsOneKeyLoyaltyBanner(modifierM7352o, zM123810e, zl2Var, packageType, function12, (Function1) objMo12199O2, uISPrimePageIdentity, interfaceC3048a, (UISPrimePageIdentity.f272094d << 18) | 384, 0);
                Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m122974b(ResultKt.m122983a(th4));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BrandResultsListingCars(final int r22, @org.jetbrains.annotations.NotNull final com.expedia.cars.search.CarBRLResultsState r23, @org.jetbrains.annotations.NotNull final java.util.HashSet<java.lang.String> r24, final boolean r25, kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.SearchResultsScreenKt.BrandResultsListingCars(int, com.expedia.cars.search.CarBRLResultsState, java.util.HashSet, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$24$lambda$23(CarSearchResultsEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$25(int i14, CarBRLResultsState carBRLResultsState, HashSet hashSet, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        BrandResultsListingCars(i14, carBRLResultsState, hashSet, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$26(int i14, CarBRLResultsState carBRLResultsState, HashSet hashSet, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        BrandResultsListingCars(i14, carBRLResultsState, hashSet, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$28$lambda$27(Function1 function1, int i14, String str, CarBRLResultsState carBRLResultsState, List list) {
        function1.invoke(new CarSearchResultsEvent.SponsoredAdClick(i14, str, carBRLResultsState.getCarsFragment()));
        function1.invoke(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput(Constants.SELVEN, str), null, ShoppingCriteriaUpdateType.ADDED, null, 10, null));
        function1.invoke(new CarSearchResultsEvent.FireImpressions(list));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$32$lambda$31(CarBRLResultsState carBRLResultsState, Function1 function1) {
        SponsoredContentBeacon sponsoredContentBeacon;
        List<String> listM272005a;
        BrandResultsListingCarsAdFragment.Beacons beacons = carBRLResultsState.getCarsFragment().getBeacons();
        if (beacons != null && (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) != null && (listM272005a = sponsoredContentBeacon.m272005a()) != null) {
            function1.invoke(new CarSearchResultsEvent.FireImpressions(listM272005a));
        }
        function1.invoke(new CarSearchResultsEvent.SendAnalytics(AnalyticsExtensionsKt.toCarAnalytics(carBRLResultsState.getCarsFragment().getImpressionAnalytics().getClientSideIncludeURLsAnalytics().getClientSideAnalytics())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandResultsListingCars$lambda$33(int i14, CarBRLResultsState carBRLResultsState, HashSet hashSet, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        BrandResultsListingCars(i14, carBRLResultsState, hashSet, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void CarListingCard(final int i14, CarsSearchResultsQuery.CarSearchListing carSearchListing, final C65665c c65665c, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, @NotNull final Function1<? super String, Unit> onNavigate, final boolean z14, final CarSearchParamsData carSearchParamsData, boolean z15, @NotNull final Function1<? super CarsInteraction, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        boolean z16;
        CarsSearchResultsQuery.CarSearchListing carSearchListing2;
        int i19;
        int i24;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(145172728);
        if ((i16 & 1) != 0) {
            i18 = i15 | 6;
            i17 = i14;
        } else {
            i17 = i14;
            if ((i15 & 6) == 0) {
                i18 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
            } else {
                i18 = i15;
            }
        }
        int i25 = i16 & 2;
        if (i25 != 0) {
            i18 |= 48;
        } else if ((i15 & 48) == 0) {
            i18 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carSearchListing) : interfaceC3048aMo12172C.mo12203Q(carSearchListing) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i18 |= 384;
        } else if ((i15 & 384) == 0) {
            i18 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c65665c) : interfaceC3048aMo12172C.mo12203Q(c65665c) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i18 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i18 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 32) != 0) {
            i18 |= 196608;
        } else if ((i15 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((i16 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i15 & 1572864) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(carSearchParamsData) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i26 = i16 & 128;
        if (i26 != 0) {
            i18 |= 12582912;
            z16 = z15;
        } else {
            z16 = z15;
            if ((i15 & 12582912) == 0) {
                i18 |= interfaceC3048aMo12172C.mo12274v(z16) ? 8388608 : 4194304;
            }
        }
        if ((i16 & 256) != 0) {
            i18 |= 100663296;
        } else if ((i15 & 100663296) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 67108864 : 33554432;
        }
        int i27 = i18;
        if ((38347923 & i27) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            carSearchListing2 = carSearchListing;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            carSearchListing2 = i25 != 0 ? null : carSearchListing;
            if (i26 != 0) {
                z16 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(145172728, i27, -1, "com.expedia.cars.search.CarListingCard (SearchResultsScreen.kt:575)");
            }
            CarOfferCard carOfferCard = carSearchListing2 != null ? carSearchListing2.getCarOfferCard() : null;
            interfaceC3048aMo12172C.mo12271u(-1371063734);
            if (carOfferCard == null) {
                i24 = i27;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i19 = 0;
            } else {
                interfaceC3048aMo12172C.mo12271u(1216036308);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carSearchParamsData) | ((i27 & 57344) == 16384) | ((i27 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function4() { // from class: com.expedia.cars.search.j0
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return SearchResultsScreenKt.CarListingCard$lambda$19$lambda$18$lambda$17(carSearchParamsData, onNavigate, action, (CarOfferCard.InfositeURL) obj, (CarAnalytics) obj2, (String) obj3, (String) obj4);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function4 function4 = (Function4) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                int i28 = i27 >> 9;
                i19 = 0;
                CarOfferCardKt.CarOfferCard(null, i17, carOfferCard, function4, z16, interaction, interfaceC3048aMo12172C, ((i27 << 3) & 112) | (CarOfferCard.f294343t << 6) | (i28 & 57344) | (i28 & 458752), 1);
                i24 = i27;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            CarMessagingCard carMessagingCard = carSearchListing2 != null ? carSearchListing2.getCarMessagingCard() : null;
            interfaceC3048a2.mo12271u(-1371022239);
            if (carMessagingCard != null) {
                if (!z14 || carMessagingCard.m230047b() == null) {
                    interfaceC3048a2.mo12271u(-956107676);
                    CarMessagingCardKt.CarMessagingCard(null, carMessagingCard, action, interfaceC3048a2, (CarMessagingCard.f294852o << 3) | ((i24 >> 3) & 896), 1);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-956301178);
                    ZeroOrRecommendedListComponentKt.ZeroOrLimitedRecommendedListComponent(action, null, carMessagingCard.m230047b(), interfaceC3048a2, (i24 >> 9) & 14, 2);
                    interfaceC3048a2.mo12262r();
                }
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, i19);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            InsurtechPrimingCarListingCard insurtechPrimingCarListingCard = carSearchListing2 != null ? carSearchListing2.getInsurtechPrimingCarListingCard() : null;
            if (insurtechPrimingCarListingCard != null) {
                InsurtechPrimingCard(insurtechPrimingCarListingCard.getPlacement(), interfaceC3048a2, i19);
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, i19);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z17 = z16;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final CarsSearchResultsQuery.CarSearchListing carSearchListing3 = carSearchListing2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2(i14, carSearchListing3, c65665c, action, onNavigate, z14, carSearchParamsData, z17, interaction, i15, i16) { // from class: com.expedia.cars.search.k0

                /* renamed from: d */
                public final /* synthetic */ int f51281d;

                /* renamed from: e */
                public final /* synthetic */ CarsSearchResultsQuery.CarSearchListing f51282e;

                /* renamed from: f */
                public final /* synthetic */ Function1 f51283f;

                /* renamed from: g */
                public final /* synthetic */ Function1 f51284g;

                /* renamed from: h */
                public final /* synthetic */ boolean f51285h;

                /* renamed from: i */
                public final /* synthetic */ CarSearchParamsData f51286i;

                /* renamed from: j */
                public final /* synthetic */ boolean f51287j;

                /* renamed from: k */
                public final /* synthetic */ Function1 f51288k;

                /* renamed from: l */
                public final /* synthetic */ int f51289l;

                /* renamed from: m */
                public final /* synthetic */ int f51290m;

                {
                    this.f51283f = action;
                    this.f51284g = onNavigate;
                    this.f51285h = z14;
                    this.f51286i = carSearchParamsData;
                    this.f51287j = z17;
                    this.f51288k = interaction;
                    this.f51289l = i15;
                    this.f51290m = i16;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.CarListingCard$lambda$22(this.f51281d, this.f51282e, null, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarListingCard$lambda$19$lambda$18$lambda$17(CarSearchParamsData carSearchParamsData, Function1 function1, Function1 function12, CarOfferCard.InfositeURL infoSiteURL, CarAnalytics carAnalytics, String offerToken, String str) {
        Intrinsics.checkNotNullParameter(infoSiteURL, "infoSiteURL");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        String strEncode = StringExtensionsKt.encode(GsonExtensionsKt.toJsonString(infoSiteURL));
        if (StringsKt.m130301U(strEncode, CarConstants.DROPOFF_KEY, false, 2, null)) {
            if (carSearchParamsData != null) {
                function1.invoke(Screen.DropOffSelection.INSTANCE.createRoute(strEncode, StringExtensionsKt.encode(GsonExtensionsKt.toJsonString(carSearchParamsData))));
            }
        } else if (str == null || offerToken.length() <= 0) {
            function1.invoke(Screen.CarDetail.INSTANCE.createRoute(StringExtensionsKt.encode(infoSiteURL.getRelativePath())));
        } else {
            function1.invoke(Screen.PackageCheckout.INSTANCE.createRoute(offerToken, str));
        }
        if (carAnalytics != null) {
            function12.invoke(new CarSearchResultsEvent.SendAnalytics(carAnalytics));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarListingCard$lambda$22(int i14, CarsSearchResultsQuery.CarSearchListing carSearchListing, C65665c c65665c, Function1 function1, Function1 function12, boolean z14, CarSearchParamsData carSearchParamsData, boolean z15, Function1 function13, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        CarListingCard(i14, carSearchListing, c65665c, function1, function12, z14, carSearchParamsData, z15, function13, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void CustomerNotificationComponent(@NotNull final AbstractC46506w0<CustomerNotificationOptionalContextInput> contextInput, @NotNull final Function1<? super InterfaceC35840b, Unit> linkAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-315080323);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(linkAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-315080323, i15, -1, "com.expedia.cars.search.CustomerNotificationComponent (SearchResultsScreen.kt:528)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(-1778043179, true, new C139431(contextInput, linkAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.CustomerNotificationComponent$lambda$13(contextInput, linkAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerNotificationComponent$lambda$13(AbstractC46506w0 abstractC46506w0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CustomerNotificationComponent(abstractC46506w0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void InsurtechPrimingCard(@NotNull final InsurtechPrimingCarListingCard.Placement insurtechPrimingCarListingCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(insurtechPrimingCarListingCard, "insurtechPrimingCarListingCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1232174678);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechPrimingCarListingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1232174678, i15, -1, "com.expedia.cars.search.InsurtechPrimingCard (SearchResultsScreen.kt:545)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(210925067, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt.InsurtechPrimingCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(210925067, i16, -1, "com.expedia.cars.search.InsurtechPrimingCard.<anonymous> (SearchResultsScreen.kt:547)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final InsurtechPrimingCarListingCard.Placement placement = insurtechPrimingCarListingCard;
                    c33416e.m99020b(C76975c.m241308e(-1146428573, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt.InsurtechPrimingCard.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1146428573, i17, -1, "com.expedia.cars.search.InsurtechPrimingCard.<anonymous>.<anonymous> (SearchResultsScreen.kt:548)");
                            }
                            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                            xx1 lob = placement.getPlacementContext().getLob();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            C86964k.m272944b(null, new InsurTechComponentPlacementInput(new InsurTechComponentPlacementContextInput(lob, companion.m146518b(placement.getPlacementContext().getPackageType()), placement.getPlacementContext().getPath(), companion.m146518b(placement.getPlacementContext().getPlacement())), null, null, 6, null), null, null, null, false, null, null, null, modifierM7573h, interfaceC3048a3, 805306368, 509);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.InsurtechPrimingCard$lambda$14(insurtechPrimingCarListingCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsurtechPrimingCard$lambda$14(InsurtechPrimingCarListingCard.Placement placement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        InsurtechPrimingCard(placement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void LastVisibleItemInCarResultList(@NotNull final LazyListState listState, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1309728156);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(listState) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1309728156, i16, -1, "com.expedia.cars.search.LastVisibleItemInCarResultList (SearchResultsScreen.kt:726)");
            }
            interfaceC3048aMo12172C.mo12271u(-780556474);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-780549064);
            int i17 = i16 & 14;
            boolean z14 = ((i16 & 896) == 256) | (i17 == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new SearchResultsScreenKt$LastVisibleItemInCarResultList$1$1(listState, i14, interfaceC53434f1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-780544682);
            boolean z15 = (i17 == 4) | ((i16 & 112) == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1(listState, action, interfaceC53434f1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(listState, (Function2) objMo12199O3, interfaceC3048aMo12172C, i17);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.LastVisibleItemInCarResultList$lambda$40(listState, action, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LastVisibleItemInCarResultList$lambda$40(LazyListState lazyListState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LastVisibleItemInCarResultList(lazyListState, function1, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchScreen(com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel r24, @org.jetbrains.annotations.NotNull final com.expedia.cars.search.CarSearchResultsViewModel r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.SearchResultsScreenKt.SearchScreen(com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel, com.expedia.cars.search.CarSearchResultsViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState SearchScreen$lambda$0(InterfaceC53426d3<CarSearchResultViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapshotStateMap<Integer, CarBRLResultsState> SearchScreen$lambda$1(InterfaceC53426d3<SnapshotStateMap<Integer, CarBRLResultsState>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$10(CarSponsoredContentViewModel carSponsoredContentViewModel, CarSearchResultViewState carSearchResultViewState, C46343a c46343a, InterfaceC5604i interfaceC5604i, Function1 function1, Function1 function12, Function0 function0, Function1 function13, Function1 function14, InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, SnapshotStateMap snapshotStateMap, Function1 function15, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        SearchScreen(carSponsoredContentViewModel, carSearchResultViewState, c46343a, interfaceC5604i, function1, function12, function0, function13, function14, interfaceC53449i1, carMapSharedViewModel, snapshotStateMap, function15, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SearchScreen$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SearchScreen$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchScreen$lambda$7(CarSponsoredContentViewModel carSponsoredContentViewModel, CarSearchResultsViewModel carSearchResultsViewModel, Function1 function1, Function0 function0, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SearchScreen(carSponsoredContentViewModel, carSearchResultsViewModel, function1, function0, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ShowLoader(@NotNull final Modifier modifier, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1778040337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1778040337, i15, -1, "com.expedia.cars.search.ShowLoader (SearchResultsScreen.kt:162)");
            }
            if (z14) {
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n | 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.ShowLoader$lambda$8(modifier, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowLoader$lambda$8(Modifier modifier, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowLoader(modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeEffect(CarSearchResultsEffect carSearchResultsEffect, Function1<? super String, Unit> function1, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1<? super CarSearchResultsEvent, Unit> function12, Function1<? super String, Unit> function13) {
        if (!(carSearchResultsEffect instanceof CarSearchResultsEffect.Navigate)) {
            if (!(carSearchResultsEffect instanceof CarSearchResultsEffect.UserInactivityToast)) {
                throw new NoWhenBranchMatchedException();
            }
            C84086k.m264625d(interfaceC84103o0, null, null, new C139521(c2749h3, carSearchResultsEffect, function12, null), 3, null);
            return;
        }
        CarSearchResultsEffect.Navigate navigate = (CarSearchResultsEffect.Navigate) carSearchResultsEffect;
        int i14 = WhenMappings.$EnumSwitchMapping$0[navigate.getAction().getActionType().ordinal()];
        if (i14 == 1) {
            function1.invoke(Screen.CarDialog.INSTANCE.createRoute(StringExtensionsKt.encode(String.valueOf(navigate.getArgs()))));
        } else if (i14 == 2 || i14 == 3 || i14 == 4) {
            function13.invoke(String.valueOf(navigate.getArgs()));
        }
    }

    @NotNull
    public static final <T> LazyListState rememberLazyListState(@NotNull C46343a<T> c46343a, InterfaceC3048a interfaceC3048a, int i14) {
        LazyListState lazyListStateM7737c;
        Intrinsics.checkNotNullParameter(c46343a, "<this>");
        interfaceC3048a.mo12271u(26352455);
        if (C3049b.m12463J()) {
            C3049b.m12472S(26352455, i14, -1, "com.expedia.cars.search.rememberLazyListState (SearchResultsScreen.kt:711)");
        }
        if (c46343a.m145986g() == 0) {
            interfaceC3048a.mo12271u(-292166232);
            interfaceC3048a.mo12271u(-840708710);
            boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(c46343a)) || (i14 & 6) == 4;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new LazyListState(0, 0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            lazyListStateM7737c = (LazyListState) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-840704149);
            lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a, 0, 3);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return lazyListStateM7737c;
    }

    public static final void scrollableContent(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final CarSearchResultViewState state, @NotNull final C46343a<CarsSearchResultsQuery.CarSearchListing> results, @NotNull final SnapshotStateMap<Integer, CarBRLResultsState> carBrlResultMap, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, @NotNull final Function1<? super String, Unit> onNavigate, @NotNull InterfaceC53449i1<ViewType> screenState, CarMapSharedViewModel carMapSharedViewModel, @NotNull final Function1<? super CarsInteraction, Unit> interaction, UISPrimePageIdentity uISPrimePageIdentity) {
        boolean z14;
        final Function1<? super CarSearchResultsEvent, Unit> function1;
        ShoppingSortAndFilters.RevealAction revealAction;
        UiFloatingActionButton uiFloatingActionButton;
        List<C65668f.LoyaltyInfo> listM205723d;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(carBrlResultMap, "carBrlResultMap");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (state.getCustomerNotificationState()) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1957822168, true, new C139531(state)), 3, null);
        }
        if (state.getData() == null || results.m145986g() <= 0) {
            return;
        }
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1758187119, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt.scrollableContent.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1758187119, i14, -1, "com.expedia.cars.search.scrollableContent.<anonymous> (SearchResultsScreen.kt:388)");
                }
                View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                view.setAccessibilityLiveRegion(1);
                view.announceForAccessibility(C71330i.m223057b(C13193R.string.car_accessibility_cont_desc_srp_loaded, interfaceC3048a, 0));
                DynamicTitleComponentKt.DynamicTitleComponent(state.getData().getSummary(), state.getEnableRecommendationContentOnCSR(), action, interfaceC3048a, C65668f.Summary.f263362d, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 3, null);
        if (!state.getShouldShowOneKeyBanner() && (listM205723d = state.getData().m205723d()) != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(977649737, true, new SearchResultsScreenKt$scrollableContent$3$1(listM205723d, action)), 3, null);
        }
        if (!state.getShouldShiftCSRSortAndFilterToTop() || (revealAction = state.getData().getSortAndFilter().getShoppingSortAndFilters().getRevealAction()) == null || (uiFloatingActionButton = revealAction.getUiFloatingActionButton()) == null) {
            z14 = true;
            function1 = action;
        } else {
            z14 = true;
            function1 = action;
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1270895570, true, new SearchResultsScreenKt$scrollableContent$4$1(carMapSharedViewModel, screenState, uiFloatingActionButton, onNavigate, action)), 3, null);
        }
        if (!state.getData().getCarAppliedSortAndFilters().m205713a().isEmpty()) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-55368546, z14, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt.scrollableContent.5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-55368546, i14, -1, "com.expedia.cars.search.scrollableContent.<anonymous> (SearchResultsScreen.kt:441)");
                    }
                    AppliedFiltersKt.AppliedFilters(state.getData().getCarAppliedSortAndFilters().m205713a(), function1, interfaceC3048a, 0);
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 3, null);
        }
        if (state.getShouldShowOneKeyBanner() && !state.isSaleBannerApplicableForGuestUser()) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1928582083, z14, new C139566(state, function1, uISPrimePageIdentity)), 3, null);
        }
        InterfaceC2252x.m8446e(interfaceC2252x, results.m145986g(), null, null, C76975c.m241306c(-1078584856, z14, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.search.SearchResultsScreenKt.scrollableContent.7
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 48) == 0) {
                    i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
                } else {
                    i16 = i15;
                }
                if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1078584856, i16, -1, "com.expedia.cars.search.scrollableContent.<anonymous> (SearchResultsScreen.kt:471)");
                }
                CarsSearchResultsQuery.CarSearchListing carSearchListingM145985f = results.m145985f(i14);
                SponsoredContentPlacement sponsoredContentPlacement = carSearchListingM145985f != null ? carSearchListingM145985f.getSponsoredContentPlacement() : null;
                interfaceC3048a.mo12271u(247474588);
                if (sponsoredContentPlacement != null) {
                    SnapshotStateMap<Integer, CarBRLResultsState> snapshotStateMap = carBrlResultMap;
                    CarSearchResultViewState carSearchResultViewState = state;
                    Function1<CarSearchResultsEvent, Unit> function12 = action;
                    interfaceC3048a.mo12271u(247475376);
                    if (snapshotStateMap.containsKey(Integer.valueOf(i14))) {
                        CarBRLResultsState carBRLResultsState = (CarBRLResultsState) C41077t.m123591k(snapshotStateMap, Integer.valueOf(i14));
                        if (carSearchResultViewState.isSponsoredContentLazyLoadEnabled() && carBRLResultsState.getCarsFragment() == null && Intrinsics.m123810e(carBRLResultsState.isBRLLoading(), Boolean.TRUE)) {
                            interfaceC3048a.mo12271u(-1469388229);
                            C41703n.m131438n(interfaceC3048a, 0);
                            interfaceC3048a.mo12262r();
                        } else {
                            interfaceC3048a.mo12271u(-1469287355);
                            SearchResultsScreenKt.BrandResultsListingCars(i14, carBRLResultsState, carSearchResultViewState.getAvailableBrandsFromSearchResults(), carSearchResultViewState.getShouldFilterCarBrl(), function12, interfaceC3048a, (i16 >> 3) & 14, 0);
                            interfaceC3048a.mo12262r();
                        }
                    }
                    interfaceC3048a.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12209T(247504774, carSearchListingM145985f == null ? Integer.valueOf(i14) : carSearchListingM145985f);
                SearchResultsScreenKt.CarListingCard(i14, carSearchListingM145985f, null, action, onNavigate, state.getEnableRecommendationContentOnCSR(), state.getPrimaryParams(), state.isCaliforniaPriceEnabled(), interaction, interfaceC3048a, ((i16 >> 3) & 14) | 384 | (CarsSearchResultsQuery.CarSearchListing.f263475f << 3), 0);
                interfaceC3048a.mo12219Y();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        if (results.m145988i().getAppend() instanceof AbstractC43192u.Loading) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, ComposableSingletons$SearchResultsScreenKt.INSTANCE.m279963getLambda2$cars_release(), 3, null);
        }
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, ComposableSingletons$SearchResultsScreenKt.INSTANCE.m279964getLambda3$cars_release(), 3, null);
    }

    public static /* synthetic */ void scrollableContent$default(InterfaceC2252x interfaceC2252x, CarSearchResultViewState carSearchResultViewState, C46343a c46343a, SnapshotStateMap snapshotStateMap, Function1 function1, Function1 function12, InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, Function1 function13, UISPrimePageIdentity uISPrimePageIdentity, int i14, Object obj) {
        if ((i14 & 64) != 0) {
            carMapSharedViewModel = null;
        }
        if ((i14 & 256) != 0) {
            uISPrimePageIdentity = null;
        }
        scrollableContent(interfaceC2252x, carSearchResultViewState, c46343a, snapshotStateMap, function1, function12, interfaceC53449i1, carMapSharedViewModel, function13, uISPrimePageIdentity);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0156  */
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchScreen(com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel r41, @org.jetbrains.annotations.NotNull final com.expedia.cars.search.CarSearchResultViewState r42, @org.jetbrains.annotations.NotNull final p427m7.C46343a<p579rl.CarsSearchResultsQuery.CarSearchListing> r43, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5604i<? extends com.expedia.cars.search.CarSearchResultsEffect> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<com.expedia.cars.navigation.ViewType> r50, @org.jetbrains.annotations.NotNull final com.expedia.cars.map.CarMapSharedViewModel r51, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.Integer, com.expedia.cars.search.CarBRLResultsState> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r53, s72.UISPrimePageIdentity r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.SearchResultsScreenKt.SearchScreen(com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel, com.expedia.cars.search.CarSearchResultViewState, m7.a, aw3.i, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, n0.i1, com.expedia.cars.map.CarMapSharedViewModel, y0.x, kotlin.jvm.functions.Function1, s72.s, androidx.compose.runtime.a, int, int, int):void");
    }
}
