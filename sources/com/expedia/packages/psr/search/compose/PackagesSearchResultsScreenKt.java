package com.expedia.packages.psr.search.compose;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1991b2;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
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
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import bk2.AbstractC6678a;
import com.expedia.android.design.C9671R;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.bookings.androidcommon.filters.utils.FilterExtensionsKt;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.packages.navigation.routing.ScreenRoute;
import com.expedia.packages.psr.Routes;
import com.expedia.packages.psr.ViewType;
import com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData;
import com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt;
import com.expedia.packages.psr.map.PackagesSearchListingMapKt;
import com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEffect;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState;
import com.expedia.packages.psr.sortAndFilter.compose.QuickAccessFiltersKt;
import com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterButtonKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gb3.C29275d;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import ke.PackageClientsideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.MultiItemSearchContextInput;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import oj2.PackagesError;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p699wb.PackageSearchResultsQuery;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import p813zj.UiFloatingActionButton;
import sb3.AbstractC68185j;
import uz2.AbstractC76863d;
import vq1.C78228k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zj2.AbstractC87886a;
import zj2.C87889b0;

/* compiled from: PackagesSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a³\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042*\u0010\r\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f0\u00062\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012\u0012\u0004\u0012\u00020\f0\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001añ\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2*\u0010\r\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f0\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u00112\u001a\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012\u0012\u0004\u0012\u00020\f0\u0011H\u0001¢\u0006\u0004\b\u0016\u0010&\u001a_\u0010*\u001a\u00020\f2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\b2\u0006\u0010)\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u00112\u001a\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0004\b*\u0010+\u001a)\u00101\u001a\u0004\u0018\u0001002\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102\u001aa\u00107\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u00112\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f0\u00062\u0006\u00106\u001a\u0002052\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108\u001a3\u0010@\u001a\u00020\f2\u0006\u00104\u001a\u0002092\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0093\u0001\u0010D\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2*\u0010\r\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u00112\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002¢\u0006\u0004\bD\u0010E\u001a3\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020F2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0003¢\u0006\u0004\bH\u0010I\u001a,\u0010K\u001a\u00020\f2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:2\u0006\u0010J\u001a\u00020;H\u0082@¢\u0006\u0004\bK\u0010L\u001a#\u0010M\u001a\u00020\f2\u0006\u00106\u001a\u0002052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\bM\u0010N\u001a#\u0010O\u001a\u00020\f2\u0006\u00106\u001a\u0002052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\bO\u0010N\u001a\u0011\u0010Q\u001a\u000200*\u00020P¢\u0006\u0004\bQ\u0010R\u001a\u0011\u0010T\u001a\u000200*\u00020S¢\u0006\u0004\bT\u0010U\u001a\u0011\u0010V\u001a\u000200*\u00020S¢\u0006\u0004\bV\u0010U¨\u0006W²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "viewModel", "Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "sortAndFilterViewModel", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lkotlin/Function2;", "Lcom/expedia/packages/navigation/routing/ScreenRoute;", "", "Lkotlin/Pair;", "", "", "", "onNavigate", "Lkotlin/Function0;", "onBackPressed", "openWeb", "Lkotlin/Function1;", "Law3/e0;", "Lzj/wb;", "setupSearchSuggestionDismissCallBack", "showSearchSuggestionBottomSheet", "PackagesSearchResultsScreen", "(Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "state", "Law3/i;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "effect", "Ln0/i1;", "Lcom/expedia/packages/psr/ViewType;", "screenState", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "action", "", "isOneKeyActive", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "(Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;Law3/i;Ln0/i1;Lkotlin/jvm/functions/Function1;Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;ZLcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lzj/v3$d;", "quickFiltersData", "isLoading", "QuickAccessBarContainer", "(Ljava/util/List;ZLcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lke/n0$g;", "markers", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "Lke/l;", "getMapPinClickAnalytics", "(Ljava/util/List;Lcom/expedia/android/maps/api/MapFeature;)Lke/l;", "Lzj2/a;", "interaction", "Landroid/content/Context;", "context", "handleCardInteractions", "(Lzj2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;)V", "Lbk2/a;", "Lv/a;", "", "Lv/m;", "sortAndFilterPillOffsetY", "Lxv3/o0;", "coroutineScope", "handleMapInteractions", "(Lbk2/a;Lv/a;Lxv3/o0;)V", "Landroidx/compose/material/h3;", "snackBarHostState", "observeEffect", "(Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "ToolBar", "(Lcom/expedia/flights/shared/ToolbarData;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;I)V", "targetValue", "updateSortAndFilterPosition", "(Lv/a;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleSignIn", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "handleSignUp", "Lke/q2;", "toClientSideAnalytics", "(Lke/q2;)Lke/l;", "Lwb/t0$k;", "toMapOpenAnalytics", "(Lwb/t0$k;)Lke/l;", "toMapCloseAnalytics", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchResultsScreenKt {

    /* compiled from: PackagesSearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$8 */
    public static final class C167438 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<PackagesSearchResultsEvent, Unit> $action;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ InterfaceC53449i1<ViewType> $screenState;
        final /* synthetic */ C76878a<Float, C76926m> $sortAndFilterPillOffsetY;
        final /* synthetic */ PackagesSearchResultsState $state;
        final /* synthetic */ boolean $targetState;

        /* JADX WARN: Multi-variable type inference failed */
        public C167438(PackagesSearchResultsState packagesSearchResultsState, boolean z14, C76878a<Float, C76926m> c76878a, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<ViewType> interfaceC53449i1, Function1<? super PackagesSearchResultsEvent, Unit> function1) {
            this.$state = packagesSearchResultsState;
            this.$targetState = z14;
            this.$sortAndFilterPillOffsetY = c76878a;
            this.$coroutineScope = interfaceC84103o0;
            this.$screenState = interfaceC53449i1;
            this.$action = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$11$lambda$10(PackagesSearchResultsState packagesSearchResultsState, Function1 function1) {
            PackageSearchResultsQuery.PackageSearchResults packageSearchResults;
            PackageSearchResultsQuery.PackageSearch packageSearch;
            PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse;
            PackageSearchResultsQuery.MapAction mapAction;
            PackageSearchResultsQuery.Data listingData = packagesSearchResultsState.getListingData();
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics((listingData == null || (packageSearchResults = listingData.getPackageSearchResults()) == null || (packageSearch = packageSearchResults.getPackageSearch()) == null || (onPackageSearchResultsSuccessResponse = packageSearch.getOnPackageSearchResultsSuccessResponse()) == null || (mapAction = onPackageSearchResultsSuccessResponse.getMapAction()) == null) ? null : PackagesSearchResultsScreenKt.toMapOpenAnalytics(mapAction)));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12(PackagesSearchResultsState packagesSearchResultsState, Function1 function1) {
            PackageSearchResultsQuery.PackageSearchResults packageSearchResults;
            PackageSearchResultsQuery.PackageSearch packageSearch;
            PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse;
            PackageSearchResultsQuery.MapAction mapAction;
            PackageSearchResultsQuery.Data listingData = packagesSearchResultsState.getListingData();
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics((listingData == null || (packageSearchResults = listingData.getPackageSearchResults()) == null || (packageSearch = packageSearchResults.getPackageSearch()) == null || (onPackageSearchResultsSuccessResponse = packageSearch.getOnPackageSearchResultsSuccessResponse()) == null || (mapAction = onPackageSearchResultsSuccessResponse.getMapAction()) == null) ? null : PackagesSearchResultsScreenKt.toMapCloseAnalytics(mapAction)));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$9$lambda$8(Function1 function1, ClientSideAnalytics clientSideAnalytics) {
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(clientSideAnalytics));
            function1.invoke(PackagesSearchResultsEvent.OpenSortAndFilter.INSTANCE);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Modifier invoke$lambda$3$lambda$2(final C76878a c76878a, Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C2066z0.m7642c(conditional, new Function1() { // from class: com.expedia.packages.psr.search.compose.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesSearchResultsScreenKt.C167438.invoke$lambda$3$lambda$2$lambda$1(c76878a, (InterfaceC42755d) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C42765n invoke$lambda$3$lambda$2$lambda$1(C76878a c76878a, InterfaceC42755d offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return C42765n.m134802b(C42766o.m134819a(0, -((int) ((Number) c76878a.m240822n()).floatValue())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Modifier invoke$lambda$7$lambda$6(InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            Modifier modifierM7642c = C2066z0.m7642c(conditional, new Function1() { // from class: com.expedia.packages.psr.search.compose.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesSearchResultsScreenKt.C167438.invoke$lambda$7$lambda$6$lambda$4((InterfaceC42755d) obj);
                }
            });
            C84086k.m264625d(interfaceC84103o0, null, null, new C16744x9ca5c09(c76878a, null), 3, null);
            return modifierM7642c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C42765n invoke$lambda$7$lambda$6$lambda$4(InterfaceC42755d offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return C42765n.m134802b(C42766o.m134819a(0, 0));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Object next;
            ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
            ShoppingSortAndFilters.RevealAction1 revealAction;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1510899062, i14, -1, "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreen.<anonymous> (PackagesSearchResultsScreen.kt:190)");
            }
            if (!this.$state.isLoading() && this.$state.getError() == null && this.$state.getSortAndFilters() != null) {
                List<ShoppingSortAndFilters.Container> listM275027d = this.$state.getSortAndFilters().m275027d();
                UiFloatingActionButton uiFloatingActionButton = null;
                if (listM275027d != null) {
                    Iterator<T> it = listM275027d.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer2 = ((ShoppingSortAndFilters.Container) next).getOnShoppingSortAndFilterDialogContainer();
                        if ((onShoppingSortAndFilterDialogContainer2 != null ? onShoppingSortAndFilterDialogContainer2.getRevealAction() : null) != null) {
                            break;
                        }
                    }
                    ShoppingSortAndFilters.Container container = (ShoppingSortAndFilters.Container) next;
                    if (container != null && (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) != null && (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) != null) {
                        uiFloatingActionButton = revealAction.getUiFloatingActionButton();
                    }
                }
                UiFloatingActionButton uiFloatingActionButton2 = uiFloatingActionButton;
                final ClientSideAnalytics clientSideRevealAnalytics = FilterExtensionsKt.getClientSideRevealAnalytics(this.$state.getSortAndFilters());
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean z14 = !this.$targetState;
                interfaceC3048a.mo12271u(705529257);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$sortAndFilterPillOffsetY);
                final C76878a<Float, C76926m> c76878a = this.$sortAndFilterPillOffsetY;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.psr.search.compose.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchResultsScreenKt.C167438.invoke$lambda$3$lambda$2(c76878a, (Modifier) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(705540000);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$coroutineScope) | interfaceC3048a.mo12203Q(this.$sortAndFilterPillOffsetY);
                final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                final C76878a<Float, C76926m> c76878a2 = this.$sortAndFilterPillOffsetY;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.search.compose.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchResultsScreenKt.C167438.invoke$lambda$7$lambda$6(interfaceC84103o0, c76878a2, (Modifier) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245702e = C78228k.m245702e(companion, z14, function1, (Function1) objMo12199O2);
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                final PackagesSearchResultsState packagesSearchResultsState = this.$state;
                InterfaceC53449i1<ViewType> interfaceC53449i1 = this.$screenState;
                final Function1<PackagesSearchResultsEvent, Unit> function12 = this.$action;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245702e);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a.mo12271u(58304668);
                if (packagesSearchResultsState.getShowLoadingSpinner()) {
                    C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, "PackagesSearchResultLoadingSpinner"), null, interfaceC3048a, AbstractC68185j.c.f272778j | 48, 4);
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                boolean zIsMapEnabled = packagesSearchResultsState.isMapEnabled();
                interfaceC3048a2.mo12271u(58321446);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function12) | interfaceC3048a2.mo12203Q(clientSideRevealAnalytics);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.packages.psr.search.compose.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.C167438.invoke$lambda$14$lambda$9$lambda$8(function12, clientSideRevealAnalytics);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(58329286);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(packagesSearchResultsState) | interfaceC3048a2.mo12268t(function12);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.packages.psr.search.compose.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.C167438.invoke$lambda$14$lambda$11$lambda$10(packagesSearchResultsState, function12);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                Function0 function02 = (Function0) objMo12199O4;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(58341127);
                boolean zMo12268t3 = interfaceC3048a2.mo12268t(packagesSearchResultsState) | interfaceC3048a2.mo12268t(function12);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12268t3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: com.expedia.packages.psr.search.compose.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.C167438.invoke$lambda$14$lambda$13$lambda$12(packagesSearchResultsState, function12);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                SortAndFilterButtonKt.SortAndFilterButton(uiFloatingActionButton2, zIsMapEnabled, interfaceC53449i1, function0, function02, (Function0) objMo12199O5, interfaceC3048a2, 0);
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackagesSearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$9 */
    public static final class C167459 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<PackagesSearchResultsEvent, Unit> $action;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ EGMapMemoryLogger $egMapMemoryLogger;
        final /* synthetic */ boolean $isOneKeyActive;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ Function2<String, String, Unit> $openWeb;
        final /* synthetic */ Function1<InterfaceC5597e0<ShoppingTextInputField>, Unit> $setupSearchSuggestionDismissCallBack;
        final /* synthetic */ Function1<ShoppingTextInputField, Unit> $showSearchSuggestionBottomSheet;
        final /* synthetic */ SignInLauncher $signInLauncher;
        final /* synthetic */ C76878a<Float, C76926m> $sortAndFilterPillOffsetY;
        final /* synthetic */ PSRSortAndFilterViewModel $sortAndFilterViewModel;
        final /* synthetic */ PackagesSearchResultsState $state;
        final /* synthetic */ boolean $targetState;

        /* JADX WARN: Multi-variable type inference failed */
        public C167459(PackagesSearchResultsState packagesSearchResultsState, Function1<? super PackagesSearchResultsEvent, Unit> function1, Function0<Unit> function0, boolean z14, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, Function1<? super ShoppingTextInputField, Unit> function12, Function1<? super InterfaceC5597e0<ShoppingTextInputField>, Unit> function13, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function2<? super String, ? super String, Unit> function2, SignInLauncher signInLauncher, EGMapMemoryLogger eGMapMemoryLogger, C76878a<Float, C76926m> c76878a) {
            this.$state = packagesSearchResultsState;
            this.$action = function1;
            this.$onBackPressed = function0;
            this.$targetState = z14;
            this.$sortAndFilterViewModel = pSRSortAndFilterViewModel;
            this.$showSearchSuggestionBottomSheet = function12;
            this.$setupSearchSuggestionDismissCallBack = function13;
            this.$isOneKeyActive = z15;
            this.$coroutineScope = interfaceC84103o0;
            this.$openWeb = function2;
            this.$signInLauncher = signInLauncher;
            this.$egMapMemoryLogger = eGMapMemoryLogger;
            this.$sortAndFilterPillOffsetY = c76878a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$10$lambda$9(Function1 function1, Function2 function2, Context context, SignInLauncher signInLauncher, PackagesSearchResultsState packagesSearchResultsState, AbstractC87886a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackagesSearchResultsScreenKt.handleCardInteractions(it, function1, function2, context, signInLauncher, packagesSearchResultsState);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$12$lambda$11(C76878a c76878a, InterfaceC84103o0 interfaceC84103o0, AbstractC6678a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackagesSearchResultsScreenKt.handleMapInteractions(it, c76878a, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$14$lambda$13(Function1 function1, PackagesSearchResultsState packagesSearchResultsState, MapFeature it) {
            AbstractC76863d<EgdsBasicMap> mapData;
            EgdsBasicMap egdsBasicMapMo240752a;
            Intrinsics.checkNotNullParameter(it, "it");
            PackagesMapData mapData2 = packagesSearchResultsState.getMapData();
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(PackagesSearchResultsScreenKt.getMapPinClickAnalytics((mapData2 == null || (mapData = mapData2.getMapData()) == null || (egdsBasicMapMo240752a = mapData.mo240752a()) == null) ? null : egdsBasicMapMo240752a.m120770i(), it)));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15(InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, int i14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C16747xf6463059(c76878a, i14, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$8$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, Function1 function1, Function2 function2, Context context, SignInLauncher signInLauncher, PackagesSearchResultsState packagesSearchResultsState, AbstractC87886a interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            C84086k.m264625d(interfaceC84103o0, null, null, new C16746xc135ae95(interaction, function1, function2, context, signInLauncher, packagesSearchResultsState, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$8$lambda$3$lambda$2(Function1 function1) {
            function1.invoke(new PackagesSearchResultsEvent.HandleLoadingState(true));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$8$lambda$5$lambda$4(Function1 function1, PackagesError packagesError, Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            function1.invoke(new PackagesSearchResultsEvent.HandleErrorState(packagesError, error));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$8$lambda$7$lambda$6(PackagesSearchResultsState packagesSearchResultsState, Function1 function1, PackageSearchResultsQuery.Data it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (packagesSearchResultsState.getForceRefresh() && packagesSearchResultsState.isLoading()) {
                function1.invoke(new PackagesSearchResultsEvent.PSRListingLoaded(it));
            }
            function1.invoke(new PackagesSearchResultsEvent.HandleLoadingState(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Object obj;
            final InterfaceC84103o0 interfaceC84103o0;
            final Function1<PackagesSearchResultsEvent, Unit> function1;
            Function2<String, String, Unit> function2;
            Context context;
            SignInLauncher signInLauncher;
            final PackagesSearchResultsState packagesSearchResultsState;
            final PackagesSearchResultsState packagesSearchResultsState2;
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
                C3049b.m12472S(-496149548, i15, -1, "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreen.<anonymous> (PackagesSearchResultsScreen.kt:255)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7308f = C1995c2.m7308f(C1991b2.m7284a(DisableSpliMotionEventsKt.gesturesDisabled(C1998d1.m7347j(C2043r1.m7571f(companion, 0.0f, 1, null), padding), this.$state.getShowLoadingSpinner()), padding));
            final PackagesSearchResultsState packagesSearchResultsState3 = this.$state;
            final Function1<PackagesSearchResultsEvent, Unit> function12 = this.$action;
            Function0<Unit> function0 = this.$onBackPressed;
            boolean z14 = this.$targetState;
            PSRSortAndFilterViewModel pSRSortAndFilterViewModel = this.$sortAndFilterViewModel;
            Function1<ShoppingTextInputField, Unit> function13 = this.$showSearchSuggestionBottomSheet;
            Function1<InterfaceC5597e0<ShoppingTextInputField>, Unit> function14 = this.$setupSearchSuggestionDismissCallBack;
            boolean z15 = this.$isOneKeyActive;
            InterfaceC84103o0 interfaceC84103o02 = this.$coroutineScope;
            final Function2<String, String, Unit> function22 = this.$openWeb;
            final SignInLauncher signInLauncher2 = this.$signInLauncher;
            EGMapMemoryLogger eGMapMemoryLogger = this.$egMapMemoryLogger;
            final C76878a<Float, C76926m> c76878a = this.$sortAndFilterPillOffsetY;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7308f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (packagesSearchResultsState3.getError() == null || packagesSearchResultsState3.isLoading()) {
                interfaceC3048a.mo12271u(1809643137);
                final Context context2 = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                Modifier modifierVisible = DisableSpliMotionEventsKt.visible(companion, z14);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierVisible);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                PackagesSearchResultsScreenKt.QuickAccessBarContainer(packagesSearchResultsState3.getQuickFilters(), packagesSearchResultsState3.isLoading(), pSRSortAndFilterViewModel, function13, function14, interfaceC3048a, 0);
                MultiItemSearchContextInput multiItemSearchContextInput = packagesSearchResultsState3.getMultiItemSearchContextInput();
                boolean forceRefresh = packagesSearchResultsState3.getForceRefresh();
                interfaceC3048a.mo12271u(-627586516);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o02) | interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12268t(function22) | interfaceC3048a.mo12203Q(context2) | interfaceC3048a.mo12203Q(signInLauncher2) | interfaceC3048a.mo12268t(packagesSearchResultsState3);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC84103o0 = interfaceC84103o02;
                    obj = new Function1() { // from class: com.expedia.packages.psr.search.compose.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$8$lambda$1$lambda$0(interfaceC84103o0, function12, function22, context2, signInLauncher2, packagesSearchResultsState3, (AbstractC87886a) obj2);
                        }
                    };
                    function1 = function12;
                    function2 = function22;
                    context = context2;
                    signInLauncher = signInLauncher2;
                    packagesSearchResultsState = packagesSearchResultsState3;
                    interfaceC3048a.mo12187I(obj);
                } else {
                    obj = objMo12199O;
                    context = context2;
                    interfaceC84103o0 = interfaceC84103o02;
                    function2 = function22;
                    signInLauncher = signInLauncher2;
                    packagesSearchResultsState = packagesSearchResultsState3;
                    function1 = function12;
                }
                Function1 function15 = (Function1) obj;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627610188);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.search.compose.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$8$lambda$3$lambda$2(function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627605336);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function2() { // from class: com.expedia.packages.psr.search.compose.y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$8$lambda$5$lambda$4(function1, (PackagesError) obj2, (Throwable) obj3);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function2 function23 = (Function2) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627599628);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(packagesSearchResultsState) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: com.expedia.packages.psr.search.compose.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$8$lambda$7$lambda$6(packagesSearchResultsState, function1, (PackageSearchResultsQuery.Data) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function1 function16 = (Function1) objMo12199O4;
                interfaceC3048a.mo12262r();
                final SignInLauncher signInLauncher3 = signInLauncher;
                final InterfaceC84103o0 interfaceC84103o03 = interfaceC84103o0;
                final Function2<String, String, Unit> function24 = function2;
                final PackagesSearchResultsState packagesSearchResultsState4 = packagesSearchResultsState;
                final Context context3 = context;
                C87889b0.m276455K(null, multiItemSearchContextInput, forceRefresh, z15, function15, function02, function23, function16, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12244l();
                Modifier modifierVisible2 = DisableSpliMotionEventsKt.visible(companion, packagesSearchResultsState4.getError() == null && !z14);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierVisible2);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                PackagesMapData mapData = packagesSearchResultsState4.getMapData();
                boolean zIsLoading = packagesSearchResultsState4.isLoading();
                interfaceC3048a.mo12271u(-627558654);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(function24) | interfaceC3048a.mo12203Q(context3) | interfaceC3048a.mo12203Q(signInLauncher3) | interfaceC3048a.mo12268t(packagesSearchResultsState4);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    final Function1<PackagesSearchResultsEvent, Unit> function17 = function1;
                    Object obj2 = new Function1() { // from class: com.expedia.packages.psr.search.compose.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$17$lambda$10$lambda$9(function17, function24, context3, signInLauncher3, packagesSearchResultsState4, (AbstractC87886a) obj3);
                        }
                    };
                    packagesSearchResultsState2 = packagesSearchResultsState4;
                    interfaceC3048a.mo12187I(obj2);
                    objMo12199O5 = obj2;
                } else {
                    packagesSearchResultsState2 = packagesSearchResultsState4;
                }
                Function1 function18 = (Function1) objMo12199O5;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627545862);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c76878a) | interfaceC3048a.mo12203Q(interfaceC84103o03);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: com.expedia.packages.psr.search.compose.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$17$lambda$12$lambda$11(c76878a, interfaceC84103o03, (AbstractC6678a) obj3);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                Function1 function19 = (Function1) objMo12199O6;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627536013);
                boolean zMo12268t5 = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(packagesSearchResultsState2);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (zMo12268t5 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: com.expedia.packages.psr.search.compose.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$17$lambda$14$lambda$13(function1, packagesSearchResultsState2, (MapFeature) obj3);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                Function1 function110 = (Function1) objMo12199O7;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-627521528);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC84103o03) | interfaceC3048a.mo12203Q(c76878a);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O8 = new Function1() { // from class: com.expedia.packages.psr.search.compose.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PackagesSearchResultsScreenKt.C167459.invoke$lambda$18$lambda$17$lambda$16$lambda$15(interfaceC84103o03, c76878a, ((Integer) obj3).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                PackagesSearchListingMapKt.PackagesListingMap(mapData, zIsLoading, eGMapMemoryLogger, function18, function19, function110, (Function1) objMo12199O8, interfaceC3048a, EGMapMemoryLogger.$stable << 6);
                PackagesSearchResultsScreenKt.QuickAccessBarContainer(packagesSearchResultsState2.getQuickFilters(), packagesSearchResultsState2.isLoading(), pSRSortAndFilterViewModel, function13, function14, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1809296681);
                PackagesSearchResultsErrorScreenKt.PackagesSearchResultsErrorScreen(packagesSearchResultsState3.getError(), function12, function0, interfaceC3048a, PackagesError.f229931f);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackagesSearchResultsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$handleMapInteractions$1", m123675f = "PackagesSearchResultsScreen.kt", m123676l = {513}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$handleMapInteractions$1 */
    public static final class C167481 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $sortAndFilterPillOffsetY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167481(C76878a<Float, C76926m> c76878a, Continuation<? super C167481> continuation) {
            super(2, continuation);
            this.$sortAndFilterPillOffsetY = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C167481(this.$sortAndFilterPillOffsetY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.$sortAndFilterPillOffsetY;
                this.label = 1;
                if (PackagesSearchResultsScreenKt.updateSortAndFilterPosition(c76878a, 0.0f, this) == objM68194g) {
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
            return ((C167481) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$handleMapInteractions$2", m123675f = "PackagesSearchResultsScreen.kt", m123676l = {522}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$handleMapInteractions$2 */
    public static final class C167492 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $sortAndFilterPillOffsetY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167492(C76878a<Float, C76926m> c76878a, Continuation<? super C167492> continuation) {
            super(2, continuation);
            this.$sortAndFilterPillOffsetY = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C167492(this.$sortAndFilterPillOffsetY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.$sortAndFilterPillOffsetY;
                this.label = 1;
                if (PackagesSearchResultsScreenKt.updateSortAndFilterPosition(c76878a, 0.0f, this) == objM68194g) {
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
            return ((C167492) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$observeEffect$2", m123675f = "PackagesSearchResultsScreen.kt", m123676l = {563}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$observeEffect$2 */
    public static final class C167502 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackagesSearchResultsEffect $effect;
        final /* synthetic */ C2749h3 $snackBarHostState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167502(C2749h3 c2749h3, PackagesSearchResultsEffect packagesSearchResultsEffect, Continuation<? super C167502> continuation) {
            super(2, continuation);
            this.$snackBarHostState = c2749h3;
            this.$effect = packagesSearchResultsEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C167502(this.$snackBarHostState, this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.$snackBarHostState;
                String message = ((PackagesSearchResultsEffect.ErrorToast) this.$effect).getMessage();
                this.label = 1;
                if (C2749h3.m10859e(c2749h3, message, null, null, this, 6, null) == objM68194g) {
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
            return ((C167502) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesSearchResultsScreen(@org.jetbrains.annotations.NotNull final com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel r19, @org.jetbrains.annotations.NotNull final com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel r20, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super com.expedia.packages.navigation.routing.ScreenRoute, ? super java.util.List<? extends kotlin.Pair<java.lang.String, ? extends java.lang.Object>>, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super aw3.InterfaceC5597e0<p813zj.ShoppingTextInputField>, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super p813zj.ShoppingTextInputField, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt.PackagesSearchResultsScreen(com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModel, com.expedia.packages.psr.sortAndFilter.vm.PSRSortAndFilterViewModel, com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsScreen$lambda$1$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewType PackagesSearchResultsScreen$lambda$10$lambda$9(InterfaceC53449i1 interfaceC53449i1) {
        return (ViewType) interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsScreen$lambda$12(PackagesSearchResultsState packagesSearchResultsState, InterfaceC5604i interfaceC5604i, InterfaceC53449i1 interfaceC53449i1, Function1 function1, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, boolean z14, EGMapMemoryLogger eGMapMemoryLogger, SignInLauncher signInLauncher, Function2 function2, Function0 function0, Function2 function22, Function1 function12, Function1 function13, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        PackagesSearchResultsScreen(packagesSearchResultsState, interfaceC5604i, interfaceC53449i1, function1, pSRSortAndFilterViewModel, z14, eGMapMemoryLogger, signInLauncher, function2, function0, function22, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsScreen$lambda$3$lambda$2(InterfaceC5597e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsScreen$lambda$5$lambda$4(ShoppingTextInputField it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesSearchResultsState PackagesSearchResultsScreen$lambda$6(InterfaceC53426d3<PackagesSearchResultsState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsScreen$lambda$7(PackagesSearchResultsFragmentViewModel packagesSearchResultsFragmentViewModel, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, EGMapMemoryLogger eGMapMemoryLogger, Function2 function2, Function0 function0, Function2 function22, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PackagesSearchResultsScreen(packagesSearchResultsFragmentViewModel, pSRSortAndFilterViewModel, eGMapMemoryLogger, function2, function0, function22, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuickAccessBarContainer(final List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> list, final boolean z14, final PSRSortAndFilterViewModel pSRSortAndFilterViewModel, final Function1<? super ShoppingTextInputField, Unit> function1, final Function1<? super InterfaceC5597e0<ShoppingTextInputField>, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super ShoppingTextInputField, Unit> function13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1845959629);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pSRSortAndFilterViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1845959629, i15, -1, "com.expedia.packages.psr.search.compose.QuickAccessBarContainer (PackagesSearchResultsScreen.kt:371)");
            }
            if (z14 || list == null) {
                interfaceC3048aMo12172C.mo12271u(-1394232219);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1395025633);
                Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7643d = C2066z0.m7643d(modifierM6778d, c18518c.m48380i4(interfaceC3048aMo12172C, i16), c18518c.m48380i4(interfaceC3048aMo12172C, i16));
                interfaceC3048aMo12172C.mo12197N(-270267587);
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new C3673l0();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12221Z();
                final C3673l0 c3673l0 = (C3673l0) objMo12199O;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new ConstraintLayoutScope();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12221Z();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12221Z();
                Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
                final Function0<Unit> function0M122968b = pairM15574j.m122968b();
                final int i17 = 0;
                final Function1<? super ShoppingTextInputField, Unit> function14 = function13;
                C3297c0.m13978a(C77028m.m241498f(modifierM7643d, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$QuickAccessBarContainer$$inlined$ConstraintLayout$1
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
                }, 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$QuickAccessBarContainer$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                        if (((i18 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.mo15579m();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        interfaceC3048a2.mo12271u(-1836400202);
                        C3662g c3662gM15583a = constraintLayoutScope2.m15582q().m15583a();
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        interfaceC3048a2.mo12271u(1326239261);
                        Object objMo12199O4 = interfaceC3048a2.mo12199O();
                        if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1<C3660f, Unit>() { // from class: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$QuickAccessBarContainer$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                    invoke2(c3660f);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(C3660f constrainAs) {
                                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                    InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                                    InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a2.mo12262r();
                        QuickAccessFiltersKt.QuickAccessFilters(constraintLayoutScope2.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O4), pSRSortAndFilterViewModel, function12, function14, interfaceC3048a2, 0, 0);
                        interfaceC3048a2.mo12262r();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            function0M122968b.invoke();
                        }
                    }
                }), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.search.compose.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSearchResultsScreenKt.QuickAccessBarContainer$lambda$15(list, z14, pSRSortAndFilterViewModel, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickAccessBarContainer$lambda$15(List list, boolean z14, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        QuickAccessBarContainer(list, z14, pSRSortAndFilterViewModel, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolBar(final ToolbarData toolbarData, final Function0<Unit> function0, final InterfaceC53449i1<ViewType> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Triple triple;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1414598989);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(toolbarData) : interfaceC3048aMo12172C.mo12203Q(toolbarData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1414598989, i15, -1, "com.expedia.packages.psr.search.compose.ToolBar (PackagesSearchResultsScreen.kt:583)");
            }
            String title = toolbarData.getTitle();
            String subtitle = toolbarData.getSubtitle();
            if (!(subtitle.length() > 0)) {
                subtitle = null;
            }
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(title, subtitle, null, 4, null);
            interfaceC3048aMo12172C.mo12271u(-1330292509);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: com.expedia.packages.psr.search.compose.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesSearchResultsScreenKt.ToolBar$lambda$22$lambda$21(interfaceC53449i1);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((InterfaceC53426d3) objMo12199O).getValue() == ViewType.MAP) {
                interfaceC3048aMo12172C.mo12271u(1710764988);
                EnumC54971t enumC54971t = EnumC54971t.f217476f;
                Integer numValueOf = Integer.valueOf(C9671R.string.toolbar_nav_icon_close_cont_desc);
                interfaceC3048aMo12172C.mo12271u(-1330282094);
                z14 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.search.compose.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.ToolBar$lambda$24$lambda$23(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                triple = new Triple(enumC54971t, numValueOf, (Function0) objMo12199O2);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1711011376);
                EnumC54971t enumC54971t2 = EnumC54971t.f217475e;
                Integer numValueOf2 = Integer.valueOf(C9671R.string.toolbar_nav_icon_cont_desc);
                interfaceC3048aMo12172C.mo12271u(-1330274363);
                z14 = (i15 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.packages.psr.search.compose.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesSearchResultsScreenKt.ToolBar$lambda$26$lambda$25(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Triple triple2 = new Triple(enumC54971t2, numValueOf2, (Function0) objMo12199O3);
                interfaceC3048aMo12172C.mo12262r();
                triple = triple2;
            }
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem((EnumC54971t) triple.m122985a(), null, false, C71330i.m223057b(((Number) triple.m122986b()).intValue(), interfaceC3048aMo12172C, 0), (Function0) triple.m122987c(), 6, null), eGDSToolBarTitleItem, null, 8, null), null, null, interfaceC3048aMo12172C, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.search.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSearchResultsScreenKt.ToolBar$lambda$27(toolbarData, function0, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewType ToolBar$lambda$22$lambda$21(InterfaceC53449i1 interfaceC53449i1) {
        return (ViewType) interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBar$lambda$24$lambda$23(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(ViewType.PSR);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBar$lambda$26$lambda$25(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBar$lambda$27(ToolbarData toolbarData, Function0 function0, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ToolBar(toolbarData, function0, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClientSideAnalytics getMapPinClickAnalytics(List<EgdsBasicMap.Marker> list, MapFeature mapFeature) {
        EgdsBasicMap.Marker marker;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        EgdsMapFeature.ClientSideAnalytics clientSideAnalytics;
        Object next;
        EgdsMapFeature egdsMapFeature2;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
                if (Intrinsics.m123810e((onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getId(), mapFeature.getId())) {
                    break;
                }
            }
            marker = (EgdsBasicMap.Marker) next;
        } else {
            marker = null;
        }
        if (marker == null || (onEGDSMapFeature = marker.getOnEGDSMapFeature()) == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null || (clientSideAnalytics = egdsMapFeature.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getClientSideAnalytics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCardInteractions(AbstractC87886a abstractC87886a, Function1<? super PackagesSearchResultsEvent, Unit> function1, Function2<? super String, ? super String, Unit> function2, Context context, SignInLauncher signInLauncher, PackagesSearchResultsState packagesSearchResultsState) {
        List<String> listM120870d;
        String str;
        List<String> listM120870d2;
        String str2;
        if (abstractC87886a instanceof AbstractC87886a.e) {
            AbstractC87886a.e eVar = (AbstractC87886a.e) abstractC87886a;
            PackageClientsideAnalytics analytics = eVar.getAnalytics();
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(analytics != null ? toClientSideAnalytics(analytics) : null));
            PackageClientsideAnalytics analytics2 = eVar.getAnalytics();
            if (analytics2 == null || (listM120870d2 = analytics2.m120870d()) == null || (str2 = (String) CollectionsKt.firstOrNull(listM120870d2)) == null) {
                return;
            }
            function1.invoke(new PackagesSearchResultsEvent.SendSponsoredListingsAnalytics(str2));
            return;
        }
        if (abstractC87886a instanceof AbstractC87886a.c) {
            AbstractC87886a.c cVar = (AbstractC87886a.c) abstractC87886a;
            function1.invoke(new PackagesSearchResultsEvent.PackageCardClick(null, cVar.getData(), 1, null));
            PackageClientsideAnalytics analytics3 = cVar.getData().getAnalytics();
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(analytics3 != null ? toClientSideAnalytics(analytics3) : null));
            PackageClientsideAnalytics analytics4 = cVar.getData().getAnalytics();
            if (analytics4 != null && (listM120870d = analytics4.m120870d()) != null && (str = (String) CollectionsKt.firstOrNull(listM120870d)) != null) {
                function1.invoke(new PackagesSearchResultsEvent.SendSponsoredListingsAnalytics(str));
            }
            function1.invoke(new PackagesSearchResultsEvent.SendAdaptExEvent(cVar.getData().m64109b()));
            return;
        }
        if (abstractC87886a instanceof AbstractC87886a.g) {
            AbstractC87886a.g gVar = (AbstractC87886a.g) abstractC87886a;
            function2.invoke(gVar.getUiLinkAction().getResource().getUri().getValue(), null);
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(gVar.getUiLinkAction().getAnalytics().getClientSideAnalytics()));
            return;
        }
        if (abstractC87886a instanceof AbstractC87886a.d) {
            function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(((AbstractC87886a.d) abstractC87886a).getAnalytics()));
            return;
        }
        if (!(abstractC87886a instanceof AbstractC87886a.a)) {
            if ((abstractC87886a instanceof AbstractC87886a.b) && packagesSearchResultsState.getForceRefresh()) {
                function1.invoke(new PackagesSearchResultsEvent.SendAdaptExEvent(((AbstractC87886a.b) abstractC87886a).m276440a()));
                return;
            }
            return;
        }
        String key = ((AbstractC87886a.a) abstractC87886a).getOneKeyLoyaltyEvent().getKey();
        if (Intrinsics.m123810e(key, "/createaccount")) {
            handleSignUp(context, signInLauncher);
        } else if (Intrinsics.m123810e(key, "/signin")) {
            handleSignIn(context, signInLauncher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMapInteractions(AbstractC6678a abstractC6678a, C76878a<Float, C76926m> c76878a, InterfaceC84103o0 interfaceC84103o0) {
        if (abstractC6678a instanceof AbstractC6678a.b) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C167481(c76878a, null), 3, null);
        } else if (abstractC6678a instanceof AbstractC6678a.a) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C167492(c76878a, null), 3, null);
        } else {
            Unit unit = Unit.f159932a;
        }
    }

    private static final void handleSignIn(Context context, SignInLauncher signInLauncher) {
        if (signInLauncher != null) {
            signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
        }
    }

    public static /* synthetic */ void handleSignIn$default(Context context, SignInLauncher signInLauncher, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            signInLauncher = null;
        }
        handleSignIn(context, signInLauncher);
    }

    private static final void handleSignUp(Context context, SignInLauncher signInLauncher) {
        if (signInLauncher != null) {
            signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
        }
    }

    public static /* synthetic */ void handleSignUp$default(Context context, SignInLauncher signInLauncher, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            signInLauncher = null;
        }
        handleSignUp(context, signInLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeEffect(PackagesSearchResultsEffect packagesSearchResultsEffect, Function2<? super ScreenRoute, ? super List<? extends Pair<String, ? extends Object>>, Unit> function2, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1<? super PackagesSearchResultsEvent, Unit> function1, Function2<? super String, ? super String, Unit> function22, Function0<Unit> function0) {
        Log.m41488d(function1.toString());
        if (!(packagesSearchResultsEffect instanceof PackagesSearchResultsEffect.Navigate)) {
            if (packagesSearchResultsEffect instanceof PackagesSearchResultsEffect.ErrorToast) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C167502(c2749h3, packagesSearchResultsEffect, null), 3, null);
                return;
            }
            if (packagesSearchResultsEffect instanceof PackagesSearchResultsEffect.GoToWebView) {
                PackagesSearchResultsEffect.GoToWebView goToWebView = (PackagesSearchResultsEffect.GoToWebView) packagesSearchResultsEffect;
                function22.invoke(goToWebView.getUrl(), goToWebView.getTitle());
                return;
            } else {
                if (!(packagesSearchResultsEffect instanceof PackagesSearchResultsEffect.GoToSearchWizard)) {
                    throw new NoWhenBranchMatchedException();
                }
                function0.invoke();
                return;
            }
        }
        PackagesSearchResultsEffect.Navigate navigate = (PackagesSearchResultsEffect.Navigate) packagesSearchResultsEffect;
        ScreenRoute router = navigate.getRouter();
        if (router instanceof Routes.SortAndFilter) {
            Routes.SortAndFilter sortAndFilter = Routes.SortAndFilter.INSTANCE;
            List<Pair<String, Object>> args = navigate.getArgs();
            if (args == null) {
                args = C41063f.m123527n();
            }
            function2.invoke(sortAndFilter, args);
            return;
        }
        if (router instanceof Routes.PSRDetailsPage) {
            Routes.PSRDetailsPage pSRDetailsPage = Routes.PSRDetailsPage.INSTANCE;
            List<Pair<String, Object>> args2 = navigate.getArgs();
            if (args2 == null) {
                args2 = C41063f.m123527n();
            }
            function2.invoke(pSRDetailsPage, args2);
        }
    }

    public static /* synthetic */ void observeEffect$default(PackagesSearchResultsEffect packagesSearchResultsEffect, Function2 function2, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1 function1, Function2 function22, Function0 function0, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            function1 = new Function1() { // from class: com.expedia.packages.psr.search.compose.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PackagesSearchResultsScreenKt.observeEffect$lambda$19((PackagesSearchResultsEvent) obj2);
                }
            };
        }
        observeEffect(packagesSearchResultsEffect, function2, c2749h3, interfaceC84103o0, function1, function22, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeEffect$lambda$19(PackagesSearchResultsEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    public static final ClientSideAnalytics toClientSideAnalytics(@NotNull PackageClientsideAnalytics packageClientsideAnalytics) {
        Intrinsics.checkNotNullParameter(packageClientsideAnalytics, "<this>");
        return new ClientSideAnalytics(packageClientsideAnalytics.getLinkName(), packageClientsideAnalytics.getReferrerId(), packageClientsideAnalytics.getEventType());
    }

    @NotNull
    public static final ClientSideAnalytics toMapCloseAnalytics(@NotNull PackageSearchResultsQuery.MapAction mapAction) {
        Intrinsics.checkNotNullParameter(mapAction, "<this>");
        return toClientSideAnalytics(mapAction.getMap().getCloseAnalytics().getPackageClientsideAnalytics());
    }

    @NotNull
    public static final ClientSideAnalytics toMapOpenAnalytics(@NotNull PackageSearchResultsQuery.MapAction mapAction) {
        Intrinsics.checkNotNullParameter(mapAction, "<this>");
        return toClientSideAnalytics(mapAction.getOpenAnalytics().getPackageClientsideAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object updateSortAndFilterPosition(C76878a<Float, C76926m> c76878a, float f14, Continuation<? super Unit> continuation) {
        Object objM240813g = C76878a.m240813g(c76878a, Boxing.m123671c(f14), null, null, null, continuation, 14, null);
        return objM240813g == C23268a.m68194g() ? objM240813g : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesSearchResultsScreen(@org.jetbrains.annotations.NotNull final com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState r44, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5604i<? extends com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEffect> r45, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<com.expedia.packages.psr.ViewType> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel r48, final boolean r49, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger r50, com.expedia.bookings.androidcommon.signin.SignInLauncher r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super com.expedia.packages.navigation.routing.ScreenRoute, ? super java.util.List<? extends kotlin.Pair<java.lang.String, ? extends java.lang.Object>>, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p813zj.ShoppingTextInputField, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super aw3.InterfaceC5597e0<p813zj.ShoppingTextInputField>, kotlin.Unit> r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt.PackagesSearchResultsScreen(com.expedia.packages.psr.search.vm.results.PackagesSearchResultsState, aw3.i, n0.i1, kotlin.jvm.functions.Function1, com.expedia.packages.psr.sortAndFilter.vm.PSRSortAndFilterViewModel, boolean, com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger, com.expedia.bookings.androidcommon.signin.SignInLauncher, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
