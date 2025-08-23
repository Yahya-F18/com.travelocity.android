package com.expedia.packages.psr.detailsPage.compose;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2765k;
import androidx.compose.material.C2770l;
import androidx.compose.material.EnumC2780n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.packages.common.FlowWithLifecycleKt;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlayKt;
import com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt;
import com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt;
import com.expedia.packages.psr.detailsPage.compose.flight.LoadFlightContainerKt;
import com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt;
import com.expedia.packages.psr.detailsPage.compose.p129gt.LoadGtContainerKt;
import com.expedia.packages.psr.detailsPage.compose.p130lx.LoadLxContainerKt;
import com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceSummaryComponentKt;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEffect;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageState;
import com.expedia.packages.psr.detailsPage.tags.PackageDetailsPageScreenTags;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import du3.C23268a;
import eb3.C24469a;
import gb3.C29275d;
import ge.EgdsHeading;
import hz2.C33416e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightSearchCriteriaInput;
import md0.PackageUIFlightHeaderPrimerInput;
import md0.PackageUIProductHeaderPrimerInput;
import md0.PropertySearchCriteriaInput;
import md0.um0;
import md0.vr0;
import md0.xb2;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import qq1.C62931l;
import rk2.C65658g;
import rz2.C66903q;
import sk2.C69024b;
import tk2.C72903g;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PackageDetailsPageScreen.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\u0005\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u000f\u001a;\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "PackageDetailsPageScreen", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;", "state", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "action", "Law3/i;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", "effect", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;Lkotlin/jvm/functions/Function1;Law3/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "priceDetailsContainerHeight", "Landroidx/compose/foundation/ScrollState;", "priceDetailsScrollState", "PackageDetailsPage-Kz89ssw", "(FLandroidx/compose/foundation/ScrollState;Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "PackageDetailsPage", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "observeEffect", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "ToolBar", "(Lcom/expedia/flights/shared/ToolbarData;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageDetailsPageScreenKt {

    /* compiled from: PackageDetailsPageScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$PackageDetailsPageScreen$4 */
    public static final class C166464 implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<PackageDetailsPageEvent, Unit> $action;
        final /* synthetic */ InterfaceC42755d $localDensity;
        final /* synthetic */ InterfaceC53449i1<C42759h> $priceDetailsContainerHeight$delegate;
        final /* synthetic */ PackageDetailsPageState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C166464(PackageDetailsPageState packageDetailsPageState, InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1, Function1<? super PackageDetailsPageEvent, Unit> function1) {
            this.$state = packageDetailsPageState;
            this.$localDensity = interfaceC42755d;
            this.$priceDetailsContainerHeight$delegate = interfaceC53449i1;
            this.$action = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            PackageDetailsPageScreenKt.PackageDetailsPageScreen$lambda$4(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(coordinates.mo14052b())));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2039q BottomSheetScaffold, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(BottomSheetScaffold, "$this$BottomSheetScaffold");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(68009882, i14, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen.<anonymous> (PackageDetailsPageScreen.kt:150)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierGesturesDisabled = DisableSpliMotionEventsKt.gesturesDisabled(companion, this.$state.getShowOverlayLoader());
            interfaceC3048a.mo12271u(2098641878);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$localDensity);
            final InterfaceC42755d interfaceC42755d = this.$localDensity;
            final InterfaceC53449i1<C42759h> interfaceC53449i1 = this.$priceDetailsContainerHeight$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackageDetailsPageScreenKt.C166464.invoke$lambda$2$lambda$1(interfaceC42755d, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierGesturesDisabled, (Function1) objMo12199O);
            PackageDetailsPageState packageDetailsPageState = this.$state;
            Function1<PackageDetailsPageEvent, Unit> function1 = this.$action;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14150a);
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
            C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(599913801);
            if (packageDetailsPageState.getError() != null || packageDetailsPageState.isLoading()) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                PriceSummaryComponentKt.PriceSummaryComponent(null, packageDetailsPageState.getPriceSummaryInput(), function1, interfaceC3048a2, 0, 1);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PackageDetailsPageScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$observeEffect$1", m123675f = "PackageDetailsPageScreen.kt", m123676l = {341}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$observeEffect$1 */
    public static final class C166491 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageDetailsPageEffect $effect;
        final /* synthetic */ C2749h3 $snackBarHostState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C166491(C2749h3 c2749h3, PackageDetailsPageEffect packageDetailsPageEffect, Continuation<? super C166491> continuation) {
            super(2, continuation);
            this.$snackBarHostState = c2749h3;
            this.$effect = packageDetailsPageEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C166491(this.$snackBarHostState, this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.$snackBarHostState;
                String message = ((PackageDetailsPageEffect.ErrorToast) this.$effect).getMessage();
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
            return ((C166491) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: PackageDetailsPage-Kz89ssw, reason: not valid java name */
    public static final void m280027PackageDetailsPageKz89ssw(float f14, @NotNull ScrollState priceDetailsScrollState, @NotNull PackageDetailsPageState state, @NotNull Function1<? super PackageDetailsPageEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        final float f15;
        final ScrollState scrollState;
        final PackageDetailsPageState packageDetailsPageState;
        final Function1<? super PackageDetailsPageEvent, Unit> function1;
        Intrinsics.checkNotNullParameter(priceDetailsScrollState, "priceDetailsScrollState");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2135314939);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(priceDetailsScrollState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f15 = f14;
            scrollState = priceDetailsScrollState;
            packageDetailsPageState = state;
            function1 = action;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2135314939, i15, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPage (PackageDetailsPageScreen.kt:219)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-902500370);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-902499633);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            final EGDSColorTheme eGDSColorTheme = eGDSColorThemeM63419a;
            f15 = f14;
            scrollState = priceDetailsScrollState;
            packageDetailsPageState = state;
            function1 = action;
            AppThemeKt.AppTheme(C76975c.m241308e(-823290960, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$PackageDetailsPage$1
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
                        C3049b.m12472S(-823290960, i16, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPage.<anonymous> (PackageDetailsPageScreen.kt:224)");
                    }
                    EGDSColorTheme eGDSColorTheme2 = eGDSColorTheme;
                    final float f16 = f15;
                    final ScrollState scrollState2 = scrollState;
                    final PackageDetailsPageState packageDetailsPageState2 = packageDetailsPageState;
                    final Function1<PackageDetailsPageEvent, Unit> function12 = function1;
                    C24469a.m72288b(eGDSColorTheme2, null, false, C76975c.m241308e(305892503, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$PackageDetailsPage$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        /* JADX WARN: Type inference failed for: r14v2 */
                        /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r14v5 */
                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            Modifier.Companion companion;
                            PackageDetailsPageState packageDetailsPageState3;
                            ?? r14;
                            Modifier.Companion companion2;
                            InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                            if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                interfaceC3048a4.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(305892503, i17, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPage.<anonymous>.<anonymous> (PackageDetailsPageScreen.kt:225)");
                            }
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, f16, 7, null), scrollState2, false, null, false, 14, null);
                            PackageDetailsPageState packageDetailsPageState4 = packageDetailsPageState2;
                            Function1<PackageDetailsPageEvent, Unit> function13 = function12;
                            C2008g c2008g = C2008g.f10113a;
                            C2008g.m mVarM7427h = c2008g.m7427h();
                            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion4.m12808k(), interfaceC3048a4, 0);
                            int iM167445a = C53447i.m167445a(interfaceC3048a4, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a4.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a4, modifierM6667f);
                            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
                            if (interfaceC3048a4.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a4.mo12250n();
                            if (interfaceC3048a4.getInserting()) {
                                interfaceC3048a4.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a4.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a4);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Modifier modifierM15206a = C3519q2.m15206a(companion3, PackageDetailsPageScreenTags.PRICE_CHANGE_BANNER);
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a4, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a4.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a4, modifierM15206a);
                            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
                            if (interfaceC3048a4.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a4.mo12250n();
                            if (interfaceC3048a4.getInserting()) {
                                interfaceC3048a4.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a4.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a4);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion5.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            interfaceC3048a4.mo12271u(1650998384);
                            if (packageDetailsPageState4.isLoading() || packageDetailsPageState4.getPlacardNotificationInput() == null) {
                                companion = companion3;
                                packageDetailsPageState3 = packageDetailsPageState4;
                                r14 = 0;
                            } else {
                                companion = companion3;
                                packageDetailsPageState3 = packageDetailsPageState4;
                                r14 = 0;
                                C72903g.m229575b(null, packageDetailsPageState4.getPlacardNotificationInput(), null, null, null, false, null, null, null, C1998d1.m7348k(companion3, C18518c.f60317a.m48144E5(interfaceC3048a4, C18518c.f60318b)), interfaceC3048a3, 0, 509);
                                interfaceC3048a4 = interfaceC3048a3;
                            }
                            interfaceC3048a4.mo12262r();
                            interfaceC3048a4.mo12244l();
                            String prebundleHeaderData = packageDetailsPageState3.getPrebundleHeaderData();
                            if (prebundleHeaderData == null) {
                                prebundleHeaderData = "";
                            }
                            EgdsHeading egdsHeading = new EgdsHeading(prebundleHeaderData, um0.f202303j);
                            C18518c c18518c = C18518c.f60317a;
                            int i18 = C18518c.f60318b;
                            C62931l.m195906b(C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a4, i18)), PackageDetailsPageScreenTags.PRE_BUNDLE_DETAILS_HEADER), egdsHeading, null, null, 0, interfaceC3048a4, 0, 28);
                            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048a4, i18), c18518c.m48112A5(interfaceC3048a4, i18));
                            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion4.m12812o(), r14);
                            int iM167445a3 = C53447i.m167445a(interfaceC3048a4, r14);
                            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a4.mo12239i();
                            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a4, modifierM7349l);
                            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
                            if (interfaceC3048a4.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a4.mo12250n();
                            if (interfaceC3048a4.getInserting()) {
                                interfaceC3048a4.mo12213V(function0M14357a3);
                            } else {
                                interfaceC3048a4.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a4);
                            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion5.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
                            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
                            interfaceC3048a4.mo12271u(1651030810);
                            PropertySearchCriteriaInput propertySearchCriteriaInput = packageDetailsPageState3.getPropertySearchCriteriaInput();
                            ShoppingPathPrimers shoppingPathPrimers = packageDetailsPageState3.getShoppingPathPrimers();
                            if (propertySearchCriteriaInput != null && shoppingPathPrimers != null) {
                                LoadLodgingContainerKt.LoadLodgingContainer(packageDetailsPageState3, propertySearchCriteriaInput, shoppingPathPrimers, function13, interfaceC3048a3, 0);
                                interfaceC3048a4 = interfaceC3048a3;
                            }
                            interfaceC3048a4.mo12262r();
                            interfaceC3048a4.mo12244l();
                            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a4, i18)), interfaceC3048a4, r14);
                            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a4, r14);
                            int iM167445a4 = C53447i.m167445a(interfaceC3048a4, r14);
                            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a4.mo12239i();
                            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a4, companion);
                            Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
                            if (interfaceC3048a4.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a4.mo12250n();
                            if (interfaceC3048a4.getInserting()) {
                                interfaceC3048a4.mo12213V(function0M14357a4);
                            } else {
                                interfaceC3048a4.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a4);
                            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion5.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
                            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
                            Modifier.Companion companion6 = companion;
                            C65658g.m205321b(null, new PackageUIProductHeaderPrimerInput(null, null, AbstractC46506w0.INSTANCE.m146519c(new PackageUIFlightHeaderPrimerInput(xb2.f206019i)), null, null, 27, null), null, null, null, false, null, null, null, C1998d1.m7350m(C3519q2.m15206a(companion, PackageDetailsPageScreenTags.PRE_BUNDLE_FLIGHTS_HEADER), c18518c.m48144E5(interfaceC3048a4, i18), 0.0f, 2, null), interfaceC3048a3, 0, 509);
                            if (packageDetailsPageState3.getFlightError() == null || packageDetailsPageState3.isLoading()) {
                                interfaceC3048a3.mo12271u(-356110531);
                                FlightSearchCriteriaInput flightSearchCriteriaInput = packageDetailsPageState3.getFlightSearchCriteriaInput();
                                ShoppingPathPrimers shoppingPathPrimers2 = packageDetailsPageState3.getShoppingPathPrimers();
                                if (flightSearchCriteriaInput == null || shoppingPathPrimers2 == null) {
                                    companion2 = companion6;
                                } else {
                                    float fM48112A5 = c18518c.m48112A5(interfaceC3048a3, i18);
                                    float fM48144E5 = c18518c.m48144E5(interfaceC3048a3, i18);
                                    companion2 = companion6;
                                    LoadFlightContainerKt.LoadFlightContainer(C1998d1.m7349l(companion2, fM48144E5, fM48112A5), packageDetailsPageState3, flightSearchCriteriaInput, shoppingPathPrimers2, function13, interfaceC3048a3, 0, 0);
                                }
                                interfaceC3048a3.mo12262r();
                            } else {
                                interfaceC3048a3.mo12271u(-356340613);
                                PackageDetailsPageErrorCardKt.PackageDetailsPageErrorCard(packageDetailsPageState3.getFlightError(), function13, interfaceC3048a3, PackagesError.f229931f);
                                interfaceC3048a3.mo12262r();
                                companion2 = companion6;
                            }
                            interfaceC3048a3.mo12244l();
                            interfaceC3048a3.mo12271u(-1985425456);
                            if (packageDetailsPageState3.getShouldEnableLXAndGT()) {
                                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048a3, i18)), interfaceC3048a3, 0);
                                LoadLxContainerKt.LoadLxContainer(C1998d1.m7349l(companion2, c18518c.m48144E5(interfaceC3048a3, i18), c18518c.m48112A5(interfaceC3048a3, i18)), interfaceC3048a3, 0, 0);
                                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048a3, i18)), interfaceC3048a3, 0);
                                LoadGtContainerKt.LoadGtContainer(C1998d1.m7349l(companion2, c18518c.m48144E5(interfaceC3048a3, i18), c18518c.m48112A5(interfaceC3048a3, i18)), interfaceC3048a3, 0, 0);
                            }
                            interfaceC3048a3.mo12262r();
                            interfaceC3048a3.mo12244l();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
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
            final Function1<? super PackageDetailsPageEvent, Unit> function12 = function1;
            final PackageDetailsPageState packageDetailsPageState2 = packageDetailsPageState;
            final ScrollState scrollState2 = scrollState;
            final float f16 = f15;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageDetailsPageScreenKt.PackageDetailsPage_Kz89ssw$lambda$7(f16, scrollState2, packageDetailsPageState2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PackageDetailsPageScreen(@NotNull final PackageDetailsPageFragmentViewModel viewModel, @NotNull final Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1682475475);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1682475475, i15, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen (PackageDetailsPageScreen.kt:92)");
            }
            final InterfaceC53426d3 interfaceC53426d3RememberStateWithLifecycle = FlowWithLifecycleKt.rememberStateWithLifecycle(viewModel.getViewState(), null, null, interfaceC3048aMo12172C, 0, 6);
            C33416e.f126056a.m99020b(C76975c.m241308e(-2077009019, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt.PackageDetailsPageScreen.1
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
                        C3049b.m12472S(-2077009019, i16, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen.<anonymous> (PackageDetailsPageScreen.kt:96)");
                    }
                    C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(viewModel.getTrackingProvider());
                    final PackageDetailsPageFragmentViewModel packageDetailsPageFragmentViewModel = viewModel;
                    final Function0<Unit> function0 = onBackPressed;
                    final InterfaceC53426d3<PackageDetailsPageState> interfaceC53426d3 = interfaceC53426d3RememberStateWithLifecycle;
                    C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-1451204539, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt.PackageDetailsPageScreen.1.1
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
                                C3049b.m12472S(-1451204539, i17, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen.<anonymous>.<anonymous> (PackageDetailsPageScreen.kt:99)");
                            }
                            PackageDetailsPageScreenKt.PackageDetailsPageScreen(PackageDetailsPageScreenKt.PackageDetailsPageScreen$lambda$0(interfaceC53426d3), packageDetailsPageFragmentViewModel.getAction(), packageDetailsPageFragmentViewModel.getEffect(), function0, interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageDetailsPageScreenKt.PackageDetailsPageScreen$lambda$1(viewModel, onBackPressed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageDetailsPageState PackageDetailsPageScreen$lambda$0(InterfaceC53426d3<PackageDetailsPageState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageDetailsPageScreen$lambda$1(PackageDetailsPageFragmentViewModel packageDetailsPageFragmentViewModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackageDetailsPageScreen(packageDetailsPageFragmentViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float PackageDetailsPageScreen$lambda$3(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PackageDetailsPageScreen$lambda$4(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageDetailsPageScreen$lambda$6(PackageDetailsPageState packageDetailsPageState, Function1 function1, InterfaceC5604i interfaceC5604i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackageDetailsPageScreen(packageDetailsPageState, function1, interfaceC5604i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageDetailsPage_Kz89ssw$lambda$7(float f14, ScrollState scrollState, PackageDetailsPageState packageDetailsPageState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m280027PackageDetailsPageKz89ssw(f14, scrollState, packageDetailsPageState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolBar(final ToolbarData toolbarData, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1824523191);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(toolbarData) : interfaceC3048aMo12172C.mo12203Q(toolbarData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1824523191, i15, -1, "com.expedia.packages.psr.detailsPage.compose.ToolBar (PackageDetailsPageScreen.kt:355)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String title = toolbarData.getTitle();
            String subtitle = toolbarData.getSubtitle();
            if (!(subtitle.length() > 0)) {
                subtitle = null;
            }
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(title, subtitle, null, 4, null);
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9671R.string.toolbar_nav_icon_cont_desc, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2120226733);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackageDetailsPageScreenKt.ToolBar$lambda$10$lambda$9(tracking, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(enumC54971t, null, false, strM223057b, (Function0) objMo12199O, 6, null), eGDSToolBarTitleItem, null, 8, null), null, null, interfaceC3048aMo12172C, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageDetailsPageScreenKt.ToolBar$lambda$11(toolbarData, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBar$lambda$10$lambda$9(InterfaceC74590v interfaceC74590v, Function0 function0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, PackagesConstants.PACKAGES_FH_PSR_DETAILS_CLOSE, "Package Details Close", vr0.f205000g.getRawValue(), null, 8, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBar$lambda$11(ToolbarData toolbarData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ToolBar(toolbarData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeEffect(PackageDetailsPageEffect packageDetailsPageEffect, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0) {
        if (packageDetailsPageEffect instanceof PackageDetailsPageEffect.ErrorToast) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C166491(c2749h3, packageDetailsPageEffect, null), 3, null);
        } else {
            if (!(packageDetailsPageEffect instanceof PackageDetailsPageEffect.GoToSRP)) {
                throw new NoWhenBranchMatchedException();
            }
            function0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, androidx.compose.foundation.ScrollState] */
    public static final void PackageDetailsPageScreen(@NotNull final PackageDetailsPageState state, @NotNull final Function1<? super PackageDetailsPageEvent, Unit> action, @NotNull final InterfaceC5604i<? extends PackageDetailsPageEffect> effect, @NotNull final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Ref.ObjectRef objectRef;
        boolean z14;
        int i16;
        InterfaceC5604i<? extends PackageDetailsPageEffect> interfaceC5604i;
        final Function0<Unit> onBackPressed = function0;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(796637577);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(effect) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(796637577, i15, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen (PackageDetailsPageScreen.kt:117)");
            }
            C2770l c2770lM10935k = C2765k.m10935k(C2765k.m10936l(EnumC2780n.Expanded, null, null, interfaceC3048aMo12172C, 6, 6), null, interfaceC3048aMo12172C, 0, 2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(1157713322);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f160328d = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(1157717565);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(effect) | interfaceC3048aMo12172C.mo12268t(c2770lM10935k) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objectRef = objectRef2;
                z14 = true;
                i16 = i15;
                PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1 packageDetailsPageScreenKt$PackageDetailsPageScreen$3$1 = new PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1(effect, c2770lM10935k, coroutineScope, onBackPressed, null);
                interfaceC5604i = effect;
                onBackPressed = onBackPressed;
                interfaceC3048aMo12172C.mo12187I(packageDetailsPageScreenKt$PackageDetailsPageScreen$3$1);
                objMo12199O3 = packageDetailsPageScreenKt$PackageDetailsPageScreen$3$1;
            } else {
                i16 = i15;
                objectRef = objectRef2;
                z14 = true;
                interfaceC5604i = effect;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(interfaceC5604i, (Function2) objMo12199O3, interfaceC3048aMo12172C, (i16 >> 6) & 14);
            final Ref.ObjectRef objectRef3 = objectRef;
            C2765k.m10926b(C76975c.m241308e(68009882, z14, new C166464(state, interfaceC42755d, interfaceC53449i1, action), interfaceC3048aMo12172C, 54), null, c2770lM10935k, C76975c.m241308e(1837340877, z14, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt.PackageDetailsPageScreen.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) throws Resources.NotFoundException {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1837340877, i17, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen.<anonymous> (PackageDetailsPageScreen.kt:140)");
                    }
                    PackageDetailsPageScreenKt.ToolBar(state.getToolbarData(), onBackPressed, interfaceC3048a2, ToolbarData.$stable);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, null, 0, false, C2329e.m8722f(C71327f.m223050a(C18515R.dimen.sheet__centered__corner_radius, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.sheet__centered__corner_radius, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 12, null), 0.0f, 0L, 0L, C18518c.f60317a.m48380i4(interfaceC3048aMo12172C, C18518c.f60318b), C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(-596499901, z14, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt.PackageDetailsPageScreen.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a2, int i17) {
                    int i18;
                    long jM47120Ol;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i17 & 6) == 0) {
                        i18 = i17 | (interfaceC3048a2.mo12268t(padding) ? 4 : 2);
                    } else {
                        i18 = i17;
                    }
                    if ((i18 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-596499901, i18, -1, "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreen.<anonymous> (PackageDetailsPageScreen.kt:168)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM7308f = C1995c2.m7308f(C1991b2.m7284a(DisableSpliMotionEventsKt.gesturesDisabled(C1998d1.m7347j(C2043r1.m7571f(companion2, 0.0f, 1, null), padding), state.getShowOverlayLoader()), padding));
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(2098670515);
                        jM47120Ol = C18516a.f60310a.m47250Tl(interfaceC3048a2, C18516a.f60311b);
                    } else {
                        interfaceC3048a2.mo12271u(2098671410);
                        jM47120Ol = C18516a.f60310a.m47120Ol(interfaceC3048a2, C18516a.f60311b);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM6778d = C1882e.m6778d(modifierM7308f, jM47120Ol, null, 2, null);
                    PackageDetailsPageState packageDetailsPageState = state;
                    Ref.ObjectRef<ScrollState> objectRef4 = objectRef3;
                    Function1<PackageDetailsPageEvent, Unit> function1 = action;
                    Function0<Unit> function02 = onBackPressed;
                    InterfaceC53449i1<C42759h> interfaceC53449i12 = interfaceC53449i1;
                    InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    Modifier modifierM7350m = C1998d1.m7350m(companion2, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    if (packageDetailsPageState.getError() != null && !packageDetailsPageState.isLoading()) {
                        interfaceC3048a2.mo12271u(1228205903);
                        PackageDetailsPageErrorScreenKt.PackageDetailsPageErrorScreen(packageDetailsPageState.getError(), function1, function02, interfaceC3048a2, PackagesError.f229931f);
                        interfaceC3048a2.mo12262r();
                    } else if (packageDetailsPageState.isLoading()) {
                        interfaceC3048a2.mo12271u(1228462087);
                        C69024b.m215914b(interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(1228513020);
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12271u(599953070);
                    if (packageDetailsPageState.getError() == null && !packageDetailsPageState.isLoading()) {
                        PackageDetailsPageScreenKt.m280027PackageDetailsPageKz89ssw(PackageDetailsPageScreenKt.PackageDetailsPageScreen$lambda$3(interfaceC53449i12), objectRef4.f160328d, packageDetailsPageState, function1, interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12585990, 196608, 20082);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            PackagesLoadingOverlayKt.PackagesLoadingOverlay(null, state.getShowOverlayLoader(), null, true, true, interfaceC3048aMo12172C, 27648, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageDetailsPageScreenKt.PackageDetailsPageScreen$lambda$6(state, action, effect, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
