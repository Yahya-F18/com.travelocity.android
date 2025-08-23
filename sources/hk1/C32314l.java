package hk1;

import ak1.C1246b;
import ak1.InterfaceC1248d;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fk1.C27398j;
import hk1.AbstractC32317o;
import hk1.AbstractC32318p;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.C20475j;
import kotlin.C36723b4;
import kotlin.C36734c3;
import kotlin.C36825ja;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.EnumC36992z0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import nc.AffiliatesToolboxMenuQuery;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesNavigateAction;
import p378kc.EGDSOverlayButton;
import p396l2.C42759h;
import p511pc.AffiliatesToolboxMenuResponseFragment;
import p511pc.AffiliatesToolboxMenuSuccessResponseFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75878a;
import uk1.C75879b;
import uk1.InterfaceC75880c;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateCreatorToolBoxV2.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00192\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lnc/a$d;", "state", "Lhk1/s;", "toolBoxParams", "Lkotlin/Function0;", "", "onCoachMarkSeen", "l", "(Ln0/d3;Lhk1/s;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lpc/g;", "data", "Lhk1/m;", "viewModel", "o", "(Lpc/g;Lhk1/s;Lhk1/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lhk1/p;", "view", "addToCollection", "Lkotlin/Function1;", "Lhk1/o;", "onEvent", "A", "(Lhk1/p;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljj1/b4;", "x", "(Lpc/g;Ljj1/b4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lpc/g$c;", "Landroidx/compose/ui/Modifier;", "modifier", "u", "(Lpc/g$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hk1.l */
/* loaded from: classes18.dex */
public final class C32314l {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.l$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f121473d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f121473d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f121473d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hk1.l$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f121474d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f121475e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f121476f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f121477g;

        /* renamed from: h */
        public final /* synthetic */ String f121478h;

        /* renamed from: i */
        public final /* synthetic */ String f121479i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f121480j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f121481k;

        /* renamed from: l */
        public final /* synthetic */ long f121482l;

        /* renamed from: m */
        public final /* synthetic */ String f121483m;

        /* renamed from: n */
        public final /* synthetic */ AffiliatesToolboxMenuSuccessResponseFragment f121484n;

        /* renamed from: o */
        public final /* synthetic */ Function1 f121485o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C36723b4 c36723b4, String str, String str2, Function0 function02, InterfaceC84103o0 interfaceC84103o0, long j14, String str3, AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment, Function1 function1) {
            super(2);
            this.f121475e = constraintLayoutScope;
            this.f121476f = function0;
            this.f121477g = c36723b4;
            this.f121478h = str;
            this.f121479i = str2;
            this.f121480j = function02;
            this.f121481k = interfaceC84103o0;
            this.f121482l = j14;
            this.f121483m = str3;
            this.f121484n = affiliatesToolboxMenuSuccessResponseFragment;
            this.f121485o = function1;
            this.f121474d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f121475e.getHelpersHashCode();
            this.f121475e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f121475e;
            interfaceC3048a.mo12271u(431836586);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(706667907);
            EnumC36992z0 enumC36992z0M109776S3 = this.f121477g.m109776S3();
            EnumC36992z0 enumC36992z0 = EnumC36992z0.f141961d;
            if (enumC36992z0M109776S3 == enumC36992z0 && this.f121477g.m109774Q3() && this.f121478h != null && this.f121479i != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "toolboxCoachMark");
                interfaceC3048a.mo12271u(706678570);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15584b, (Function1) objMo12199O);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7643d = C2066z0.m7643d(modifierM15580o, C42759h.m134762p(-C42759h.m134762p(c18518c.m48516z4(interfaceC3048a, i15) - c18518c.m48396k4(interfaceC3048a, i15))), c18518c.m48191K4(interfaceC3048a, i15));
                interfaceC3048a.mo12271u(706690379);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f121477g) | interfaceC3048a.mo12268t(this.f121480j);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new d(this.f121477g, this.f121480j);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM7643d, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048a.mo12271u(706697314);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f121480j) | interfaceC3048a.mo12203Q(this.f121481k) | interfaceC3048a.mo12286z(this.f121482l) | interfaceC3048a.mo12203Q(this.f121477g);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new e(this.f121480j, this.f121481k, this.f121482l, this.f121477g);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C27398j.m81592g(C3343t0.m14150a(modifierM8471d, (Function1) objMo12199O3), this.f121477g, this.f121483m, this.f121478h, this.f121479i, true, this.f121480j, null, interfaceC3048a, 196608, 128);
            }
            interfaceC3048a.mo12262r();
            AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton toolboxButton = this.f121484n.getToolboxButton();
            Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "creatorToolboxButton");
            interfaceC3048a.mo12271u(706722969);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = f.f121496d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C32314l.m95655u(toolboxButton, constraintLayoutScope.m15580o(modifierM15206a2, c3662gM15583a, (Function1) objMo12199O4), this.f121485o, interfaceC3048a, 0);
            if (this.f121477g.m109776S3() != enumC36992z0) {
                C84107p0.m264717d(this.f121481k, null, 1, null);
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(706729679);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f121481k);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new g(this.f121481k);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O5, interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
            if (this.f121475e.getHelpersHashCode() != helpersHashCode) {
                this.f121476f.invoke();
            }
        }
    }

    /* compiled from: AffiliateCreatorToolBoxV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.l$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f121486d;

        public c(C3662g c3662g) {
            this.f121486d = c3662g;
        }

        /* renamed from: a */
        public final void m95661a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f121486d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f121486d.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m95661a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolBoxV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.l$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f121487d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f121488e;

        public d(C36723b4 c36723b4, Function0<Unit> function0) {
            this.f121487d = c36723b4;
            this.f121488e = function0;
        }

        /* renamed from: a */
        public final void m95662a() {
            this.f121487d.m109811y4(EnumC36992z0.f141967j);
            this.f121488e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m95662a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolBoxV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.l$e */
    public static final class e implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f121489d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f121490e;

        /* renamed from: f */
        public final /* synthetic */ long f121491f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f121492g;

        /* compiled from: AffiliateCreatorToolBoxV2.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.creatorToolBoxV2.AffiliateCreatorToolBoxV2Kt$ToolBoxButtonCoachMarkWrapper$1$3$1$1", m123675f = "AffiliateCreatorToolBoxV2.kt", m123676l = {223}, m123677m = "invokeSuspend")
        /* renamed from: hk1.l$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f121493d;

            /* renamed from: e */
            public final /* synthetic */ long f121494e;

            /* renamed from: f */
            public final /* synthetic */ C36723b4 f121495f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, C36723b4 c36723b4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f121494e = j14;
                this.f121495f = c36723b4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f121494e, this.f121495f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f121493d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    long jM123970h = C41123b.m123970h(this.f121494e, 1000L);
                    this.f121493d = 1;
                    if (C84143y0.m264760b(jM123970h, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f121495f.m109811y4(EnumC36992z0.f141967j);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public e(Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, long j14, C36723b4 c36723b4) {
            this.f121489d = function0;
            this.f121490e = interfaceC84103o0;
            this.f121491f = j14;
            this.f121492g = c36723b4;
        }

        /* renamed from: a */
        public final void m95663a(InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f121489d.invoke();
            C84086k.m264625d(this.f121490e, null, null, new a(this.f121491f, this.f121492g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m95663a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolBoxV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.l$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f121496d = new f();

        /* renamed from: a */
        public final void m95664a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m95664a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolBoxV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hk1.l$g */
    public static final class g implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f121497d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hk1/l$g$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hk1.l$g$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84103o0 f121498a;

            public a(InterfaceC84103o0 interfaceC84103o0) {
                this.f121498a = interfaceC84103o0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                C84107p0.m264717d(this.f121498a, null, 1, null);
            }
        }

        public g(InterfaceC84103o0 interfaceC84103o0) {
            this.f121497d = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(this.f121497d);
        }
    }

    /* renamed from: A */
    public static final void m95633A(final AbstractC32318p abstractC32318p, final Function0<Unit> function0, final Function1<? super AbstractC32317o, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1807410020);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC32318p) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1807410020, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolBoxV2.getContent (AffiliateCreatorToolBoxV2.kt:111)");
            }
            interfaceC3048aMo12172C.mo12271u(498970495);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            C36825ja c36825ja = new C36825ja();
            InterfaceC44157c interfaceC44157c = (InterfaceC44157c) interfaceC3048aMo12172C.mo12231e(C44156b.m138993c());
            InterfaceC1248d<AffiliatesNavigateAction> interfaceC1248dM3806a = C1246b.m3806a(interfaceC3048aMo12172C, 0);
            if (abstractC32318p instanceof AbstractC32318p.b) {
                interfaceC3048aMo12172C.mo12271u(-1711515811);
                interfaceC3048aMo12172C.mo12262r();
                C36734c3.f141119a.m109924k(c20475j, null, function1);
            } else if (abstractC32318p instanceof AbstractC32318p.OpenMenu) {
                interfaceC3048aMo12172C.mo12271u(-1711299276);
                interfaceC3048aMo12172C.mo12262r();
                C36734c3.f141119a.m109924k(c20475j, ((AbstractC32318p.OpenMenu) abstractC32318p).getMenuData(), function1);
            } else if (abstractC32318p instanceof AbstractC32318p.LinkView) {
                interfaceC3048aMo12172C.mo12271u(-1711066993);
                AbstractC32318p.LinkView linkView = (AbstractC32318p.LinkView) abstractC32318p;
                C36734c3.f141119a.m109923i(c20475j, linkView.getAffiliateContext(), C66892f0.m209675E(interfaceC3048aMo12172C, 0), linkView.getRequest(), linkView.getAffilateViewModel(), false, false);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC32318p instanceof AbstractC32318p.StatsView) {
                interfaceC3048aMo12172C.mo12271u(-1710605775);
                AbstractC32318p.StatsView statsView = (AbstractC32318p.StatsView) abstractC32318p;
                C36734c3.f141119a.m109926p(c20475j, statsView.getAffiliateContext(), C66892f0.m209675E(interfaceC3048aMo12172C, 0), statsView.getRequest(), statsView.getAffiliateViewModel(), false, false, c36825ja, interfaceC44157c, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC32318p instanceof AbstractC32318p.UploadVideoView) {
                interfaceC3048aMo12172C.mo12271u(-1709896836);
                AbstractC32318p.UploadVideoView uploadVideoView = (AbstractC32318p.UploadVideoView) abstractC32318p;
                C36734c3.f141119a.m109925m(c20475j, uploadVideoView.getAffiliateContext(), C66892f0.m209675E(interfaceC3048aMo12172C, 0), uploadVideoView.getAffiliateViewModel(), uploadVideoView.getRequest(), (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()), (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), interfaceC44157c, c36825ja);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC32318p instanceof AbstractC32318p.a) {
                interfaceC3048aMo12172C.mo12271u(-1709270667);
                interfaceC3048aMo12172C.mo12262r();
                function0.invoke();
            } else {
                if (!(abstractC32318p instanceof AbstractC32318p.Navigate)) {
                    interfaceC3048aMo12172C.mo12271u(498979959);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1709111203);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC1248dM3806a.mo3800a(((AbstractC32318p.Navigate) abstractC32318p).getAffiliatesNavigateAction());
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hk1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32314l.m95634B(abstractC32318p, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m95634B(AbstractC32318p abstractC32318p, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95633A(abstractC32318p, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m95646l(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesToolboxMenuQuery.Data>> state, @NotNull final ToolboxInputParams toolBoxParams, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function0<Unit> function02;
        final Function0<Unit> function03;
        AffiliatesToolboxMenuResponseFragment affiliatesToolboxMenuResponseFragment;
        AffiliatesToolboxMenuQuery.AffiliatesToolbox affiliatesToolbox;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(toolBoxParams, "toolBoxParams");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2128560197);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(toolBoxParams) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function0;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1926922599);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hk1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32314l.m95647m();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128560197, i16, -1, "com.eg.shareduicomponents.affiliate.creatorToolBoxV2.AffiliateCreatorToolBoxMenuV2 (AffiliateCreatorToolBoxV2.kt:60)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AbstractC76863d<AffiliatesToolboxMenuQuery.Data> value = state.getValue();
            if (!(value instanceof AbstractC76863d.Error) && !(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                AffiliatesToolboxMenuQuery.Data dataMo240752a = state.getValue().mo240752a();
                AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment = null;
                AffiliatesToolboxMenuQuery.AffiliatesToolboxMenu affiliatesToolboxMenu = (dataMo240752a == null || (affiliatesToolbox = dataMo240752a.getAffiliatesToolbox()) == null) ? null : affiliatesToolbox.getAffiliatesToolboxMenu();
                if (affiliatesToolboxMenu != null && (affiliatesToolboxMenuResponseFragment = affiliatesToolboxMenu.getAffiliatesToolboxMenuResponseFragment()) != null) {
                    affiliatesToolboxMenuSuccessResponseFragment = affiliatesToolboxMenuResponseFragment.getAffiliatesToolboxMenuSuccessResponseFragment();
                }
                if (affiliatesToolboxMenuSuccessResponseFragment != null) {
                    AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment2 = affiliatesToolboxMenuSuccessResponseFragment;
                    m95649o(affiliatesToolboxMenuSuccessResponseFragment2, toolBoxParams, null, function02, interfaceC3048aMo12172C, (i16 & 112) | ((i16 << 3) & 7168), 4);
                    Iterator<T> it = affiliatesToolboxMenuSuccessResponseFragment2.m187114a().iterator();
                    while (it.hasNext()) {
                        C75879b.m237718G1(interfaceC74590vM234673a, ((AffiliatesToolboxMenuSuccessResponseFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), TripsShareDialogViewModelImpl.REFID_TOOLBAR);
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function03 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hk1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32314l.m95648n(state, toolBoxParams, function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m95647m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m95648n(InterfaceC53426d3 interfaceC53426d3, ToolboxInputParams toolboxInputParams, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m95646l(interfaceC53426d3, toolboxInputParams, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d6  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95649o(@org.jetbrains.annotations.NotNull final p511pc.AffiliatesToolboxMenuSuccessResponseFragment r16, @org.jetbrains.annotations.NotNull final hk1.ToolboxInputParams r17, hk1.C32315m r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hk1.C32314l.m95649o(pc.g, hk1.s, hk1.m, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m95650p(ToolboxInputParams toolboxInputParams) {
        toolboxInputParams.getAffiliateViewModel().m109792j4(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m95651q(C32315m c32315m, AbstractC32317o it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c32315m.m95669r3(it, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m95652r(AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment, ToolboxInputParams toolboxInputParams, C32315m c32315m, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m95649o(affiliatesToolboxMenuSuccessResponseFragment, toolboxInputParams, c32315m, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final C32315m m95653s(ToolboxInputParams toolboxInputParams, AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C32315m(toolboxInputParams);
    }

    /* renamed from: t */
    public static final Unit m95654t(C32315m c32315m, AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment, AbstractC32317o it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c32315m.m95669r3(it, affiliatesToolboxMenuSuccessResponseFragment.getMenu().getAffiliatesMenu());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m95655u(final AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton toolboxButton, final Modifier modifier, final Function1<? super AbstractC32317o, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSOverlayButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(141837452);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolboxButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(141837452, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolBoxV2.ToolBoxButton (AffiliateCreatorToolBoxV2.kt:253)");
            }
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(TripsShareDialogViewModelImpl.REFID_TOOLBAR, interfaceC3048aMo12172C, 6, 0);
            final AffiliatesButtonAction affiliatesButtonAction = toolboxButton.getAffiliatesButton().getAction().getAffiliatesButtonAction();
            EGDSOverlayButton eGDSOverlayButton = toolboxButton.getAffiliatesButton().getButton().getEGDSOverlayButton();
            String token = (eGDSOverlayButton == null || (icon = eGDSOverlayButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(-357106892);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                Modifier modifierM7587v = C2043r1.m7587v(modifier, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7587v);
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
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340255i), new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null), null, false, false, false, null, 116, null);
                interfaceC3048aMo12172C.mo12271u(410582655);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesButtonAction) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(toolboxButton);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hk1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32314l.m95656v(affiliatesButtonAction, function1, interfaceC75880cM237693a, toolboxButton);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hk1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32314l.m95657w(toolboxButton, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m95656v(AffiliatesButtonAction affiliatesButtonAction, Function1 function1, InterfaceC75880c interfaceC75880c, AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton toolboxButton) {
        function1.invoke(new AbstractC32317o.MenuButtonClick(affiliatesButtonAction));
        interfaceC75880c.mo237696a(C57833a.m180930g(toolboxButton.getAffiliatesButton()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m95657w(AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton toolboxButton, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95655u(toolboxButton, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m95658x(final AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment, final C36723b4 c36723b4, final Function0<Unit> function0, final Function1<? super AbstractC32317o, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment2;
        int i15;
        Function0<Unit> function02;
        AffiliatesButton affiliatesButton;
        AffiliatesButton.Button button;
        UiPrimaryButton uiPrimaryButton;
        AffiliatesCoachMark.OnAffiliatesSpannableText onAffiliatesSpannableText;
        List<AffiliatesCoachMark.InlineContent> listM118112a;
        AffiliatesCoachMark.InlineContent inlineContent;
        AffiliatesCoachMark.OnAffiliatesSpannableTextItem onAffiliatesSpannableTextItem;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-376133729);
        if ((i14 & 6) == 0) {
            affiliatesToolboxMenuSuccessResponseFragment2 = affiliatesToolboxMenuSuccessResponseFragment;
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesToolboxMenuSuccessResponseFragment2) ? 4 : 2) | i14;
        } else {
            affiliatesToolboxMenuSuccessResponseFragment2 = affiliatesToolboxMenuSuccessResponseFragment;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-376133729, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolBoxV2.ToolBoxButtonCoachMarkWrapper (AffiliateCreatorToolBoxV2.kt:188)");
            }
            String heading = affiliatesToolboxMenuSuccessResponseFragment2.getToolboxCoachMark().getAffiliatesCoachMark().getHeading();
            AffiliatesCoachMark.Instruction instruction = (AffiliatesCoachMark.Instruction) CollectionsKt.firstOrNull(affiliatesToolboxMenuSuccessResponseFragment2.getToolboxCoachMark().getAffiliatesCoachMark().m118105d());
            String text = (instruction == null || (onAffiliatesSpannableText = instruction.getOnAffiliatesSpannableText()) == null || (listM118112a = onAffiliatesSpannableText.m118112a()) == null || (inlineContent = (AffiliatesCoachMark.InlineContent) CollectionsKt.firstOrNull(listM118112a)) == null || (onAffiliatesSpannableTextItem = inlineContent.getOnAffiliatesSpannableTextItem()) == null) ? null : onAffiliatesSpannableTextItem.getText();
            AffiliatesCoachMark.DismissButton dismissButton = affiliatesToolboxMenuSuccessResponseFragment2.getToolboxCoachMark().getAffiliatesCoachMark().getDismissButton();
            String primary = (dismissButton == null || (affiliatesButton = dismissButton.getAffiliatesButton()) == null || (button = affiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary();
            long autoDismissAfterSecs = affiliatesToolboxMenuSuccessResponseFragment2.getToolboxCoachMark().getAffiliatesCoachMark().getAutoDismissAfterSecs() * 1000;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12197N(-270267587);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion2, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), c36723b4, text, primary, function02, coroutineScope, autoDismissAfterSecs, heading, affiliatesToolboxMenuSuccessResponseFragment2, function1)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hk1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32314l.m95659y(affiliatesToolboxMenuSuccessResponseFragment, c36723b4, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m95659y(AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment, C36723b4 c36723b4, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95658x(affiliatesToolboxMenuSuccessResponseFragment, c36723b4, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
