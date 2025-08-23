package com.expedia.packages.cars.results.view;

import android.content.Context;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1991b2;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import bq1.C6871q;
import bq1.EnumC6872r;
import bq1.FooterLoaderData;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.ErrorScreenKt;
import com.expedia.cars.components.LoadingContentKt;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultViewState;
import com.expedia.cars.search.CarSearchResultsEffect;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.CarsErrorContent;
import com.expedia.cars.search.SearchResultsScreenKt;
import com.expedia.flights.data.StepIndicatorState;
import com.expedia.packages.C16389R;
import com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt;
import com.expedia.packages.cars.results.viewmodel.PackageCarSearchResultViewState;
import com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel;
import com.expedia.packages.cars.results.viewmodel.PackagesCarToolbarData;
import com.expedia.packages.common.FlowWithLifecycleKt;
import com.expedia.packages.common.composables.PackagesStepIndicatorStepIndicatorKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29275d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import md0.um0;
import md3.AbstractC52073a;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33519j;
import p427m7.C46343a;
import p427m7.C46344b;
import p579rl.CarsSearchResultsQuery;
import p658v0.C76975c;
import p723x0.C81225c;
import p760y0.SnapshotStateMap;
import sb3.AbstractC68185j;
import uz2.AbstractC76863d;
import vq1.C78228k;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesCarResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001ai\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aA\u0010#\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b#\u0010$¨\u0006(²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020%8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;", "viewModel", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function1;", "", "onNavigate", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "action", "openWeb", "PackagesCarResultsScreen", "(Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/search/CarSearchResultViewState;", "viewState", "Lmd0/ak2;", "packageType", "onLoadingComplete", "LoadingScreen", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/search/CarSearchResultViewState;Lmd0/ak2;Lcom/expedia/bookings/tnl/TnLEvaluator;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/packages/cars/results/viewmodel/PackageCarSearchResultViewState;", "state", "StepIndicator", "(Landroidx/compose/ui/Modifier;Lcom/expedia/packages/cars/results/viewmodel/PackageCarSearchResultViewState;Landroidx/compose/runtime/a;II)V", "Law3/i;", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "effect", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "ObserveEffects", "(Law3/i;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "showLoadingScreen", "showExitFadeTransition", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarResultsScreenKt {

    /* compiled from: PackagesCarResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$PackagesCarResultsScreen$1 */
    public static final class C164031 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ boolean $isDarkMode;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ InterfaceC53426d3<PackageCarSearchResultViewState> $state$delegate;

        public C164031(boolean z14, Function0<Unit> function0, InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3) {
            this.$isDarkMode = z14;
            this.$onBackPressed = function0;
            this.$state$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSToolBarTitleItem eGDSToolBarTitleItem;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1644322490, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsScreen.<anonymous> (PackagesCarResultsScreen.kt:114)");
            }
            EnumC54975x enumC54975x = this.$isDarkMode ? EnumC54975x.f217496e : EnumC54975x.f217497f;
            PackagesCarToolbarData toolbarData = PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(this.$state$delegate).getToolbarData();
            if (toolbarData != null) {
                InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3 = this.$state$delegate;
                eGDSToolBarTitleItem = new EGDSToolBarTitleItem(PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).isFirstTimeLoading() ? "" : toolbarData.getTitleText(), PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).isFirstTimeLoading() ? "" : toolbarData.getSubtitleText(), null, 4, null);
            } else {
                eGDSToolBarTitleItem = null;
            }
            EGDSToolBarTitleItem eGDSToolBarTitleItem2 = eGDSToolBarTitleItem;
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            interfaceC3048a.mo12271u(-23022755);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onBackPressed);
            final Function0<Unit> function0 = this.$onBackPressed;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.cars.results.view.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsScreenKt.C164031.invoke$lambda$2$lambda$1(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, "Back", (Function0) objMo12199O, 6, null), eGDSToolBarTitleItem2, null, 8, null), null, null, interfaceC3048a, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackagesCarResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$PackagesCarResultsScreen$2 */
    public static final class C164042 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ boolean $appShellTnlEnabled;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ C46343a<CarsSearchResultsQuery.CarSearchListing> $results;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showLoadingScreen$delegate;
        final /* synthetic */ InterfaceC53426d3<PackageCarSearchResultViewState> $state$delegate;
        final /* synthetic */ TnLEvaluator $tnLEvaluator;
        final /* synthetic */ PackagesCarResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C164042(Function1<? super CarSearchResultsEvent, Unit> function1, LazyListState lazyListState, InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3, C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a, Function1<? super String, Unit> function12, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, TnLEvaluator tnLEvaluator, PackagesCarResultsViewModel packagesCarResultsViewModel) {
            this.$action = function1;
            this.$listState = lazyListState;
            this.$state$delegate = interfaceC53426d3;
            this.$results = c46343a;
            this.$onNavigate = function12;
            this.$appShellTnlEnabled = z14;
            this.$showLoadingScreen$delegate = interfaceC53449i1;
            this.$tnLEvaluator = tnLEvaluator;
            this.$viewModel = packagesCarResultsViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$2$lambda$1(C46343a c46343a, Function1 function1, Function1 function12, final InterfaceC53426d3 interfaceC53426d3, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-2049446429, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$PackagesCarResultsScreen$2$1$1$1$1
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
                        C3049b.m12472S(-2049446429, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesCarResultsScreen.kt:158)");
                    }
                    PackagesCarResultsScreenKt.StepIndicator(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3), interfaceC3048a, (StepIndicatorState.$stable << 3) | 6, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 3, null);
            SearchResultsScreenKt.scrollableContent$default(LazyColumn, PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState(), c46343a, new SnapshotStateMap(), function1, function12, C53513x2.m167685f(ViewType.SRP, null, 2, null), null, new Function1() { // from class: com.expedia.packages.cars.results.view.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesCarResultsScreenKt.C164042.invoke$lambda$7$lambda$2$lambda$1$lambda$0((CarsInteraction) obj);
                }
            }, null, 256, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$2$lambda$1$lambda$0(CarsInteraction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$7$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$7$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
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
                C3049b.m12472S(904273761, i15, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsScreen.<anonymous> (PackagesCarResultsScreen.kt:135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7571f(companion, 0.0f, 1, null), padding);
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            Modifier modifierM7308f = C1995c2.m7308f(C1991b2.m7284a(C1882e.m6778d(modifierM7347j, c18516a.m46865F0(interfaceC3048a, i16), null, 2, null), padding));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12802e = companion2.m12802e();
            final Function1<CarSearchResultsEvent, Unit> function1 = this.$action;
            LazyListState lazyListState = this.$listState;
            final InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3 = this.$state$delegate;
            final C46343a<CarsSearchResultsQuery.CarSearchListing> c46343a = this.$results;
            final Function1<String, Unit> function12 = this.$onNavigate;
            boolean z14 = this.$appShellTnlEnabled;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showLoadingScreen$delegate;
            TnLEvaluator tnLEvaluator = this.$tnLEvaluator;
            PackagesCarResultsViewModel packagesCarResultsViewModel = this.$viewModel;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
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
            if (PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState().getError() != null) {
                interfaceC3048a.mo12271u(905738165);
                CarsErrorContent error = PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState().getError();
                Intrinsics.m123812g(error);
                ErrorScreenKt.ErrorScreen(error, PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState().getFareFinderState(), function1, false, null, interfaceC3048a, CarsErrorContent.$stable | 3072, 16);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(906141599);
                InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(999067056);
                boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3) | interfaceC3048a.mo12203Q(c46343a) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(function12);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.cars.results.view.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesCarResultsScreenKt.C164042.invoke$lambda$7$lambda$2$lambda$1(c46343a, function1, function12, interfaceC53426d3, (InterfaceC2252x) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C2080b.m7739a(modifierM7571f, lazyListState, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 6, 248);
                interfaceC3048a.mo12271u(999095959);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048a.mo12262r();
                if (PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).isFirstTimeLoading() || (invoke$lambda$7$lambda$4(interfaceC53449i12) && z14)) {
                    interfaceC3048a.mo12271u(907575349);
                    C1811f.m6367g(PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$3(interfaceC53449i1), null, null, C1836s.m6524q(C76914j.m240974n(200, 0, null, 6, null), 0.0f, 2, null), null, C76975c.m241308e(-619848092, true, new PackagesCarResultsScreenKt$PackagesCarResultsScreen$2$1$2(tnLEvaluator, interfaceC53449i1, packagesCarResultsViewModel, interfaceC53449i12, interfaceC53426d3), interfaceC3048a, 54), interfaceC3048a, 199680, 22);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(908448309);
                    if (PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState().isLoading()) {
                        Modifier modifierM7571f2 = C2043r1.m7571f(C1882e.m6778d(C3519q2.m15206a(companion, "PkgDefaultLoadingScreen"), c18516a.m46865F0(interfaceC3048a, i16), null, 2, null), 0.0f, 1, null);
                        InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7571f2);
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                        LoadingContentKt.CarLoadingScreen(interfaceC3048a, 0);
                        interfaceC3048a.mo12244l();
                    }
                    interfaceC3048a.mo12262r();
                }
                if (PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(interfaceC53426d3).getCarSearchResultViewState().getShowLoader()) {
                    C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, "PackageCSRLoadingSpinner"), null, interfaceC3048a, AbstractC68185j.c.f272778j | 48, 4);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackagesCarResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ak2.values().length];
            try {
                iArr[ak2.f187878g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ak2.f187882k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ak2.f187880i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void LoadingScreen(Modifier modifier, @NotNull final CarSearchResultViewState viewState, @NotNull final ak2 packageType, @NotNull final TnLEvaluator tnLEvaluator, @NotNull final Function0<Unit> onLoadingComplete, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z14;
        String string;
        String string2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(onLoadingComplete, "onLoadingComplete");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(848365822);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(viewState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(packageType) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tnLEvaluator) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLoadingComplete) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(848365822, i16, -1, "com.expedia.packages.cars.results.view.LoadingScreen (PackagesCarResultsScreen.kt:230)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(249675019);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new AbstractC76863d.Loading(null, null, 2, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(viewState.isLoading());
            interfaceC3048aMo12172C.mo12271u(249678465);
            boolean z15 = (i16 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new PackagesCarResultsScreenKt$LoadingScreen$1$1(viewState, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier modifier5 = modifier4;
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(modifier4, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i18 = WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
            if (i18 == 1) {
                z14 = false;
                string = C0149a.getString(context, C16389R.string.packages_fc_csr_loading_header);
                string2 = C0149a.getString(context, C16389R.string.packages_fc_csr_loading_sub_header);
            } else if (i18 != 2) {
                if (i18 != 3) {
                    z14 = false;
                    string2 = null;
                } else {
                    z14 = false;
                    string2 = null;
                    if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.PACKAGES_ENABLE_HC_AND_FHC_ON_NATIVE, false, 2, null)) {
                        string = C0149a.getString(context, C16389R.string.packages_fhc_csr_loading_header);
                        string2 = C0149a.getString(context, C16389R.string.packages_fhc_csr_loading_sub_header);
                    }
                }
                string = "";
            } else {
                z14 = false;
                string2 = null;
                if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.PACKAGES_ENABLE_HC_AND_FHC_ON_NATIVE, false, 2, null)) {
                    string = C0149a.getString(context, C16389R.string.packages_hc_csr_loading_header);
                    string2 = C0149a.getString(context, C16389R.string.packages_hc_csr_loading_sub_header);
                } else {
                    string = "";
                }
            }
            int i19 = i16;
            um0 um0Var = um0.f202303j;
            boolean z16 = true;
            String str = string2;
            EnumC6872r enumC6872r = EnumC6872r.f35862h;
            String string3 = C0149a.getString(context, C16389R.string.packages_csr_loading_footer_message);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            FooterLoaderData footerLoaderData = new FooterLoaderData(string3, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null));
            interfaceC3048aMo12172C.mo12271u(-1835132682);
            if ((57344 & i19) != 16384) {
                z16 = false;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.packages.cars.results.view.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsScreenKt.LoadingScreen$lambda$10$lambda$9$lambda$8(onLoadingComplete);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C6871q.m29552f(interfaceC53449i1, string, um0Var, str, null, footerLoaderData, enumC6872r, (Function0) objMo12199O3, interfaceC3048aMo12172C, (FooterLoaderData.f35808c << 15) | 1573254, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.cars.results.view.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesCarResultsScreenKt.LoadingScreen$lambda$11(modifier3, viewState, packageType, tnLEvaluator, onLoadingComplete, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingScreen$lambda$10$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingScreen$lambda$11(Modifier modifier, CarSearchResultViewState carSearchResultViewState, ak2 ak2Var, TnLEvaluator tnLEvaluator, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LoadingScreen(modifier, carSearchResultViewState, ak2Var, tnLEvaluator, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ObserveEffects(@NotNull final InterfaceC5604i<? extends CarSearchResultsEffect> effect, @NotNull final C2749h3 snackBarHostState, @NotNull final InterfaceC84103o0 coroutineScope, @NotNull final Function1<? super String, Unit> openWeb, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object packagesCarResultsScreenKt$ObserveEffects$1$1;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(openWeb, "openWeb");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2065134666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(effect) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openWeb) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2065134666, i16, -1, "com.expedia.packages.cars.results.view.ObserveEffects (PackagesCarResultsScreen.kt:320)");
            }
            interfaceC3048aMo12172C.mo12271u(1446729276);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(effect) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                packagesCarResultsScreenKt$ObserveEffects$1$1 = new PackagesCarResultsScreenKt$ObserveEffects$1$1(effect, openWeb, coroutineScope, snackBarHostState, null);
                interfaceC3048aMo12172C.mo12187I(packagesCarResultsScreenKt$ObserveEffects$1$1);
            } else {
                packagesCarResultsScreenKt$ObserveEffects$1$1 = objMo12199O;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(effect, (Function2) packagesCarResultsScreenKt$ObserveEffects$1$1, interfaceC3048aMo12172C, i16 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.cars.results.view.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesCarResultsScreenKt.ObserveEffects$lambda$17(effect, snackBarHostState, coroutineScope, openWeb, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObserveEffects$lambda$17(InterfaceC5604i interfaceC5604i, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ObserveEffects(interfaceC5604i, c2749h3, interfaceC84103o0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PackagesCarResultsScreen(@NotNull final PackagesCarResultsViewModel viewModel, @NotNull final TnLEvaluator tnLEvaluator, @NotNull final Function0<Unit> onBackPressed, @NotNull final Function1<? super String, Unit> onNavigate, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, @NotNull final Function1<? super String, Unit> openWeb, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(openWeb, "openWeb");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-839492769);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tnLEvaluator) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openWeb) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-839492769, i15, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsScreen (PackagesCarResultsScreen.kt:88)");
            }
            C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3);
            C46343a c46343aM145996b = C46344b.m145996b(FlowWithLifecycleKt.rememberFlowWithLifecycle(viewModel.getSearchResults(), null, null, interfaceC3048aMo12172C, 0, 6), null, interfaceC3048aMo12172C, 0, 1);
            LazyListState lazyListStateRememberLazyListState = SearchResultsScreenKt.rememberLazyListState(c46343aM145996b, interfaceC3048aMo12172C, C46343a.f185816h);
            InterfaceC53426d3 interfaceC53426d3RememberStateWithLifecycle = FlowWithLifecycleKt.rememberStateWithLifecycle(viewModel.getViewState(), null, null, interfaceC3048aMo12172C, 0, 6);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1717400657);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.cars.results.view.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$2$lambda$1();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            boolean zIsDarkModeOn = UtilsExtensionsKt.isDarkModeOn((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            boolean shouldShowAppShellMotion = viewModel.getShouldShowAppShellMotion();
            ObserveEffects(viewModel.getEffect(), c2831w2M11213g.getSnackbarHostState(), coroutineScope, openWeb, interfaceC3048aMo12172C, (i15 >> 6) & 7168);
            C2821u2.m11207a(null, c2831w2M11213g, C76975c.m241308e(1644322490, true, new C164031(zIsDarkModeOn, onBackPressed, interfaceC53426d3RememberStateWithLifecycle), interfaceC3048aMo12172C, 54), null, ComposableSingletons$PackagesCarResultsScreenKt.INSTANCE.m280021getLambda1$packages_release(), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(904273761, true, new C164042(action, lazyListStateRememberLazyListState, interfaceC53426d3RememberStateWithLifecycle, c46343aM145996b, onNavigate, shouldShowAppShellMotion, interfaceC53449i1, tnLEvaluator, viewModel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24960, 12582912, 98281);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.cars.results.view.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$5(viewModel, tnLEvaluator, onBackPressed, onNavigate, action, openWeb, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageCarSearchResultViewState PackagesCarResultsScreen$lambda$0(InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 PackagesCarResultsScreen$lambda$2$lambda$1() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PackagesCarResultsScreen$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PackagesCarResultsScreen$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesCarResultsScreen$lambda$5(PackagesCarResultsViewModel packagesCarResultsViewModel, TnLEvaluator tnLEvaluator, Function0 function0, Function1 function1, Function1 function12, Function1 function13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackagesCarResultsScreen(packagesCarResultsViewModel, tnLEvaluator, function0, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void StepIndicator(final Modifier modifier, @NotNull final PackageCarSearchResultViewState state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1212302578);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1212302578, i16, -1, "com.expedia.packages.cars.results.view.StepIndicator (PackagesCarResultsScreen.kt:292)");
            }
            StepIndicatorState stepIndicatorState = state.getStepIndicatorState();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier modifierM245698a = C78228k.m245698a(modifier, !(stepIndicatorState instanceof StepIndicatorState.Error), new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt.StepIndicator.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, InterfaceC3048a interfaceC3048a2, Integer num) {
                    return invoke(modifier2, interfaceC3048a2, num.intValue());
                }

                public final Modifier invoke(Modifier composedConditional, InterfaceC3048a interfaceC3048a2, int i18) {
                    Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                    interfaceC3048a2.mo12271u(185484385);
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(185484385, i18, -1, "com.expedia.packages.cars.results.view.StepIndicator.<anonymous> (PackagesCarResultsScreen.kt:298)");
                    }
                    Modifier modifierM7352o = C1998d1.m7352o(composedConditional, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    interfaceC3048a2.mo12262r();
                    return modifierM7352o;
                }
            });
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245698a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            NamedDrawableFinder namedDrawableFinder = new NamedDrawableFinder(context);
            interfaceC3048aMo12172C.mo12271u(1832327414);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.cars.results.view.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsScreenKt.StepIndicator$lambda$14$lambda$13$lambda$12(((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            PackagesStepIndicatorStepIndicatorKt.PackagesStepIndicatorStepIndicator(stepIndicatorState, namedDrawableFinder, (Function1) objMo12199O, ComposableSingletons$PackagesCarResultsScreenKt.INSTANCE.m280022getLambda2$packages_release(), interfaceC3048aMo12172C, StepIndicatorState.$stable | 3456 | (NamedDrawableFinder.$stable << 3));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.cars.results.view.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesCarResultsScreenKt.StepIndicator$lambda$15(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepIndicator$lambda$14$lambda$13$lambda$12(int i14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepIndicator$lambda$15(Modifier modifier, PackageCarSearchResultViewState packageCarSearchResultViewState, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        StepIndicator(modifier, packageCarSearchResultViewState, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
