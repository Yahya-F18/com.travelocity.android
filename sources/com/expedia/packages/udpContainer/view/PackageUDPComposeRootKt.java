package com.expedia.packages.udpContainer.view;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.packages.common.FlowWithLifecycleKt;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEffect;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPPrimersState;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29275d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53480p1;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import xv3.InterfaceC84103o0;

/* compiled from: PackageUDPComposeRoot.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\u0011\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u001f²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "PackageUDPComposeRoot", "(Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Law3/i;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEffect;", "effect", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function2;", "", "onShowBackDialog", "ObserveEffects", "(Law3/i;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;", "state", "", "headerOffset", "", "headerHeight", "toolbarTitle", "toolbarSubtitle", "", "isBackDialogVisible", "backDialogTitle", "backDialogMessage", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageUDPComposeRootKt {

    /* compiled from: PackageUDPComposeRoot.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$3 */
    public static final class C170643 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ boolean $isDarkMode;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ InterfaceC53426d3<PackageUDPContainerViewState> $state$delegate;
        final /* synthetic */ InterfaceC53449i1<String> $toolbarSubtitle$delegate;
        final /* synthetic */ InterfaceC53449i1<String> $toolbarTitle$delegate;

        public C170643(boolean z14, Function0<Unit> function0, InterfaceC53426d3<PackageUDPContainerViewState> interfaceC53426d3, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12) {
            this.$isDarkMode = z14;
            this.$onBackPressed = function0;
            this.$state$delegate = interfaceC53426d3;
            this.$toolbarTitle$delegate = interfaceC53449i1;
            this.$toolbarSubtitle$delegate = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2005915038, i14, -1, "com.expedia.packages.udpContainer.view.PackageUDPComposeRoot.<anonymous> (PackageUDPComposeRoot.kt:112)");
            }
            Modifier modifierM7307e = C1995c2.m7307e(C3519q2.m15206a(Modifier.INSTANCE, PackagesConstants.PACKAGE_UDP_TOOLBAR_TEST_TAG));
            EnumC54975x enumC54975x = this.$isDarkMode ? EnumC54975x.f217496e : EnumC54975x.f217497f;
            EGDSToolBarTitleItem eGDSToolBarTitleItem = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(this.$state$delegate).getToolbarData() != null ? new EGDSToolBarTitleItem(PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$8(this.$toolbarTitle$delegate), PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$11(this.$toolbarSubtitle$delegate), null, 4, null) : null;
            EnumC54971t enumC54971t = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(this.$state$delegate).isPackageUDPBackButtonEnabled() ? EnumC54971t.f217475e : EnumC54971t.f217476f;
            String strM223057b = C71330i.m223057b(C9671R.string.toolbar_nav_icon_cont_desc, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(760947402);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onBackPressed);
            final Function0<Unit> function0 = this.$onBackPressed;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.udpContainer.view.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackageUDPComposeRootKt.C170643.invoke$lambda$2$lambda$1(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, strM223057b, (Function0) objMo12199O, 6, null), eGDSToolBarTitleItem, C41063f.m123527n()), modifierM7307e, null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ObserveEffects(@NotNull InterfaceC5604i<? extends PackageUDPContainerEffect> effect, @NotNull C2749h3 snackBarHostState, @NotNull InterfaceC84103o0 coroutineScope, @NotNull Function2<? super String, ? super String, Unit> onShowBackDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC5604i<? extends PackageUDPContainerEffect> interfaceC5604i;
        InterfaceC84103o0 interfaceC84103o0;
        final Function2<? super String, ? super String, Unit> function2;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(onShowBackDialog, "onShowBackDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1851006872);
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
            i15 |= interfaceC3048aMo12172C.mo12203Q(onShowBackDialog) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5604i = effect;
            c2749h3 = snackBarHostState;
            interfaceC84103o0 = coroutineScope;
            function2 = onShowBackDialog;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1851006872, i15, -1, "com.expedia.packages.udpContainer.view.ObserveEffects (PackageUDPComposeRoot.kt:254)");
            }
            interfaceC3048aMo12172C.mo12271u(-1627156217);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(effect) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 112) == 32) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC5604i = effect;
                interfaceC84103o0 = coroutineScope;
                PackageUDPComposeRootKt$ObserveEffects$1$1 packageUDPComposeRootKt$ObserveEffects$1$1 = new PackageUDPComposeRootKt$ObserveEffects$1$1(interfaceC5604i, interfaceC84103o0, onShowBackDialog, snackBarHostState, null);
                function2 = onShowBackDialog;
                c2749h3 = snackBarHostState;
                interfaceC3048aMo12172C.mo12187I(packageUDPComposeRootKt$ObserveEffects$1$1);
                objMo12199O = packageUDPComposeRootKt$ObserveEffects$1$1;
            } else {
                interfaceC5604i = effect;
                c2749h3 = snackBarHostState;
                interfaceC84103o0 = coroutineScope;
                function2 = onShowBackDialog;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(interfaceC5604i, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC84103o0 interfaceC84103o02 = interfaceC84103o0;
            final InterfaceC5604i<? extends PackageUDPContainerEffect> interfaceC5604i2 = interfaceC5604i;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udpContainer.view.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageUDPComposeRootKt.ObserveEffects$lambda$27(interfaceC5604i2, c2749h3, interfaceC84103o02, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObserveEffects$lambda$27(InterfaceC5604i interfaceC5604i, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ObserveEffects(interfaceC5604i, c2749h3, interfaceC84103o0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PackageUDPComposeRoot(@NotNull final PackageUDPContainerViewModel viewModel, @NotNull Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53426d3 interfaceC53426d3;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(267358275);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onBackPressed;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(267358275, i15, -1, "com.expedia.packages.udpContainer.view.PackageUDPComposeRoot (PackageUDPComposeRoot.kt:64)");
            }
            C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3);
            final ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3RememberStateWithLifecycle = FlowWithLifecycleKt.rememberStateWithLifecycle(viewModel.getViewState(), null, null, interfaceC3048aMo12172C, 0, 6);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            boolean zIsDarkModeOn = UtilsExtensionsKt.isDarkModeOn((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            interfaceC3048aMo12172C.mo12271u(-1671275736);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53480p1.m167583a(0.0f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671273787);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671271933);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671270045);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671267994);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671266013);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1671264061);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            final InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC5604i<PackageUDPContainerEffect> effect = viewModel.getEffect();
            C2749h3 snackbarHostState = c2831w2M11213g.getSnackbarHostState();
            interfaceC3048aMo12172C.mo12271u(-1671258476);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function2() { // from class: com.expedia.packages.udpContainer.view.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$23$lambda$22(interfaceC53449i14, interfaceC53449i15, interfaceC53449i13, (String) obj, (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            ObserveEffects(effect, snackbarHostState, coroutineScope, (Function2) objMo12199O9, interfaceC3048aMo12172C, 3072);
            Float fValueOf = Float.valueOf(interfaceC53429e1.mo12771a());
            Integer numValueOf = Integer.valueOf(interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(-1671251982);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3RememberStateWithLifecycle);
            Object objMo12199O10 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O10 == companion.m12453a()) {
                interfaceC53426d3 = interfaceC53426d3RememberStateWithLifecycle;
                objMo12199O10 = new PackageUDPComposeRootKt$PackageUDPComposeRoot$2$1(interfaceC53434f1, interfaceC53429e1, interfaceC53426d3, interfaceC53449i1, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O10);
            } else {
                interfaceC53426d3 = interfaceC53426d3RememberStateWithLifecycle;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(fValueOf, numValueOf, (Function2) objMo12199O10, interfaceC3048aMo12172C, 0);
            function0 = onBackPressed;
            final InterfaceC53426d3 interfaceC53426d32 = interfaceC53426d3;
            C2821u2.m11207a(null, c2831w2M11213g, C76975c.m241308e(2005915038, true, new C170643(zIsDarkModeOn, onBackPressed, interfaceC53426d3, interfaceC53449i1, interfaceC53449i12), interfaceC3048aMo12172C, 54), null, ComposableSingletons$PackageUDPComposeRootKt.INSTANCE.m280037getLambda1$packages_release(), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(-97771451, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt.PackageUDPComposeRoot.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a2, int i16) {
                    int i17;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i16 & 6) == 0) {
                        i17 = i16 | (interfaceC3048a2.mo12268t(padding) ? 4 : 2);
                    } else {
                        i17 = i16;
                    }
                    if ((i17 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-97771451, i17, -1, "com.expedia.packages.udpContainer.view.PackageUDPComposeRoot.<anonymous> (PackageUDPComposeRoot.kt:139)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM6778d = C1882e.m6778d(C1998d1.m7347j(C2043r1.m7571f(companion2, 0.0f, 1, null), padding), C18516a.f60310a.m46865F0(interfaceC3048a2, C18516a.f60311b), null, 2, null);
                    InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                    InterfaceC3070c interfaceC3070cM12810m = companion3.m12810m();
                    ScrollState scrollState = scrollStateM6664c;
                    final InterfaceC53426d3<PackageUDPContainerViewState> interfaceC53426d33 = interfaceC53426d32;
                    final PackageUDPContainerViewModel packageUDPContainerViewModel = viewModel;
                    final InterfaceC53429e1 interfaceC53429e12 = interfaceC53429e1;
                    final InterfaceC53434f1 interfaceC53434f12 = interfaceC53434f1;
                    final InterfaceC53449i1<Boolean> interfaceC53449i16 = interfaceC53449i13;
                    final InterfaceC53449i1<String> interfaceC53449i17 = interfaceC53449i14;
                    final InterfaceC53449i1<String> interfaceC53449i18 = interfaceC53449i15;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12810m, false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.mo12169B()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                    if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    PackageUDPPrimersState primersState = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(interfaceC53426d33).getPrimersState();
                    interfaceC3048a2.mo12271u(497956021);
                    if (primersState instanceof PackageUDPPrimersState.Success) {
                        PackageUDPPrimersState primersState2 = PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$0(interfaceC53426d33).getPrimersState();
                        Intrinsics.m123813h(primersState2, "null cannot be cast to non-null type com.expedia.packages.udpContainer.viewmodel.PackageUDPPrimersState.Success");
                        final ShoppingPathPrimers primers = ((PackageUDPPrimersState.Success) primersState2).getPrimers();
                        Modifier modifierM7348k = C1998d1.m7348k(ScrollKt.m6667f(companion2, scrollState, false, null, false, 14, null), C18518c.f60317a.m48216N5(interfaceC3048a2, C18518c.f60318b));
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048a2, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
                        Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                        if (interfaceC3048a2.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a2.mo12250n();
                        if (interfaceC3048a2.mo12169B()) {
                            interfaceC3048a2.mo12213V(function0M14357a2);
                        } else {
                            interfaceC3048a2.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                        if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        kotlin.Function0.m31516e(C76975c.m241308e(-1599833097, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$4$1$1$1

                            /* compiled from: PackageUDPComposeRoot.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$4$1$1$1$1 */
                            public static final class C170661 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ InterfaceC53449i1<String> $backDialogMessage$delegate;
                                final /* synthetic */ InterfaceC53449i1<String> $backDialogTitle$delegate;
                                final /* synthetic */ InterfaceC53434f1 $headerHeight$delegate;
                                final /* synthetic */ InterfaceC53429e1 $headerOffset$delegate;
                                final /* synthetic */ InterfaceC53449i1<Boolean> $isBackDialogVisible$delegate;
                                final /* synthetic */ ShoppingPathPrimers $primersData;
                                final /* synthetic */ InterfaceC53426d3<PackageUDPContainerViewState> $state$delegate;
                                final /* synthetic */ PackageUDPContainerViewModel $viewModel;

                                public C170661(PackageUDPContainerViewModel packageUDPContainerViewModel, ShoppingPathPrimers shoppingPathPrimers, InterfaceC53429e1 interfaceC53429e1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53426d3<PackageUDPContainerViewState> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, InterfaceC53449i1<String> interfaceC53449i13) {
                                    this.$viewModel = packageUDPContainerViewModel;
                                    this.$primersData = shoppingPathPrimers;
                                    this.$headerOffset$delegate = interfaceC53429e1;
                                    this.$headerHeight$delegate = interfaceC53434f1;
                                    this.$state$delegate = interfaceC53426d3;
                                    this.$isBackDialogVisible$delegate = interfaceC53449i1;
                                    this.$backDialogTitle$delegate = interfaceC53449i12;
                                    this.$backDialogMessage$delegate = interfaceC53449i13;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(InterfaceC53429e1 interfaceC53429e1, InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w coordinates) {
                                    Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                                    interfaceC53429e1.mo12772k(C21061g.m61897n(C3350x.m14162g(coordinates)));
                                    interfaceC53434f1.setIntValue(C42769r.m134845f(coordinates.mo14052b()));
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4(PackageUDPContainerViewModel packageUDPContainerViewModel, InterfaceC53449i1 interfaceC53449i1) {
                                    PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$15(interfaceC53449i1, false);
                                    packageUDPContainerViewModel.onStartOver();
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$7$lambda$6(InterfaceC53449i1 interfaceC53449i1) {
                                    PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$15(interfaceC53449i1, false);
                                    return Unit.f159932a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                                    invoke(interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(3799435, i14, -1, "com.expedia.packages.udpContainer.view.PackageUDPComposeRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackageUDPComposeRoot.kt:156)");
                                    }
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    interfaceC3048a.mo12271u(-738081272);
                                    final InterfaceC53429e1 interfaceC53429e1 = this.$headerOffset$delegate;
                                    final InterfaceC53434f1 interfaceC53434f1 = this.$headerHeight$delegate;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                                    if (objMo12199O == companion2.m12453a()) {
                                        objMo12199O = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003f: CONSTRUCTOR (r3v25 'objMo12199O' java.lang.Object) = (r1v2 'interfaceC53429e1' n0.e1 A[DONT_INLINE]), (r2v2 'interfaceC53434f1' n0.f1 A[DONT_INLINE]) A[MD:(n0.e1, n0.f1):void (m)] (LINE:9) call: com.expedia.packages.udpContainer.view.x.<init>(n0.e1, n0.f1):void type: CONSTRUCTOR in method: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$4$1$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.packages.udpContainer.view.x, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            Method dump skipped, instructions count: 759
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$PackageUDPComposeRoot$4$1$1$1.C170661.invoke(androidx.compose.runtime.a, int):void");
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1599833097, i18, -1, "com.expedia.packages.udpContainer.view.PackageUDPComposeRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackageUDPComposeRoot.kt:155)");
                                    }
                                    C66903q.m209707F(packageUDPContainerViewModel.getPackageUDPTracking(), C76975c.m241308e(3799435, true, new C170661(packageUDPContainerViewModel, primers, interfaceC53429e12, interfaceC53434f12, interfaceC53426d33, interfaceC53449i16, interfaceC53449i17, interfaceC53449i18), interfaceC3048a3, 54), interfaceC3048a3, 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                            interfaceC3048a2.mo12244l();
                        } else if (!(primersState instanceof PackageUDPPrimersState.Loading) && !(primersState instanceof PackageUDPPrimersState.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12244l();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24960, 12582912, 98281);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udpContainer.view.v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackageUDPComposeRootKt.PackageUDPComposeRoot$lambda$25(viewModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageUDPContainerViewState PackageUDPComposeRoot$lambda$0(InterfaceC53426d3<PackageUDPContainerViewState> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String PackageUDPComposeRoot$lambda$11(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean PackageUDPComposeRoot$lambda$14(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void PackageUDPComposeRoot$lambda$15(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String PackageUDPComposeRoot$lambda$17(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String PackageUDPComposeRoot$lambda$20(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PackageUDPComposeRoot$lambda$23$lambda$22(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            interfaceC53449i1.setValue(title);
            interfaceC53449i12.setValue(message);
            PackageUDPComposeRoot$lambda$15(interfaceC53449i13, true);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PackageUDPComposeRoot$lambda$25(PackageUDPContainerViewModel packageUDPContainerViewModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            PackageUDPComposeRoot(packageUDPContainerViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String PackageUDPComposeRoot$lambda$8(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }
    }
