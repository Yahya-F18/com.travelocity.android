package com.expedia.search.p140ui.startsearch;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.EGActionHandler;
import com.expedia.bookings.androidcommon.action.NavigateToFlightsListingAction;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.action.RetryAction;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.Action;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.search.p140ui.startsearch.StartSearchFragment;
import com.expedia.search.p141vo.StartSearchState;
import com.expedia.search.performance.SearchKeyComponents;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import gq2.EnumC30575c;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: StartSearchFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R(\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006W²\u0006\f\u0010V\u001a\u00020U8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/search/ui/startsearch/StartSearchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "searchParams", "", "navigateToSRPAction", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "getDeepLinkIntentFactory", "()Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "setDeepLinkIntentFactory", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "Lcom/expedia/search/ui/startsearch/StartSearchViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/search/ui/startsearch/StartSearchViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "blockComposer", "Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "getBlockComposer", "()Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "setBlockComposer", "(Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;)V", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "actionHandler", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "getActionHandler", "()Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "setActionHandler", "(Lcom/expedia/bookings/androidcommon/action/EGActionHandler;)V", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "setHotelLauncher", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/search/utils/SearchFormParamsManager;", "getSearchFormParamsManager", "()Lcom/expedia/search/utils/SearchFormParamsManager;", "setSearchFormParamsManager", "(Lcom/expedia/search/utils/SearchFormParamsManager;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/search/vo/StartSearchState;", "state", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class StartSearchFragment extends Fragment {
    public static final int $stable = 8;
    public EGActionHandler actionHandler;
    public LazyBlockComposer blockComposer;
    public DeepLinkIntentFactory deepLinkIntentFactory;
    public HotelLauncher hotelLauncher;
    public SearchFormHelper searchFormHelper;
    public SearchFormParamsManager searchFormParamsManager;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    public StartSearchFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.search.ui.startsearch.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54968d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(StartSearchViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StartSearchViewModel getViewModel() {
        return (StartSearchViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToSRPAction(LodgingSRPParams searchParams) {
        HotelSearchParams hotelSearchParamsCreateHotelSearchParams$default = SearchFormHelper.createHotelSearchParams$default(getSearchFormHelper(), searchParams, null, null, 6, null);
        getSearchFormParamsManager().updateHotelSearchParams(hotelSearchParamsCreateHotelSearchParams$default);
        HotelLauncher hotelLauncher = getHotelLauncher();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        hotelLauncher.startSharedUILodgingSearchForm(contextRequireContext, hotelSearchParamsCreateHotelSearchParams$default);
    }

    @NotNull
    public final EGActionHandler getActionHandler() {
        EGActionHandler eGActionHandler = this.actionHandler;
        if (eGActionHandler != null) {
            return eGActionHandler;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
    }

    @NotNull
    public final LazyBlockComposer getBlockComposer() {
        LazyBlockComposer lazyBlockComposer = this.blockComposer;
        if (lazyBlockComposer != null) {
            return lazyBlockComposer;
        }
        Intrinsics.m123828w("blockComposer");
        return null;
    }

    @NotNull
    public final DeepLinkIntentFactory getDeepLinkIntentFactory() {
        DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
        if (deepLinkIntentFactory != null) {
            return deepLinkIntentFactory;
        }
        Intrinsics.m123828w("deepLinkIntentFactory");
        return null;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        HotelLauncher hotelLauncher = this.hotelLauncher;
        if (hotelLauncher != null) {
            return hotelLauncher;
        }
        Intrinsics.m123828w("hotelLauncher");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SearchFormParamsManager getSearchFormParamsManager() {
        SearchFormParamsManager searchFormParamsManager = this.searchFormParamsManager;
        if (searchFormParamsManager != null) {
            return searchFormParamsManager;
        }
        Intrinsics.m123828w("searchFormParamsManager");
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
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getViewModel().startSearchPerformanceTracker(SearchKeyComponents.SearchScreen.SEARCH_LOB);
        return inflater.inflate(C10001R.layout.compose_view_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        StartSearchViewModel.refresh$default(getViewModel(), true, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ComposeView) view).setContent(C76975c.m241306c(744898598, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment.onViewCreated.1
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
                    C3049b.m12472S(744898598, i14, -1, "com.expedia.search.ui.startsearch.StartSearchFragment.onViewCreated.<anonymous> (StartSearchFragment.kt:77)");
                }
                final StartSearchFragment startSearchFragment = StartSearchFragment.this;
                AppThemeKt.AppTheme(C76975c.m241308e(1282407761, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.startsearch.StartSearchFragment.onViewCreated.1.1

                    /* compiled from: StartSearchFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.search.ui.startsearch.StartSearchFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895661 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ StartSearchFragment this$0;

                        public C895661(StartSearchFragment startSearchFragment) {
                            this.this$0 = startSearchFragment;
                        }

                        private static final StartSearchState invoke$lambda$0(InterfaceC53426d3<StartSearchState> interfaceC53426d3) {
                            return interfaceC53426d3.getValue();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(StartSearchFragment startSearchFragment, Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it instanceof RetryAction) {
                                StartSearchViewModel.refresh$default(startSearchFragment.getViewModel(), true, false, 2, null);
                            } else if (it instanceof NavigateToLodgingSRPAction) {
                                startSearchFragment.navigateToSRPAction(((NavigateToLodgingSRPAction) it).getSearchParams());
                            } else if (it instanceof NavigateToFlightsListingAction) {
                                Context contextRequireContext = startSearchFragment.requireContext();
                                DeepLinkIntentFactory deepLinkIntentFactory = startSearchFragment.getDeepLinkIntentFactory();
                                Context contextRequireContext2 = startSearchFragment.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                Uri uri = Uri.parse(((Action) it).getResource());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                contextRequireContext.startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(deepLinkIntentFactory, contextRequireContext2, uri, false, false, false, false, 56, null));
                            } else {
                                startSearchFragment.getSearchFormHelper().setLodgingSearchFormCalledFrom(EnumC30575c.f114242e);
                                startSearchFragment.getSearchFormHelper().setLodgingSearchEntryFromRecentSearches(true);
                                startSearchFragment.getActionHandler().handleAction(it, startSearchFragment.requireContext(), null, null);
                            }
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(StartSearchFragment startSearchFragment) {
                            startSearchFragment.getViewModel().refresh(true, true);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
                            Intrinsics.checkNotNullParameter(padding, "padding");
                            if ((i14 & 6) == 0) {
                                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
                            }
                            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(349696979, i14, -1, "com.expedia.search.ui.startsearch.StartSearchFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (StartSearchFragment.kt:79)");
                            }
                            StartSearchState startSearchStateInvoke$lambda$0 = invoke$lambda$0(C53493s2.m167614a(this.this$0.getViewModel().getState(), new StartSearchState(C41063f.m123527n(), false, false, 6, null), null, interfaceC3048a, 0, 2));
                            LazyBlockComposer blockComposer = this.this$0.getBlockComposer();
                            interfaceC3048a.mo12271u(-238827639);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final StartSearchFragment startSearchFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.search.ui.startsearch.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return StartSearchFragment.C178671.AnonymousClass1.C895661.invoke$lambda$2$lambda$1(startSearchFragment, obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function1 function1 = (Function1) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-238774748);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                            final StartSearchFragment startSearchFragment2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: com.expedia.search.ui.startsearch.c
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return StartSearchFragment.C178671.AnonymousClass1.C895661.invoke$lambda$4$lambda$3(startSearchFragment2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            StartSearchScreenKt.StartSearchScreen(startSearchStateInvoke$lambda$0, blockComposer, function1, (Function0) objMo12199O2, C1998d1.m7347j(Modifier.INSTANCE, padding), null, C71330i.m223057b(C10001R.string.search, interfaceC3048a, 0), C1998d1.m7340c(0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 1, null), interfaceC3048a, 0, 32);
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
                            C3049b.m12472S(1282407761, i15, -1, "com.expedia.search.ui.startsearch.StartSearchFragment.onViewCreated.<anonymous>.<anonymous> (StartSearchFragment.kt:78)");
                        }
                        C2821u2.m11207a(null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(349696979, true, new C895661(startSearchFragment), interfaceC3048a2, 54), interfaceC3048a2, 0, 12582912, 131071);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public final void setActionHandler(@NotNull EGActionHandler eGActionHandler) {
        Intrinsics.checkNotNullParameter(eGActionHandler, "<set-?>");
        this.actionHandler = eGActionHandler;
    }

    public final void setBlockComposer(@NotNull LazyBlockComposer lazyBlockComposer) {
        Intrinsics.checkNotNullParameter(lazyBlockComposer, "<set-?>");
        this.blockComposer = lazyBlockComposer;
    }

    public final void setDeepLinkIntentFactory(@NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "<set-?>");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public final void setHotelLauncher(@NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "<set-?>");
        this.hotelLauncher = hotelLauncher;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormParamsManager(@NotNull SearchFormParamsManager searchFormParamsManager) {
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "<set-?>");
        this.searchFormParamsManager = searchFormParamsManager;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
