package com.expedia.packages.psr.search.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapterKt;
import com.expedia.bookings.androidcommon.filters.utils.FilterExtensionsKt;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAction;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterOptions;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionFragment;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.databinding.PackageSearchResultsFragmentBinding;
import com.expedia.packages.navigation.NavigationComponentKt;
import com.expedia.packages.navigation.NavigationControllerImpl;
import com.expedia.packages.navigation.routing.NavigableRoute;
import com.expedia.packages.navigation.routing.ScreenRoute;
import com.expedia.packages.navigation.routing.ScreenRouteKt;
import com.expedia.packages.psr.Routes;
import com.expedia.packages.psr.common.MapConstants;
import com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel;
import com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel;
import com.expedia.packages.psr.search.view.PackagesSearchResultsFragment;
import com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import db3.C21575f;
import du3.C23268a;
import hz2.C33416e;
import ie.TypeaheadInfo;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33724d;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.reflect.KFunction;
import md0.oe3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36208j;
import p658v0.C76975c;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.ShoppingTextInputField;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: PackagesSearchResultsFragment.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\f\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J!\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\b2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0007¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0081\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, m122960d2 = {"Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Li7/y;", "Lcom/expedia/packages/navigation/NavigationControllerImpl;", "controller", "", "addPSR", "(Li7/y;Lcom/expedia/packages/navigation/NavigationControllerImpl;)V", "addSortAndFilter", "addPSRDetailsPage", "", "url", "title", "openWebView", "(Ljava/lang/String;Ljava/lang/String;)V", "Li7/b0;", "handleBackPress", "(Li7/b0;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "onBackPressed", "()Z", "Law3/e0;", "Lzj/wb;", "textInput", "setupSearchSuggestionDismissCallBack", "(Law3/e0;)V", "field", "showSearchSuggestionBottomSheet", "(Lzj/wb;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "searchResultsViewModelProvider", "Lxt3/a;", "getSearchResultsViewModelProvider", "()Lxt3/a;", "setSearchResultsViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "sortAndFilterViewModel", "Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "getSortAndFilterViewModel", "()Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "setSortAndFilterViewModel", "(Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;)V", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "psrDetailsPageViewModel", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "getPsrDetailsPageViewModel", "()Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "setPsrDetailsPageViewModel", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "packagesWebViewNavUtils", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "getPackagesWebViewNavUtils", "()Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "setPackagesWebViewNavUtils", "(Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "filterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "getFilterViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "setFilterViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "searchSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "getSearchSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "setSearchSuggestionViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "getEgMapMemoryLogger", "()Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "setEgMapMemoryLogger", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "viewModel", "Lcom/expedia/packages/databinding/PackageSearchResultsFragmentBinding;", "_binding", "Lcom/expedia/packages/databinding/PackageSearchResultsFragmentBinding;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionFragment;", "bottomSheet", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionFragment;", "getBinding", "()Lcom/expedia/packages/databinding/PackageSearchResultsFragmentBinding;", "binding", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    private PackageSearchResultsFragmentBinding _binding;
    private SearchSuggestionFragment bottomSheet;
    public BexApiContextInputProvider contextInputProvider;
    public EGMapMemoryLogger egMapMemoryLogger;
    public SortAndFilterViewModel filterViewModel;
    public PackagesWebViewNavUtils packagesWebViewNavUtils;
    public PackageDetailsPageFragmentViewModel psrDetailsPageViewModel;
    public InterfaceC83974a<PackagesSearchResultsFragmentViewModel> searchResultsViewModelProvider;
    public FilterSearchSuggestionViewModel searchSuggestionViewModel;
    public PSRSortAndFilterViewModel sortAndFilterViewModel;
    public StringSource stringSource;
    public TnLEvaluator tnLEvaluator;
    public ViewModelFactory viewModelFactory;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.psr.search.view.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PackagesSearchResultsFragment.viewModel_delegate$lambda$0(this.f53787d);
        }
    });

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPSR(C33756y c33756y, final NavigationControllerImpl navigationControllerImpl) {
        Routes.PSRListing pSRListing = Routes.PSRListing.INSTANCE;
        final PackagesSearchResultsFragmentViewModel viewModel = getViewModel();
        C36207i.m108290b(c33756y, pSRListing.getRouteDefinition().getRoutePath(), pSRListing.getRouteDefinition().getNavArguments(), null, C76975c.m241306c(1285913621, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$$inlined$composable$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1285913621, i14, -1, "com.expedia.packages.navigation.composable.<anonymous> (NavigationComponent.kt:35)");
                }
                viewModel.setNavigationController(navigationControllerImpl);
                interfaceC3048a.mo12271u(556929632);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                    interfaceC3048a.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                PackagesSearchResultsFragmentViewModel viewModel2 = this.getViewModel();
                PSRSortAndFilterViewModel sortAndFilterViewModel = this.getSortAndFilterViewModel();
                EGMapMemoryLogger egMapMemoryLogger = this.getEgMapMemoryLogger();
                interfaceC3048a.mo12271u(-951857722);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(navigationControllerImpl);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    final NavigationControllerImpl navigationControllerImpl2 = navigationControllerImpl;
                    objMo12199O2 = new Function2<ScreenRoute, List<? extends Pair<? extends String, ? extends Object>>, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$1$1

                        /* compiled from: PackagesSearchResultsFragment.kt */
                        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                        @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$1$1$1", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {MapConstants.MAP_PADDING}, m123677m = "invokeSuspend")
                        @SourceDebugExtension
                        /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$1$1$1 */
                        public static final class C167831 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                            final /* synthetic */ NavigationControllerImpl $controller;
                            final /* synthetic */ List<Pair<String, Object>> $params;
                            final /* synthetic */ ScreenRoute $route;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public C167831(NavigationControllerImpl navigationControllerImpl, ScreenRoute screenRoute, List<? extends Pair<String, ? extends Object>> list, Continuation<? super C167831> continuation) {
                                super(2, continuation);
                                this.$controller = navigationControllerImpl;
                                this.$route = screenRoute;
                                this.$params = list;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C167831(this.$controller, this.$route, this.$params, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object objM68194g = C23268a.m68194g();
                                int i14 = this.label;
                                if (i14 == 0) {
                                    ResultKt.m122984b(obj);
                                    NavigationControllerImpl navigationControllerImpl = this.$controller;
                                    ScreenRoute screenRoute = this.$route;
                                    Pair[] pairArr = (Pair[]) this.$params.toArray(new Pair[0]);
                                    NavigableRoute navigableRouteGeneratePath = ScreenRouteKt.generatePath(screenRoute, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                                    this.label = 1;
                                    if (navigationControllerImpl.navigateTo(navigableRouteGeneratePath, this) == objM68194g) {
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
                                return ((C167831) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(ScreenRoute screenRoute, List<? extends Pair<? extends String, ? extends Object>> list) {
                            invoke2(screenRoute, (List<? extends Pair<String, ? extends Object>>) list);
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(ScreenRoute route, List<? extends Pair<String, ? extends Object>> params) {
                            Intrinsics.checkNotNullParameter(route, "route");
                            Intrinsics.checkNotNullParameter(params, "params");
                            C84086k.m264625d(coroutineScope, null, null, new C167831(navigationControllerImpl2, route, params, null), 3, null);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function2 function2 = (Function2) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-951850526);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(navigationControllerImpl);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    final PackagesSearchResultsFragment packagesSearchResultsFragment = this;
                    final NavigationControllerImpl navigationControllerImpl3 = navigationControllerImpl;
                    objMo12199O3 = new Function0<Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$2$1

                        /* compiled from: PackagesSearchResultsFragment.kt */
                        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                        @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$2$1$1", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
                        /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSR$1$2$1$1 */
                        public static final class C167841 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                            final /* synthetic */ NavigationControllerImpl $controller;
                            int label;
                            final /* synthetic */ PackagesSearchResultsFragment this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C167841(PackagesSearchResultsFragment packagesSearchResultsFragment, NavigationControllerImpl navigationControllerImpl, Continuation<? super C167841> continuation) {
                                super(2, continuation);
                                this.this$0 = packagesSearchResultsFragment;
                                this.$controller = navigationControllerImpl;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C167841(this.this$0, this.$controller, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                C23268a.m68194g();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                                this.this$0.handleBackPress(this.$controller.getNavHostController());
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                                return ((C167841) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C84086k.m264625d(coroutineScope, null, null, new C167841(packagesSearchResultsFragment, navigationControllerImpl3, null), 3, null);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-951844781);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new PackagesSearchResultsFragment$addPSR$1$3$1(this);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Function2 function22 = (Function2) ((KFunction) objMo12199O4);
                interfaceC3048a.mo12271u(-951842516);
                boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q4 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new PackagesSearchResultsFragment$addPSR$1$4$1(this);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                Function1 function1 = (Function1) ((KFunction) objMo12199O5);
                interfaceC3048a.mo12271u(-951839641);
                boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12203Q5 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new PackagesSearchResultsFragment$addPSR$1$5$1(this);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                PackagesSearchResultsScreenKt.PackagesSearchResultsScreen(viewModel2, sortAndFilterViewModel, egMapMemoryLogger, function2, function0, function22, function1, (Function1) ((KFunction) objMo12199O6), interfaceC3048a, EGMapMemoryLogger.$stable << 6, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPSRDetailsPage(C33756y c33756y, final NavigationControllerImpl navigationControllerImpl) {
        Routes.PSRDetailsPage pSRDetailsPage = Routes.PSRDetailsPage.INSTANCE;
        final PackageDetailsPageFragmentViewModel psrDetailsPageViewModel = getPsrDetailsPageViewModel();
        C36207i.m108290b(c33756y, pSRDetailsPage.getRouteDefinition().getRoutePath(), pSRDetailsPage.getRouteDefinition().getNavArguments(), null, C76975c.m241306c(1285913621, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSRDetailsPage$$inlined$composable$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1285913621, i14, -1, "com.expedia.packages.navigation.composable.<anonymous> (NavigationComponent.kt:35)");
                }
                psrDetailsPageViewModel.setNavigationController(navigationControllerImpl);
                interfaceC3048a.mo12271u(1191635558);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                    interfaceC3048a.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                PackageDetailsPageFragmentViewModel psrDetailsPageViewModel2 = this.getPsrDetailsPageViewModel();
                interfaceC3048a.mo12271u(454087109);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(navigationControllerImpl);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    final PackagesSearchResultsFragment packagesSearchResultsFragment = this;
                    final NavigationControllerImpl navigationControllerImpl2 = navigationControllerImpl;
                    objMo12199O2 = new Function0<Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSRDetailsPage$1$1$1

                        /* compiled from: PackagesSearchResultsFragment.kt */
                        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                        @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSRDetailsPage$1$1$1$1", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
                        /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addPSRDetailsPage$1$1$1$1 */
                        public static final class C167851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                            final /* synthetic */ NavigationControllerImpl $controller;
                            int label;
                            final /* synthetic */ PackagesSearchResultsFragment this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C167851(PackagesSearchResultsFragment packagesSearchResultsFragment, NavigationControllerImpl navigationControllerImpl, Continuation<? super C167851> continuation) {
                                super(2, continuation);
                                this.this$0 = packagesSearchResultsFragment;
                                this.$controller = navigationControllerImpl;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C167851(this.this$0, this.$controller, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                C23268a.m68194g();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                                this.this$0.handleBackPress(this.$controller.getNavHostController());
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                                return ((C167851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C84086k.m264625d(coroutineScope, null, null, new C167851(packagesSearchResultsFragment, navigationControllerImpl2, null), 3, null);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                PackageDetailsPageScreenKt.PackageDetailsPageScreen(psrDetailsPageViewModel2, (Function0) objMo12199O2, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSortAndFilter(C33756y c33756y, final NavigationControllerImpl navigationControllerImpl) {
        Routes.SortAndFilter sortAndFilter = Routes.SortAndFilter.INSTANCE;
        final PSRSortAndFilterViewModel sortAndFilterViewModel = getSortAndFilterViewModel();
        C36207i.m108290b(c33756y, sortAndFilter.getRouteDefinition().getRoutePath(), sortAndFilter.getRouteDefinition().getNavArguments(), null, C76975c.m241306c(1285913621, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addSortAndFilter$$inlined$composable$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1285913621, i14, -1, "com.expedia.packages.navigation.composable.<anonymous> (NavigationComponent.kt:35)");
                }
                sortAndFilterViewModel.setNavigationController(navigationControllerImpl);
                interfaceC3048a.mo12271u(-1543828135);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                    interfaceC3048a.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                PSRSortAndFilterViewModel sortAndFilterViewModel2 = this.getSortAndFilterViewModel();
                interfaceC3048a.mo12271u(1751319300);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(navigationControllerImpl);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    final PackagesSearchResultsFragment packagesSearchResultsFragment = this;
                    final NavigationControllerImpl navigationControllerImpl2 = navigationControllerImpl;
                    objMo12199O2 = new Function0<Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addSortAndFilter$1$1$1

                        /* compiled from: PackagesSearchResultsFragment.kt */
                        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                        @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addSortAndFilter$1$1$1$1", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
                        /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$addSortAndFilter$1$1$1$1 */
                        public static final class C167861 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                            final /* synthetic */ NavigationControllerImpl $controller;
                            int label;
                            final /* synthetic */ PackagesSearchResultsFragment this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C167861(PackagesSearchResultsFragment packagesSearchResultsFragment, NavigationControllerImpl navigationControllerImpl, Continuation<? super C167861> continuation) {
                                super(2, continuation);
                                this.this$0 = packagesSearchResultsFragment;
                                this.$controller = navigationControllerImpl;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C167861(this.this$0, this.$controller, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                C23268a.m68194g();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                                this.this$0.handleBackPress(this.$controller.getNavHostController());
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                                return ((C167861) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C84086k.m264625d(coroutineScope, null, null, new C167861(packagesSearchResultsFragment, navigationControllerImpl2, null), 3, null);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1751325998);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new PackagesSearchResultsFragment$addSortAndFilter$1$2$1(this);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Function1 function1 = (Function1) ((KFunction) objMo12199O3);
                interfaceC3048a.mo12271u(1751328873);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new PackagesSearchResultsFragment$addSortAndFilter$1$3$1(this);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                SortAndFilterScreenKt.SortAndFilterScreen(sortAndFilterViewModel2, function0, function1, (Function1) ((KFunction) objMo12199O4), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    private final PackageSearchResultsFragmentBinding getBinding() {
        PackageSearchResultsFragmentBinding packageSearchResultsFragmentBinding = this._binding;
        Intrinsics.m123812g(packageSearchResultsFragmentBinding);
        return packageSearchResultsFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesSearchResultsFragmentViewModel getViewModel() {
        return (PackagesSearchResultsFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPress(C33721b0 controller) {
        if (controller.m100283f0()) {
            return;
        }
        requireActivity().getOnBackPressedDispatcher().m4808l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openWebView(String url, String title) {
        PackagesWebViewNavUtils packagesWebViewNavUtils = getPackagesWebViewNavUtils();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (title == null) {
            title = "";
        }
        packagesWebViewNavUtils.goToPSRWebView(contextRequireContext, url, title, getTnLEvaluator().getEvaluationData(TnLMVTValue.PACKAGES_DETAILS_PAGE_WEBVIEW_DYNAMIC_TITLE, true).getBucketValue() == 1, getTnLEvaluator().isVariantOne(TnLMVTValue.PACKAGES_DETAILS_PAGE_WEBVIEW_DARK_MODE, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesSearchResultsFragmentViewModel viewModel_delegate$lambda$0(PackagesSearchResultsFragment packagesSearchResultsFragment) {
        return (PackagesSearchResultsFragmentViewModel) packagesSearchResultsFragment.getViewModelFactory().newViewModel((Fragment) packagesSearchResultsFragment, (InterfaceC83974a) packagesSearchResultsFragment.getSearchResultsViewModelProvider());
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final EGMapMemoryLogger getEgMapMemoryLogger() {
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger != null) {
            return eGMapMemoryLogger;
        }
        Intrinsics.m123828w("egMapMemoryLogger");
        return null;
    }

    @NotNull
    public final SortAndFilterViewModel getFilterViewModel() {
        SortAndFilterViewModel sortAndFilterViewModel = this.filterViewModel;
        if (sortAndFilterViewModel != null) {
            return sortAndFilterViewModel;
        }
        Intrinsics.m123828w("filterViewModel");
        return null;
    }

    @NotNull
    public final PackagesWebViewNavUtils getPackagesWebViewNavUtils() {
        PackagesWebViewNavUtils packagesWebViewNavUtils = this.packagesWebViewNavUtils;
        if (packagesWebViewNavUtils != null) {
            return packagesWebViewNavUtils;
        }
        Intrinsics.m123828w("packagesWebViewNavUtils");
        return null;
    }

    @NotNull
    public final PackageDetailsPageFragmentViewModel getPsrDetailsPageViewModel() {
        PackageDetailsPageFragmentViewModel packageDetailsPageFragmentViewModel = this.psrDetailsPageViewModel;
        if (packageDetailsPageFragmentViewModel != null) {
            return packageDetailsPageFragmentViewModel;
        }
        Intrinsics.m123828w("psrDetailsPageViewModel");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<PackagesSearchResultsFragmentViewModel> getSearchResultsViewModelProvider() {
        InterfaceC83974a<PackagesSearchResultsFragmentViewModel> interfaceC83974a = this.searchResultsViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("searchResultsViewModelProvider");
        return null;
    }

    @NotNull
    public final FilterSearchSuggestionViewModel getSearchSuggestionViewModel() {
        FilterSearchSuggestionViewModel filterSearchSuggestionViewModel = this.searchSuggestionViewModel;
        if (filterSearchSuggestionViewModel != null) {
            return filterSearchSuggestionViewModel;
        }
        Intrinsics.m123828w("searchSuggestionViewModel");
        return null;
    }

    @NotNull
    public final PSRSortAndFilterViewModel getSortAndFilterViewModel() {
        PSRSortAndFilterViewModel pSRSortAndFilterViewModel = this.sortAndFilterViewModel;
        if (pSRSortAndFilterViewModel != null) {
            return pSRSortAndFilterViewModel;
        }
        Intrinsics.m123828w("sortAndFilterViewModel");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = PackageSearchResultsFragmentBinding.inflate(inflater, container, false);
        ComposeView root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        C10637Ui.setFullScreen(getContext(), true);
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getSearchSuggestionViewModel().setRegionId();
        ((ComposeView) view).setContent(C76975c.m241306c(-1777740789, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.onViewCreated.1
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
                    C3049b.m12472S(-1777740789, i14, -1, "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.onViewCreated.<anonymous> (PackagesSearchResultsFragment.kt:121)");
                }
                final PackagesSearchResultsFragment packagesSearchResultsFragment = PackagesSearchResultsFragment.this;
                C21575f.m63402a(0, 0, C76975c.m241308e(401952918, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.onViewCreated.1.1

                    /* compiled from: PackagesSearchResultsFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895241 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ PackagesSearchResultsFragment this$0;

                        public C895241(PackagesSearchResultsFragment packagesSearchResultsFragment) {
                            this.this$0 = packagesSearchResultsFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(C33724d NavigationControllerImpl) {
                            Intrinsics.checkNotNullParameter(NavigationControllerImpl, "$this$NavigationControllerImpl");
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PackagesSearchResultsFragment packagesSearchResultsFragment, NavigationControllerImpl navigationControllerImpl, C33756y NavigationComponent) {
                            Intrinsics.checkNotNullParameter(NavigationComponent, "$this$NavigationComponent");
                            packagesSearchResultsFragment.addPSR(NavigationComponent, navigationControllerImpl);
                            packagesSearchResultsFragment.addSortAndFilter(NavigationComponent, navigationControllerImpl);
                            packagesSearchResultsFragment.addPSRDetailsPage(NavigationComponent, navigationControllerImpl);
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
                                C3049b.m12472S(1881662526, i14, -1, "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (PackagesSearchResultsFragment.kt:123)");
                            }
                            C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0);
                            interfaceC3048a.mo12271u(-2087273846);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                            if (objMo12199O == companion.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.search.view.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PackagesSearchResultsFragment.C167871.AnonymousClass1.C895241.invoke$lambda$1$lambda$0((C33724d) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            final NavigationControllerImpl navigationControllerImpl = new NavigationControllerImpl(c33721b0M108295e, (Function1) objMo12199O);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier modifierM7306d = C1995c2.m7306d(companion2);
                            final PackagesSearchResultsFragment packagesSearchResultsFragment = this.this$0;
                            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7306d);
                            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.mo12169B()) {
                                interfaceC3048a.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, 1, null);
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7569d);
                            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.mo12169B()) {
                                interfaceC3048a.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Routes.PSRListing pSRListing = Routes.PSRListing.INSTANCE;
                            interfaceC3048a.mo12271u(-1927996365);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(packagesSearchResultsFragment) | interfaceC3048a.mo12203Q(navigationControllerImpl);
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.search.view.c
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PackagesSearchResultsFragment.C167871.AnonymousClass1.C895241.invoke$lambda$5$lambda$4$lambda$3$lambda$2(packagesSearchResultsFragment, navigationControllerImpl, (C33756y) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            NavigationComponentKt.NavigationComponent(pSRListing, navigationControllerImpl, (Function1) objMo12199O2, interfaceC3048a, 6);
                            interfaceC3048a.mo12244l();
                            interfaceC3048a.mo12244l();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(401952918, i15, -1, "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.onViewCreated.<anonymous>.<anonymous> (PackagesSearchResultsFragment.kt:122)");
                        }
                        C33416e.f126056a.m99020b(C76975c.m241308e(1881662526, true, new C895241(packagesSearchResultsFragment), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 384, 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setEgMapMemoryLogger(@NotNull EGMapMemoryLogger eGMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(eGMapMemoryLogger, "<set-?>");
        this.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public final void setFilterViewModel(@NotNull SortAndFilterViewModel sortAndFilterViewModel) {
        Intrinsics.checkNotNullParameter(sortAndFilterViewModel, "<set-?>");
        this.filterViewModel = sortAndFilterViewModel;
    }

    public final void setPackagesWebViewNavUtils(@NotNull PackagesWebViewNavUtils packagesWebViewNavUtils) {
        Intrinsics.checkNotNullParameter(packagesWebViewNavUtils, "<set-?>");
        this.packagesWebViewNavUtils = packagesWebViewNavUtils;
    }

    public final void setPsrDetailsPageViewModel(@NotNull PackageDetailsPageFragmentViewModel packageDetailsPageFragmentViewModel) {
        Intrinsics.checkNotNullParameter(packageDetailsPageFragmentViewModel, "<set-?>");
        this.psrDetailsPageViewModel = packageDetailsPageFragmentViewModel;
    }

    public final void setSearchResultsViewModelProvider(@NotNull InterfaceC83974a<PackagesSearchResultsFragmentViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.searchResultsViewModelProvider = interfaceC83974a;
    }

    public final void setSearchSuggestionViewModel(@NotNull FilterSearchSuggestionViewModel filterSearchSuggestionViewModel) {
        Intrinsics.checkNotNullParameter(filterSearchSuggestionViewModel, "<set-?>");
        this.searchSuggestionViewModel = filterSearchSuggestionViewModel;
    }

    public final void setSortAndFilterViewModel(@NotNull PSRSortAndFilterViewModel pSRSortAndFilterViewModel) {
        Intrinsics.checkNotNullParameter(pSRSortAndFilterViewModel, "<set-?>");
        this.sortAndFilterViewModel = pSRSortAndFilterViewModel;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setupSearchSuggestionDismissCallBack(@NotNull final InterfaceC5597e0<ShoppingTextInputField> textInput) {
        C78332b<SearchSuggestion> suggestionSelectedSubject;
        InterfaceC83962c interfaceC83962cSubscribe;
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        BaseSuggestionAdapterViewModel suggestionAdapterViewModel = getSearchSuggestionViewModel().getSuggestionAdapterViewModel();
        if (suggestionAdapterViewModel == null || (suggestionSelectedSubject = suggestionAdapterViewModel.getSuggestionSelectedSubject()) == null || (interfaceC83962cSubscribe = suggestionSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment.setupSearchSuggestionDismissCallBack.1

            /* compiled from: PackagesSearchResultsFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$setupSearchSuggestionDismissCallBack$1$2", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {259}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$setupSearchSuggestionDismissCallBack$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ SearchSuggestion $it;
                final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                int label;
                final /* synthetic */ PackagesSearchResultsFragment this$0;

                /* compiled from: PackagesSearchResultsFragment.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$setupSearchSuggestionDismissCallBack$1$2$1", m123675f = "PackagesSearchResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.packages.psr.search.view.PackagesSearchResultsFragment$setupSearchSuggestionDismissCallBack$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ SearchSuggestion $it;
                    final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
                    int label;
                    final /* synthetic */ PackagesSearchResultsFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(PackagesSearchResultsFragment packagesSearchResultsFragment, InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, SearchSuggestion searchSuggestion, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = packagesSearchResultsFragment;
                        this.$textInput = interfaceC5597e0;
                        this.$it = searchSuggestion;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$textInput, this.$it, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        ShoppingTextInputField shoppingTextInputFieldM276277a;
                        C23268a.m68194g();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        PSRSortAndFilterViewModel sortAndFilterViewModel = this.this$0.getSortAndFilterViewModel();
                        ShoppingTextInputField value = this.$textInput.getValue();
                        if (value != null) {
                            shoppingTextInputFieldM276277a = value.m276277a((65407 & 1) != 0 ? value.__typename : null, (65407 & 2) != 0 ? value.action : null, (65407 & 4) != 0 ? value.id : null, (65407 & 8) != 0 ? value.label : null, (65407 & 16) != 0 ? value.placeholder : null, (65407 & 32) != 0 ? value.primary : null, (65407 & 64) != 0 ? value.secondary : this.$it.getSuggestionV4().hotelId, (65407 & 128) != 0 ? value.selected : this.$it.getSuggestionV4().regionNames.shortName, (65407 & 256) != 0 ? value.typeaheadInfo : null, (65407 & 512) != 0 ? value.icon : null, (65407 & 1024) != 0 ? value.analytics : null, (65407 & 2048) != 0 ? value.multiSelections : null, (65407 & 4096) != 0 ? value.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? value.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.textInputEmitters : null, (65407 & 32768) != 0 ? value.shoppingSortAndFilterCommonFields : null);
                        } else {
                            shoppingTextInputFieldM276277a = null;
                        }
                        sortAndFilterViewModel.onSuggestionSelected(shoppingTextInputFieldM276277a);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(PackagesSearchResultsFragment packagesSearchResultsFragment, InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, SearchSuggestion searchSuggestion, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = packagesSearchResultsFragment;
                    this.$textInput = interfaceC5597e0;
                    this.$it = searchSuggestion;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, this.$textInput, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PackagesSearchResultsFragment packagesSearchResultsFragment = this.this$0;
                        AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(packagesSearchResultsFragment, this.$textInput, this.$it, null);
                        this.label = 1;
                        if (C4124p0.m18742b(packagesSearchResultsFragment, bVar, anonymousClass1, this) == objM68194g) {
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
                    return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(SearchSuggestion searchSuggestion) {
                TypeaheadInfo typeaheadInfo;
                ShoppingTextInputField value = textInput.getValue();
                if (value != null) {
                    PackagesSearchResultsFragment packagesSearchResultsFragment = this;
                    ShoppingTextInputField.TypeaheadInfo typeaheadInfo2 = value.getTypeaheadInfo();
                    if (typeaheadInfo2 != null && (typeaheadInfo = typeaheadInfo2.getTypeaheadInfo()) != null && typeaheadInfo.getIsDestination()) {
                        packagesSearchResultsFragment.getSearchSuggestionViewModel().setDestination(value.getId(), searchSuggestion.getSuggestionV4());
                    }
                }
                C84086k.m264625d(C4151y.m18797a(this), null, null, new AnonymousClass2(this, textInput, searchSuggestion, null), 3, null);
                SearchSuggestionFragment searchSuggestionFragment = this.bottomSheet;
                if (searchSuggestionFragment != null) {
                    searchSuggestionFragment.dismiss();
                }
                this.bottomSheet = null;
            }
        })) == null) {
            return;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void showSearchSuggestionBottomSheet(@NotNull ShoppingTextInputField field) {
        TypeaheadInfo typeaheadInfo;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        oe3 actionType;
        Intrinsics.checkNotNullParameter(field, "field");
        SearchSuggestionFragment searchSuggestionFragment = new SearchSuggestionFragment();
        this.bottomSheet = searchSuggestionFragment;
        FilterSearchSuggestionViewModel searchSuggestionViewModel = getSearchSuggestionViewModel();
        String id4 = field.getId();
        String label = field.getLabel();
        if (label == null) {
            label = "";
        }
        String placeholder = field.getPlaceholder();
        if (placeholder == null) {
            placeholder = "";
        }
        ShoppingTextInputField.Action action = field.getAction();
        FilterAction filterAction = (action == null || (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) == null || (actionType = shoppingSortAndFilterAction.getActionType()) == null) ? null : ShoppingCompositeFilterAdapterKt.toFilterAction(actionType);
        String selected = field.getSelected();
        if (selected == null) {
            selected = "";
        }
        ShoppingTextInputField.TypeaheadInfo typeaheadInfo2 = field.getTypeaheadInfo();
        searchSuggestionFragment.setAdapter(searchSuggestionViewModel.getSearchSuggestionAdapter(new TextInputFilterOptions(id4, label, placeholder, selected, filterAction, FilterExtensionsKt.toFilterAnalytics(field.getAnalytics().getClientSideAnalytics()), (typeaheadInfo2 == null || (typeaheadInfo = typeaheadInfo2.getTypeaheadInfo()) == null) ? false : typeaheadInfo.getIsDestination())));
        SearchSuggestionFragment searchSuggestionFragment2 = this.bottomSheet;
        if (searchSuggestionFragment2 != null) {
            searchSuggestionFragment2.show(requireActivity().getSupportFragmentManager(), (String) null);
        }
    }
}
