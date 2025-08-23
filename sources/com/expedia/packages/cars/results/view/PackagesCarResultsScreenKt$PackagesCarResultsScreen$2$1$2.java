package com.expedia.packages.cars.results.view;

import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.search.CarSearchResultViewState;
import com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt;
import com.expedia.packages.cars.results.viewmodel.PackageCarSearchResultViewState;
import com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;

/* compiled from: PackagesCarResultsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarResultsScreenKt$PackagesCarResultsScreen$2$1$2 implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ InterfaceC53449i1<Boolean> $showExitFadeTransition$delegate;
    final /* synthetic */ InterfaceC53449i1<Boolean> $showLoadingScreen$delegate;
    final /* synthetic */ InterfaceC53426d3<PackageCarSearchResultViewState> $state$delegate;
    final /* synthetic */ TnLEvaluator $tnLEvaluator;
    final /* synthetic */ PackagesCarResultsViewModel $viewModel;

    public PackagesCarResultsScreenKt$PackagesCarResultsScreen$2$1$2(TnLEvaluator tnLEvaluator, InterfaceC53449i1<Boolean> interfaceC53449i1, PackagesCarResultsViewModel packagesCarResultsViewModel, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53426d3<PackageCarSearchResultViewState> interfaceC53426d3) {
        this.$tnLEvaluator = tnLEvaluator;
        this.$showLoadingScreen$delegate = interfaceC53449i1;
        this.$viewModel = packagesCarResultsViewModel;
        this.$showExitFadeTransition$delegate = interfaceC53449i12;
        this.$state$delegate = interfaceC53426d3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PackagesCarResultsViewModel packagesCarResultsViewModel, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$4(interfaceC53449i1, false);
        PackagesCarResultsScreenKt.C164042.invoke$lambda$7$lambda$5(interfaceC53449i12, true);
        packagesCarResultsViewModel.setLoadingScreenTracker();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC1813g, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3049b.m12463J()) {
            C3049b.m12472S(-619848092, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsScreen.<anonymous>.<anonymous>.<anonymous> (PackagesCarResultsScreen.kt:187)");
        }
        if (PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$3(this.$showLoadingScreen$delegate) || PackagesCarResultsScreenKt.C164042.invoke$lambda$7$lambda$4(this.$showExitFadeTransition$delegate)) {
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PkgNewLoadingScreen");
            CarSearchResultViewState carSearchResultViewState = PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(this.$state$delegate).getCarSearchResultViewState();
            ak2 packageType = PackagesCarResultsScreenKt.PackagesCarResultsScreen$lambda$0(this.$state$delegate).getPackageType();
            TnLEvaluator tnLEvaluator = this.$tnLEvaluator;
            interfaceC3048a.mo12271u(-971231057);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$showLoadingScreen$delegate) | interfaceC3048a.mo12203Q(this.$viewModel);
            final PackagesCarResultsViewModel packagesCarResultsViewModel = this.$viewModel;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showLoadingScreen$delegate;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showExitFadeTransition$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.cars.results.view.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsScreenKt$PackagesCarResultsScreen$2$1$2.invoke$lambda$1$lambda$0(packagesCarResultsViewModel, interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            PackagesCarResultsScreenKt.LoadingScreen(modifierM15206a, carSearchResultViewState, packageType, tnLEvaluator, (Function0) objMo12199O, interfaceC3048a, 6, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
