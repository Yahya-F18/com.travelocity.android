package kotlin;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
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
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fk1.C27398j;
import ik1.C34850i;
import ik1.C34855n;
import ik1.C34860s;
import ik1.C34865x;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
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
import kotlin.text.C41405k;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesVideoUploadRequestInput;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesStripeQuery;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesStripeFailureResponse;
import p378kc.AffiliatesStripeSuccessResponse;
import p378kc.EGDSOverlayButton;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import rz2.C66903q;
import s72.C68036l;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateCreatorToolbox.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001aU\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aE\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aE\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"", "iconToken", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Lmd0/s7;", "affiliatesContextData", "Lmd0/u40;", "context", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ln0/d3;", "Luz2/d;", "Lic/j$c;", "state", "Ljj1/b4;", "vm", "Lkotlin/Function0;", "", "onCoachMarkSeen", "h", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;Ln0/d3;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "clientContext", "affiliatesStripeQueryData", "viewModel", "j", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;Lic/j$c;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/iq;", "data", "r", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;Lkc/iq;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "l", "(Lkc/iq;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "o", "(Landroidx/compose/ui/Modifier;Lkc/iq;Ljj1/b4;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.h1 */
/* loaded from: classes18.dex */
public final class C36792h1 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.h1$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f141394d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f141394d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f141394d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.h1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f141395d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f141396e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f141397f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f141398g;

        /* renamed from: h */
        public final /* synthetic */ String f141399h;

        /* renamed from: i */
        public final /* synthetic */ String f141400i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f141401j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f141402k;

        /* renamed from: l */
        public final /* synthetic */ long f141403l;

        /* renamed from: m */
        public final /* synthetic */ String f141404m;

        /* renamed from: n */
        public final /* synthetic */ AffiliatesStripeSuccessResponse f141405n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C36723b4 c36723b4, String str, String str2, Function0 function02, InterfaceC84103o0 interfaceC84103o0, long j14, String str3, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse) {
            super(2);
            this.f141396e = constraintLayoutScope;
            this.f141397f = function0;
            this.f141398g = c36723b4;
            this.f141399h = str;
            this.f141400i = str2;
            this.f141401j = function02;
            this.f141402k = interfaceC84103o0;
            this.f141403l = j14;
            this.f141404m = str3;
            this.f141405n = affiliatesStripeSuccessResponse;
            this.f141395d = i14;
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
            int helpersHashCode = this.f141396e.getHelpersHashCode();
            this.f141396e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f141396e;
            interfaceC3048a.mo12271u(-838936645);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(527128100);
            if (this.f141398g.m109776S3() == EnumC36992z0.f141961d && this.f141398g.m109774Q3() && this.f141399h != null && this.f141400i != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "toolboxCoachMark");
                interfaceC3048a.mo12271u(527138763);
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
                interfaceC3048a.mo12271u(527150572);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141398g) | interfaceC3048a.mo12268t(this.f141401j);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new d(this.f141398g, this.f141401j);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM7643d, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048a.mo12271u(527157507);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f141401j) | interfaceC3048a.mo12203Q(this.f141402k) | interfaceC3048a.mo12286z(this.f141403l) | interfaceC3048a.mo12203Q(this.f141398g);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object eVar = new e(this.f141401j, this.f141402k, this.f141403l, this.f141398g);
                    interfaceC3048a.mo12187I(eVar);
                    objMo12199O3 = eVar;
                }
                interfaceC3048a.mo12262r();
                C27398j.m81592g(C3343t0.m14150a(modifierM8471d, (Function1) objMo12199O3), this.f141398g, this.f141404m, this.f141399h, this.f141400i, true, this.f141401j, null, interfaceC3048a, 196608, 128);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "creatorToolboxButton");
            interfaceC3048a.mo12271u(527182121);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = f.f141416d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C36792h1.m110207o(constraintLayoutScope.m15580o(modifierM15206a2, c3662gM15583a, (Function1) objMo12199O4), this.f141405n, this.f141398g, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f141396e.getHelpersHashCode() != helpersHashCode) {
                this.f141397f.invoke();
            }
        }
    }

    /* compiled from: AffiliateCreatorToolbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.h1$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f141406d;

        public c(C3662g c3662g) {
            this.f141406d = c3662g;
        }

        /* renamed from: a */
        public final void m110214a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f141406d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f141406d.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m110214a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.h1$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f141407d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f141408e;

        public d(C36723b4 c36723b4, Function0<Unit> function0) {
            this.f141407d = c36723b4;
            this.f141408e = function0;
        }

        /* renamed from: a */
        public final void m110215a() {
            this.f141407d.m109811y4(EnumC36992z0.f141967j);
            this.f141408e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m110215a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.h1$e */
    public static final class e implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f141409d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f141410e;

        /* renamed from: f */
        public final /* synthetic */ long f141411f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f141412g;

        /* compiled from: AffiliateCreatorToolbox.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateCreatorToolboxKt$CreatorToolbox$1$3$1$1", m123675f = "AffiliateCreatorToolbox.kt", m123676l = {233}, m123677m = "invokeSuspend")
        /* renamed from: jj1.h1$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f141413d;

            /* renamed from: e */
            public final /* synthetic */ long f141414e;

            /* renamed from: f */
            public final /* synthetic */ C36723b4 f141415f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, C36723b4 c36723b4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f141414e = j14;
                this.f141415f = c36723b4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f141414e, this.f141415f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f141413d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    long jM123970h = C41123b.m123970h(this.f141414e, 1000L);
                    this.f141413d = 1;
                    if (C84143y0.m264760b(jM123970h, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f141415f.m109811y4(EnumC36992z0.f141967j);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public e(Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, long j14, C36723b4 c36723b4) {
            this.f141409d = function0;
            this.f141410e = interfaceC84103o0;
            this.f141411f = j14;
            this.f141412g = c36723b4;
        }

        /* renamed from: a */
        public final void m110216a(InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f141409d.invoke();
            C84086k.m264625d(this.f141410e, null, null, new a(this.f141411f, this.f141412g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m110216a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateCreatorToolbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.h1$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f141416d = new f();

        /* renamed from: a */
        public final void m110217a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m110217a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jj1/h1$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.h1$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84103o0 f141417a;

        public g(InterfaceC84103o0 interfaceC84103o0) {
            this.f141417a = interfaceC84103o0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C84107p0.m264717d(this.f141417a, null, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0147  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110200h(md0.AffiliatesClientContextInput r10, md0.ContextInput r11, @org.jetbrains.annotations.NotNull final md0.AffiliatesCreateLinkRequestInput r12, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p317ic.AffiliatesStripeQuery.Data>> r13, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36792h1.m110200h(md0.s7, md0.u40, md0.v9, n0.d3, jj1.b4, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m110201i(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, InterfaceC53426d3 interfaceC53426d3, C36723b4 c36723b4, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110200h(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, interfaceC53426d3, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m110202j(@NotNull final AffiliatesClientContextInput clientContext, @NotNull final ContextInput context, @NotNull final AffiliatesCreateLinkRequestInput request, @NotNull final AffiliatesStripeQuery.Data affiliatesStripeQueryData, @NotNull final C36723b4 viewModel, @NotNull final Function0<Unit> onCoachMarkSeen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(affiliatesStripeQueryData, "affiliatesStripeQueryData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onCoachMarkSeen, "onCoachMarkSeen");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1647971987);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(clientContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(request) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesStripeQueryData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCoachMarkSeen) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647971987, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateStripeQueryResponseHandler (AffiliateCreatorToolbox.kt:99)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliatesStripeQuery.AffiliatesStripe affiliatesStripe = affiliatesStripeQueryData.getAffiliatesStripe();
            if (C41405k.m130416u(affiliatesStripe != null ? affiliatesStripe.get__typename() : null, "AffiliatesStripeSuccessResponse")) {
                AffiliatesStripeQuery.AffiliatesStripe affiliatesStripe2 = affiliatesStripeQueryData.getAffiliatesStripe();
                AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse = affiliatesStripe2 != null ? affiliatesStripe2.getAffiliatesStripeSuccessResponse() : null;
                if (affiliatesStripeSuccessResponse != null) {
                    m110210r(clientContext, context, request, affiliatesStripeSuccessResponse, viewModel, onCoachMarkSeen, interfaceC3048aMo12172C, i15 & 517118);
                    Iterator<T> it = affiliatesStripeSuccessResponse.m117992g().iterator();
                    while (it.hasNext()) {
                        C75879b.m237718G1(interfaceC74590vM234673a, ((AffiliatesStripeSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), TripsShareDialogViewModelImpl.REFID_TOOLBAR);
                    }
                }
            } else {
                AffiliatesStripeQuery.AffiliatesStripe affiliatesStripe3 = affiliatesStripeQueryData.getAffiliatesStripe();
                if ((affiliatesStripe3 != null ? affiliatesStripe3.getAffiliatesStripeFailureResponse() : null) != null) {
                    Iterator<T> it4 = affiliatesStripeQueryData.getAffiliatesStripe().getAffiliatesStripeFailureResponse().m117480b().iterator();
                    while (it4.hasNext()) {
                        C75879b.m237823l2(interfaceC74590vM234673a, ((AffiliatesStripeFailureResponse.ImpressionAnalytic) it4.next()).getAffiliatesImpressionAnalyticEvent(), TripsShareDialogViewModelImpl.REFID_TOOLBAR);
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36792h1.m110203k(clientContext, context, request, affiliatesStripeQueryData, viewModel, onCoachMarkSeen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m110203k(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, AffiliatesStripeQuery.Data data, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110202j(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, data, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m110204l(final AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final C36723b4 c36723b42;
        AffiliatesButton affiliatesButton;
        AffiliatesButton.Button button;
        UiPrimaryButton uiPrimaryButton;
        AffiliatesCoachMark.OnAffiliatesSpannableText onAffiliatesSpannableText;
        List<AffiliatesCoachMark.InlineContent> listM118112a;
        AffiliatesCoachMark.InlineContent inlineContent;
        AffiliatesCoachMark.OnAffiliatesSpannableTextItem onAffiliatesSpannableTextItem;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(173405150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesStripeSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            c36723b42 = c36723b4;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(173405150, i15, -1, "com.eg.shareduicomponents.affiliate.CreatorToolbox (AffiliateCreatorToolbox.kt:198)");
            }
            String heading = affiliatesStripeSuccessResponse.getToolboxCoachMark().getAffiliatesCoachMark().getHeading();
            AffiliatesCoachMark.Instruction instruction = (AffiliatesCoachMark.Instruction) CollectionsKt.firstOrNull(affiliatesStripeSuccessResponse.getToolboxCoachMark().getAffiliatesCoachMark().m118105d());
            String text = (instruction == null || (onAffiliatesSpannableText = instruction.getOnAffiliatesSpannableText()) == null || (listM118112a = onAffiliatesSpannableText.m118112a()) == null || (inlineContent = (AffiliatesCoachMark.InlineContent) CollectionsKt.firstOrNull(listM118112a)) == null || (onAffiliatesSpannableTextItem = inlineContent.getOnAffiliatesSpannableTextItem()) == null) ? null : onAffiliatesSpannableTextItem.getText();
            AffiliatesCoachMark.DismissButton dismissButton = affiliatesStripeSuccessResponse.getToolboxCoachMark().getAffiliatesCoachMark().getDismissButton();
            String primary = (dismissButton == null || (affiliatesButton = dismissButton.getAffiliatesButton()) == null || (button = affiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary();
            long autoDismissAfterSecs = affiliatesStripeSuccessResponse.getToolboxCoachMark().getAffiliatesCoachMark().getAutoDismissAfterSecs() * 1000;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(companion2, false, new a(c3673l0), 1, null);
            c36723b42 = c36723b4;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048a2, -819894182, true, new b(constraintLayoutScope, 0, function0M122968b, c36723b4, text, primary, function0, coroutineScope, autoDismissAfterSecs, heading, affiliatesStripeSuccessResponse)), interfaceC3321k0M122967a, interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12221Z();
            if (c36723b42.m109776S3() != EnumC36992z0.f141961d) {
                C84107p0.m264717d(coroutineScope, null, 1, null);
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12271u(-1930064207);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(coroutineScope);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: jj1.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36792h1.m110205m(coroutineScope, (C53423d0) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O5, interfaceC3048a2, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36792h1.m110206n(affiliatesStripeSuccessResponse, c36723b42, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final InterfaceC53418c0 m110205m(InterfaceC84103o0 interfaceC84103o0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new g(interfaceC84103o0);
    }

    /* renamed from: n */
    public static final Unit m110206n(AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110204l(affiliatesStripeSuccessResponse, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m110207o(final Modifier modifier, final AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, final C36723b4 c36723b4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSOverlayButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1602549353);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesStripeSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1602549353, i15, -1, "com.eg.shareduicomponents.affiliate.CreatorToolboxButton (AffiliateCreatorToolbox.kt:263)");
            }
            EGDSOverlayButton eGDSOverlayButton = affiliatesStripeSuccessResponse.getToolboxButton().getAffiliatesButton().getButton().getEGDSOverlayButton();
            String token = (eGDSOverlayButton == null || (icon = eGDSOverlayButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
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
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes((c36723b4.m109776S3() == EnumC36992z0.f141962e || c36723b4.m109776S3() == EnumC36992z0.f141966i) ? new AbstractC82441k.Overlay(EnumC82438h.f340255i) : new AbstractC82441k.Secondary(EnumC82438h.f340255i), new AbstractC82436f.IconOnly(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), m110213u(token, interfaceC3048aMo12172C, 0)), null, 2, null), null, false, false, false, null, 116, null);
            interfaceC3048aMo12172C.mo12271u(-840944698);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c36723b4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36792h1.m110208p(c36723b4);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36792h1.m110209q(modifier, affiliatesStripeSuccessResponse, c36723b4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m110208p(C36723b4 c36723b4) {
        c36723b4.m109779V3();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m110209q(Modifier modifier, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110207o(modifier, affiliatesStripeSuccessResponse, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m110210r(@NotNull final AffiliatesClientContextInput clientContext, @NotNull final ContextInput context, @NotNull final AffiliatesCreateLinkRequestInput request, @NotNull AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, @NotNull C36723b4 c36723b4, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesStripeSuccessResponse data = affiliatesStripeSuccessResponse;
        C36723b4 viewModel = c36723b4;
        Function0<Unit> onCoachMarkSeen = function0;
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onCoachMarkSeen, "onCoachMarkSeen");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-546793215);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(clientContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(request) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCoachMarkSeen) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-546793215, i15, -1, "com.eg.shareduicomponents.affiliate.CreatorToolboxMenu (AffiliateCreatorToolbox.kt:138)");
            }
            String str = (String) C77246a.m242495c(viewModel.m109768K3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-695393171);
            if (viewModel.m109773P3() && viewModel.m109787e4()) {
                int i17 = i15;
                i16 = i17;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C34865x.m104274e(clientContext, context, request, data, viewModel, onCoachMarkSeen, interfaceC3048a2, i17 & 524286, 0);
            } else {
                i16 = i15;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-695381255);
            if (c36723b4.m109775R3() && c36723b4.m109787e4()) {
                data = affiliatesStripeSuccessResponse;
                viewModel = c36723b4;
                onCoachMarkSeen = function0;
                C34855n.m104245e(clientContext, context, new AffiliatesVideoUploadRequestInput(str), data, viewModel, onCoachMarkSeen, interfaceC3048a2, i16 & 523390, 0);
            } else {
                data = affiliatesStripeSuccessResponse;
                viewModel = c36723b4;
                onCoachMarkSeen = function0;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-695366200);
            if (viewModel.m109771N3() && viewModel.m109787e4()) {
                C34850i.m104225i(data, viewModel, onCoachMarkSeen, interfaceC3048a2, (i16 >> 9) & 1022);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-695357554);
            if (viewModel.m109787e4()) {
                C34860s.m104259e(clientContext, context, request, data, viewModel, onCoachMarkSeen, interfaceC3048a2, i16 & 524286, 0);
            }
            interfaceC3048a2.mo12262r();
            m110204l(data, viewModel, onCoachMarkSeen, interfaceC3048a2, (i16 >> 9) & 1022);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function02 = onCoachMarkSeen;
            final C36723b4 c36723b42 = viewModel;
            final AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse2 = data;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36792h1.m110211s(clientContext, context, request, affiliatesStripeSuccessResponse2, c36723b42, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m110211s(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110210r(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, affiliatesStripeSuccessResponse, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: u */
    public static final String m110213u(String str, InterfaceC3048a interfaceC3048a, int i14) {
        String str2;
        interfaceC3048a.mo12271u(-782245946);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-782245946, i14, -1, "com.eg.shareduicomponents.affiliate.iconTokenString (AffiliateCreatorToolbox.kt:55)");
        }
        if (str != null) {
            str2 = "icon__" + str;
        } else {
            str2 = "null";
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str2;
    }
}
