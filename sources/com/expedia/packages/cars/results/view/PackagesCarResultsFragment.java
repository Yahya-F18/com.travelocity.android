package com.expedia.packages.cars.results.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.C13193R;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.cars.results.view.PackagesCarResultsFragment;
import com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel;
import com.expedia.packages.cars.sortAndFilter.PackagesCarSortAndFilterScreenKt;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p658v0.C76975c;
import xt3.InterfaceC83974a;

/* compiled from: PackagesCarResultsFragment.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010B\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lcom/expedia/packages/cars/results/view/PackagesCarResultsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Li7/y;", "Li7/p;", "navController", "", "addSRP", "(Li7/y;Li7/p;)V", "addSortAndFilter", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "Li7/b0;", "CarNavHost$packages_release", "(Li7/b0;Landroidx/compose/runtime/a;I)V", "CarNavHost", "", "url", "goToWebView$packages_release", "(Ljava/lang/String;)V", "goToWebView", "controller", "handleBackPress$packages_release", "(Li7/p;)V", "handleBackPress", "", "onBackPressed", "()Z", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;", "viewModelProvider", "Lxt3/a;", "getViewModelProvider", "()Lxt3/a;", "setViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "packagesWebViewNavUtils", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "getPackagesWebViewNavUtils", "()Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "setPackagesWebViewNavUtils", "(Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;", "viewModel", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarResultsFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public PackagesWebViewNavUtils packagesWebViewNavUtils;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.cars.results.view.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PackagesCarResultsFragment.viewModel_delegate$lambda$0(this.f53393d);
        }
    });
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<PackagesCarResultsViewModel> viewModelProvider;

    /* compiled from: PackagesCarResultsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsFragment$addSRP$1 */
    public static final class C164001 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33747p $navController;

        public C164001(C33747p c33747p) {
            this.$navController = c33747p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PackagesCarResultsFragment packagesCarResultsFragment, C33747p c33747p) {
            packagesCarResultsFragment.handleBackPress$packages_release(c33747p);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(PackagesCarResultsFragment packagesCarResultsFragment, C33747p c33747p, String screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            Screen.PackageCheckout packageCheckout = Screen.PackageCheckout.INSTANCE;
            if (C41405k.m130413P(screen, packageCheckout.getBaseRoute(), false, 2, null)) {
                packagesCarResultsFragment.getViewModel().getAction().invoke(new CarSearchResultsEvent.PackageCheckout(StringsKt.m130322e1(screen, packageCheckout.getBaseRoute(), null, 2, null)));
            } else {
                c33747p.m100279a0(screen, new Function1() { // from class: com.expedia.packages.cars.results.view.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsFragment.C164001.invoke$lambda$4$lambda$3$lambda$2((C33727e0) obj);
                    }
                });
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(C33727e0 navigate) {
            Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
            navigate.m100089i(true);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(PackagesCarResultsFragment packagesCarResultsFragment, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            packagesCarResultsFragment.goToWebView$packages_release(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(153191966, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsFragment.addSRP.<anonymous> (PackagesCarResultsFragment.kt:98)");
            }
            PackagesCarResultsViewModel viewModel = PackagesCarResultsFragment.this.getViewModel();
            TnLEvaluator tnLEvaluator = PackagesCarResultsFragment.this.getTnLEvaluator();
            interfaceC3048a.mo12271u(1742361992);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(PackagesCarResultsFragment.this) | interfaceC3048a.mo12203Q(this.$navController);
            final PackagesCarResultsFragment packagesCarResultsFragment = PackagesCarResultsFragment.this;
            final C33747p c33747p = this.$navController;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.cars.results.view.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsFragment.C164001.invoke$lambda$1$lambda$0(packagesCarResultsFragment, c33747p);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1742365625);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(PackagesCarResultsFragment.this) | interfaceC3048a.mo12203Q(this.$navController);
            final PackagesCarResultsFragment packagesCarResultsFragment2 = PackagesCarResultsFragment.this;
            final C33747p c33747p2 = this.$navController;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.packages.cars.results.view.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsFragment.C164001.invoke$lambda$4$lambda$3(packagesCarResultsFragment2, c33747p2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Function1<CarSearchResultsEvent, Unit> action = PackagesCarResultsFragment.this.getViewModel().getAction();
            interfaceC3048a.mo12271u(1742382517);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(PackagesCarResultsFragment.this);
            final PackagesCarResultsFragment packagesCarResultsFragment3 = PackagesCarResultsFragment.this;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.packages.cars.results.view.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsFragment.C164001.invoke$lambda$6$lambda$5(packagesCarResultsFragment3, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            PackagesCarResultsScreenKt.PackagesCarResultsScreen(viewModel, tnLEvaluator, function0, function1, action, (Function1) objMo12199O3, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackagesCarResultsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsFragment$addSortAndFilter$1 */
    public static final class C164011 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33747p $navController;

        public C164011(C33747p c33747p) {
            this.$navController = c33747p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PackagesCarResultsFragment packagesCarResultsFragment, C33747p c33747p) {
            packagesCarResultsFragment.handleBackPress$packages_release(c33747p);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-927720098, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsFragment.addSortAndFilter.<anonymous> (PackagesCarResultsFragment.kt:126)");
            }
            PackagesCarResultsViewModel viewModel = PackagesCarResultsFragment.this.getViewModel();
            interfaceC3048a.mo12271u(1044358592);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(PackagesCarResultsFragment.this) | interfaceC3048a.mo12203Q(this.$navController);
            final PackagesCarResultsFragment packagesCarResultsFragment = PackagesCarResultsFragment.this;
            final C33747p c33747p = this.$navController;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.cars.results.view.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesCarResultsFragment.C164011.invoke$lambda$1$lambda$0(packagesCarResultsFragment, c33747p);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            PackagesCarSortAndFilterScreenKt.PackagesCarSortAndFilterScreen(viewModel, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarNavHost$lambda$3$lambda$2(PackagesCarResultsFragment packagesCarResultsFragment, C33721b0 c33721b0, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        packagesCarResultsFragment.addSRP(NavHost, c33721b0);
        packagesCarResultsFragment.addSortAndFilter(NavHost, c33721b0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarNavHost$lambda$4(PackagesCarResultsFragment packagesCarResultsFragment, C33721b0 c33721b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesCarResultsFragment.CarNavHost$packages_release(c33721b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void addSRP(C33756y c33756y, C33747p c33747p) {
        C36207i.m108290b(c33756y, Screen.SRP.INSTANCE.getRoute(), null, null, C76975c.m241306c(153191966, true, new C164001(c33747p)), 6, null);
    }

    private final void addSortAndFilter(C33756y c33756y, C33747p c33747p) {
        C36207i.m108290b(c33756y, Screen.SortAndFilter.INSTANCE.getRoute(), null, null, C76975c.m241306c(-927720098, true, new C164011(c33747p)), 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesCarResultsViewModel getViewModel() {
        return (PackagesCarResultsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesCarResultsViewModel viewModel_delegate$lambda$0(PackagesCarResultsFragment packagesCarResultsFragment) {
        return (PackagesCarResultsViewModel) packagesCarResultsFragment.getViewModelFactory().newViewModel((Fragment) packagesCarResultsFragment, (InterfaceC83974a) packagesCarResultsFragment.getViewModelProvider());
    }

    public final void CarNavHost$packages_release(@NotNull final C33721b0 navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C33721b0 c33721b0;
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1511365326);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(navController) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c33721b0 = navController;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1511365326, i15, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsFragment.CarNavHost (PackagesCarResultsFragment.kt:81)");
            }
            String route = Screen.SRP.INSTANCE.getRoute();
            interfaceC3048aMo12172C.mo12271u(1480090563);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(navController);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.cars.results.view.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsFragment.CarNavHost$lambda$3$lambda$2(this.f53388d, navController, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            c33721b0 = navController;
            C36209k.m108300b(c33721b0, route, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.cars.results.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesCarResultsFragment.CarNavHost$lambda$4(this.f53390d, c33721b0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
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

    @NotNull
    public final InterfaceC83974a<PackagesCarResultsViewModel> getViewModelProvider() {
        InterfaceC83974a<PackagesCarResultsViewModel> interfaceC83974a = this.viewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    public final void goToWebView$packages_release(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        PackagesWebViewNavUtils packagesWebViewNavUtils = getPackagesWebViewNavUtils();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string = getString(C13193R.string.cars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        packagesWebViewNavUtils.goToPackagesFCWebView(contextRequireContext, url, string);
    }

    public final void handleBackPress$packages_release(@NotNull C33747p controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (controller.m100283f0()) {
            return;
        }
        requireActivity().getOnBackPressedDispatcher().m4808l();
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Function1<CarSearchResultsEvent, Unit> action = getViewModel().getAction();
        Bundle arguments = getArguments();
        action.invoke(new CarSearchResultsEvent.PackageInitializeSession((MultiItemSessionInfo) (arguments != null ? arguments.getSerializable("sessionInfo") : null)));
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        AppThemeKt.setAppContent(composeView, C76975c.m241306c(-743459025, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.cars.results.view.PackagesCarResultsFragment$onCreateView$1$1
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
                    C3049b.m12472S(-743459025, i14, -1, "com.expedia.packages.cars.results.view.PackagesCarResultsFragment.onCreateView.<anonymous>.<anonymous> (PackagesCarResultsFragment.kt:65)");
                }
                this.this$0.CarNavHost$packages_release(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C10637Ui.setFullScreen(requireContext(), false);
    }

    public final void setPackagesWebViewNavUtils(@NotNull PackagesWebViewNavUtils packagesWebViewNavUtils) {
        Intrinsics.checkNotNullParameter(packagesWebViewNavUtils, "<set-?>");
        this.packagesWebViewNavUtils = packagesWebViewNavUtils;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setViewModelProvider(@NotNull InterfaceC83974a<PackagesCarResultsViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.viewModelProvider = interfaceC83974a;
    }
}
