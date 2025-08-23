package l13;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5597e0;
import b23.AbstractC5920q0;
import b23.C5916o0;
import c23.C7437d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import f23.InterfaceC26302c;
import java.util.List;
import kotlin.C45955g;
import kotlin.C45966r;
import kotlin.C45969u;
import kotlin.C45970v;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90420d;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.BasicBlock;
import o03.EgdsToast;
import o03.IdentityOneTapSelection;
import o03.IdentitySingleColumnComponentLayout;
import o03.IdentitySuccessComponentLayout;
import o03.Layout;
import o03.Section;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import r03.C63532e;
import v13.CenteredSheetInfoModel;
import v13.ErrorDialog;
import xv3.InterfaceC84103o0;
import y13.C84664c;
import y13.C84665d;
import y13.C84667f;
import z13.C86530h;

/* compiled from: CreatePage.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lo03/c7;", "layout", "Lf23/c;", "viewModel", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/c7;Lf23/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "showInfoCenteredSheet", "showWebView", "", "Lo03/t8$a;", "listOfBlocks", "Lo03/o4;", "d", "(Lf23/c;ZZLjava/util/List;Lo03/o4;Landroidx/compose/runtime/a;I)V", "Lo03/m0;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Lo03/m0;", "Lo03/o4$b;", "oneTapFragment", "h", "(Lf23/c;Lo03/o4$b;)V", "Lo03/t8$b;", "g", "(Lo03/o4;)Lo03/t8$b;", "layoutSpace", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l13.a */
/* loaded from: classes3.dex */
public final class C42742a {

    /* compiled from: CreatePage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.composition.CreatePageKt$CreatePage$1", m123675f = "CreatePage.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l13.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f170363d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26302c interfaceC26302c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f170364e = interfaceC26302c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f170364e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f170363d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f170364e.mo78083m1();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreatePage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Layout f170365d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170366e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f170367f;

        /* renamed from: g */
        public final /* synthetic */ int f170368g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Layout layout, InterfaceC26302c interfaceC26302c, Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f170365d = layout;
            this.f170366e = interfaceC26302c;
            this.f170367f = function1;
            this.f170368g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42742a.m134681a(this.f170365d, this.f170366e, this.f170367f, interfaceC3048a, C53512x1.m167679a(this.f170368g | 1));
        }
    }

    /* compiled from: CreatePage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final c f170369d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: CreatePage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.a$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170370d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f170370d = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f170370d.mo78078f0().setValue(Boolean.FALSE);
        }
    }

    /* compiled from: CreatePage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170371d;

        /* renamed from: e */
        public final /* synthetic */ boolean f170372e;

        /* renamed from: f */
        public final /* synthetic */ boolean f170373f;

        /* renamed from: g */
        public final /* synthetic */ List<Section.Block> f170374g;

        /* renamed from: h */
        public final /* synthetic */ IdentitySingleColumnComponentLayout f170375h;

        /* renamed from: i */
        public final /* synthetic */ int f170376i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26302c interfaceC26302c, boolean z14, boolean z15, List<Section.Block> list, IdentitySingleColumnComponentLayout identitySingleColumnComponentLayout, int i14) {
            super(2);
            this.f170371d = interfaceC26302c;
            this.f170372e = z14;
            this.f170373f = z15;
            this.f170374g = list;
            this.f170375h = identitySingleColumnComponentLayout;
            this.f170376i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C42742a.m134684d(this.f170371d, this.f170372e, this.f170373f, this.f170374g, this.f170375h, interfaceC3048a, C53512x1.m167679a(this.f170376i | 1));
        }
    }

    /* renamed from: a */
    public static final void m134681a(@NotNull Layout layout, @NotNull InterfaceC26302c viewModel, @NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC26302c interfaceC26302c;
        Function1<AbstractC5920q0, Unit> function1M31249q3;
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(352042063);
        if (C3049b.m12463J()) {
            C3049b.m12472S(352042063, i14, -1, "com.eg.universal_login.ui.common.component.composition.CreatePage (CreatePage.kt:37)");
        }
        C90423g0.m167427g(Unit.f159932a, new a(viewModel, null), interfaceC3048aMo12172C, 70);
        interfaceC3048aMo12172C.mo12197N(1341672896);
        int i15 = (i14 & 112) ^ 48;
        boolean z14 = (i15 > 32 && interfaceC3048aMo12172C.mo12268t(viewModel)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = viewModel.mo78078f0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b((InterfaceC5597e0) objMo12199O, null, interfaceC3048aMo12172C, 8, 1);
        interfaceC3048aMo12172C.mo12197N(1341673004);
        boolean z15 = (i15 > 32 && interfaceC3048aMo12172C.mo12268t(viewModel)) || (i14 & 48) == 32;
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = viewModel.mo78062C0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b((InterfaceC5597e0) objMo12199O2, null, interfaceC3048aMo12172C, 8, 1);
        interfaceC3048aMo12172C.mo12197N(1341673084);
        if (viewModel.mo78079h2()) {
            interfaceC3048aMo12172C.mo12197N(1341673159);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.valueOf(viewModel.mo78089u2()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            if (!((Boolean) ((InterfaceC53449i1) objMo12199O3).getValue()).booleanValue() || viewModel.getPageState().m241893e().getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12197N(1341673358);
                C84664c.m266448b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(1341673310);
                C84664c.m266449c(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12221Z();
            }
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(1341673420);
        IdentitySingleColumnComponentLayout identitySingleColumnComponentLayoutM197856a = C63532e.m197856a(layout);
        interfaceC3048aMo12172C.mo12197N(1341673461);
        if (identitySingleColumnComponentLayoutM197856a == null) {
            interfaceC26302c = viewModel;
        } else {
            interfaceC26302c = viewModel;
            m134684d(interfaceC26302c, m134682b(interfaceC53426d3M167615b), m134683c(interfaceC53426d3M167615b2), C42744c.m134695a(identitySingleColumnComponentLayoutM197856a), identitySingleColumnComponentLayoutM197856a, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 36864);
        }
        interfaceC3048aMo12172C.mo12221Z();
        IdentitySuccessComponentLayout identitySuccessComponentLayoutM197857b = C63532e.m197857b(layout);
        interfaceC3048aMo12172C.mo12197N(1341673773);
        if (identitySuccessComponentLayoutM197857b != null) {
            C7437d navigationViewModel = interfaceC26302c.getNavigationViewModel();
            if (navigationViewModel != null && (function1M31249q3 = navigationViewModel.m31249q3()) != null) {
                function1M31249q3.invoke(C5916o0.f31079a);
            }
            C7437d navigationViewModel2 = interfaceC26302c.getNavigationViewModel();
            C45966r.m144804f(identitySuccessComponentLayoutM197857b, navigationViewModel2 != null ? navigationViewModel2.m31249q3() : null, interfaceC3048aMo12172C, 8);
            interfaceC26302c.mo78063F();
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        C84667f.m266462a(interfaceC26302c, actionHandler);
        C84665d.m266455b(interfaceC26302c, interfaceC3048aMo12172C, (i14 >> 3) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(layout, interfaceC26302c, actionHandler, i14));
        }
    }

    /* renamed from: b */
    public static final boolean m134682b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final boolean m134683c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final void m134684d(InterfaceC26302c interfaceC26302c, boolean z14, boolean z15, List<Section.Block> list, IdentitySingleColumnComponentLayout identitySingleColumnComponentLayout, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        CenteredSheetInfoModel centeredSheetInfoModel;
        IdentitySingleColumnComponentLayout.IdentityOneTapSelection identityOneTapSelection;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(35111992);
        if (C3049b.m12463J()) {
            C3049b.m12472S(35111992, i14, -1, "com.eg.universal_login.ui.common.component.composition.PageContent (CreatePage.kt:89)");
        }
        interfaceC3048aMo12172C.mo12197N(-861163322);
        if (!z15 && !interfaceC26302c.mo78089u2()) {
            if (identitySingleColumnComponentLayout.getToolbar() != null) {
                interfaceC3048aMo12172C.mo12197N(-861163230);
                IdentitySingleColumnComponentLayout.Toolbar toolbar = identitySingleColumnComponentLayout.getToolbar();
                if (toolbar != null) {
                    C45970v.m144824b(toolbar, interfaceC26302c, interfaceC3048aMo12172C, ((i14 << 3) & 112) | 8);
                }
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(-861163150);
                C21020d.m61607a(true, c.f170369d, interfaceC3048aMo12172C, 54, 0);
                interfaceC3048aMo12172C.mo12221Z();
            }
        }
        interfaceC3048aMo12172C.mo12221Z();
        if (!z14 && !z15 && (identityOneTapSelection = identitySingleColumnComponentLayout.getIdentityOneTapSelection()) != null) {
            m134688h(interfaceC26302c, identityOneTapSelection);
        }
        Section.LayoutSpace layoutSpaceM134687g = m134687g(identitySingleColumnComponentLayout);
        Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        InterfaceC3070c interfaceC3070cM12810m = layoutSpaceM134687g != null ? companion.m12810m() : companion.m12812o();
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12810m, false, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7571f);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        int i15 = (i14 << 3) & 112;
        C42746e.m134700c(list, interfaceC26302c, layoutSpaceM134687g, interfaceC3048aMo12172C, i15 | 520);
        EgdsToast egdsToastM134686f = m134686f(list);
        interfaceC3048aMo12172C.mo12197N(-1775918208);
        if (egdsToastM134686f != null) {
            C45969u.m144822a(egdsToastM134686f, interfaceC26302c, interfaceC3048aMo12172C, i15 | 8);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(-1775918138);
        if (z14 && (centeredSheetInfoModel = interfaceC26302c.getCenteredSheetInfoModel()) != null) {
            C90420d.m144714a(new d(interfaceC26302c), centeredSheetInfoModel, interfaceC3048aMo12172C, 64);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(-1775917798);
        if (z15) {
            interfaceC26302c.mo78066L0();
        }
        interfaceC3048aMo12172C.mo12221Z();
        ErrorDialog value = interfaceC26302c.mo78081k3().getValue();
        interfaceC3048aMo12172C.mo12197N(-861161983);
        if (value != null) {
            C45955g.m144727a(value, interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(interfaceC26302c, z14, z15, list, identitySingleColumnComponentLayout, i14));
        }
    }

    /* renamed from: f */
    public static final EgdsToast m134686f(List<Section.Block> list) {
        BasicBlock basicBlock;
        List<BasicBlock.Element> listM176161b;
        BasicBlock.Element element;
        Section.Block block = (Section.Block) CollectionsKt.m123306I0(list);
        if (block == null || (basicBlock = block.getBasicBlock()) == null || (listM176161b = basicBlock.m176161b()) == null || (element = listM176161b.get(0)) == null) {
            return null;
        }
        return element.getEgdsToast();
    }

    /* renamed from: g */
    public static final Section.LayoutSpace m134687g(@NotNull IdentitySingleColumnComponentLayout identitySingleColumnComponentLayout) {
        Section section;
        Section section2;
        Section.LayoutSpace layoutSpace;
        Intrinsics.checkNotNullParameter(identitySingleColumnComponentLayout, "<this>");
        IdentitySingleColumnComponentLayout.Main main = identitySingleColumnComponentLayout.getMain();
        if (main != null && (section2 = main.getSection()) != null && (layoutSpace = section2.getLayoutSpace()) != null) {
            return layoutSpace;
        }
        IdentitySingleColumnComponentLayout.Top top = identitySingleColumnComponentLayout.getTop();
        if (top == null || (section = top.getSection()) == null) {
            return null;
        }
        return section.getLayoutSpace();
    }

    /* renamed from: h */
    public static final void m134688h(@NotNull InterfaceC26302c viewModel, @NotNull IdentitySingleColumnComponentLayout.IdentityOneTapSelection oneTapFragment) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(oneTapFragment, "oneTapFragment");
        IdentityOneTapSelection identityOneTapSelectionM134711a = C42750i.m134711a(oneTapFragment);
        viewModel.mo78069U(identityOneTapSelectionM134711a);
        IdentityOneTapSelection.InputIdsMapping inputIdsMapping = identityOneTapSelectionM134711a.getInputIdsMapping();
        String strM271553b = inputIdsMapping != null ? C86530h.m271553b(inputIdsMapping) : null;
        if (strM271553b == null) {
            strM271553b = "";
        }
        viewModel.mo78174c2(strM271553b, null, C41063f.m123527n());
        IdentityOneTapSelection.InputIdsMapping inputIdsMapping2 = identityOneTapSelectionM134711a.getInputIdsMapping();
        String strM271552a = inputIdsMapping2 != null ? C86530h.m271552a(inputIdsMapping2) : null;
        viewModel.mo78174c2(strM271552a != null ? strM271552a : "", null, C41063f.m123527n());
        viewModel.mo78072b0();
    }
}
