package ik1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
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
import ke.UiPrimaryButton;
import kotlin.C20475j;
import kotlin.C36723b4;
import kotlin.C36734c3;
import kotlin.C36792h1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.EnumC36992z0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCreateLinkAction;
import p378kc.AffiliatesStripeSuccessResponse;
import p396l2.C42759h;
import p659v1.InterfaceC77038w;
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

/* compiled from: GetLink.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Lkc/iq;", "data", "Ljj1/b4;", "viewModel", "Lkotlin/Function0;", "", "onCoachMarkSeen", "e", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;Lkc/iq;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "h", "(Landroidx/compose/ui/Modifier;Lkc/iq;Lmd0/s7;Lmd0/u40;Lmd0/v9;Ljj1/b4;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ik1.s */
/* loaded from: classes18.dex */
public final class C34860s {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.s$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f132694d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f132694d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f132694d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ik1.s$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132695d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f132696e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f132697f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f132698g;

        /* renamed from: h */
        public final /* synthetic */ String f132699h;

        /* renamed from: i */
        public final /* synthetic */ String f132700i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f132701j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f132702k;

        /* renamed from: l */
        public final /* synthetic */ long f132703l;

        /* renamed from: m */
        public final /* synthetic */ String f132704m;

        /* renamed from: n */
        public final /* synthetic */ AffiliatesStripeSuccessResponse f132705n;

        /* renamed from: o */
        public final /* synthetic */ AffiliatesClientContextInput f132706o;

        /* renamed from: p */
        public final /* synthetic */ ContextInput f132707p;

        /* renamed from: q */
        public final /* synthetic */ AffiliatesCreateLinkRequestInput f132708q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C36723b4 c36723b4, String str, String str2, Function0 function02, InterfaceC84103o0 interfaceC84103o0, long j14, String str3, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput) {
            super(2);
            this.f132696e = constraintLayoutScope;
            this.f132697f = function0;
            this.f132698g = c36723b4;
            this.f132699h = str;
            this.f132700i = str2;
            this.f132701j = function02;
            this.f132702k = interfaceC84103o0;
            this.f132703l = j14;
            this.f132704m = str3;
            this.f132705n = affiliatesStripeSuccessResponse;
            this.f132706o = affiliatesClientContextInput;
            this.f132707p = contextInput;
            this.f132708q = affiliatesCreateLinkRequestInput;
            this.f132695d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            int helpersHashCode = this.f132696e.getHelpersHashCode();
            this.f132696e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f132696e;
            interfaceC3048a2.mo12271u(116355069);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a2.mo12271u(835038542);
            if (this.f132698g.m109776S3() == EnumC36992z0.f141962e && this.f132699h != null && this.f132700i != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(835045580);
                boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15583a);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(c3662gM15583a);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7643d = C2066z0.m7643d(modifierM15580o, C42759h.m134762p(-C42759h.m134762p(c18518c.m48516z4(interfaceC3048a2, i15) - c18518c.m48396k4(interfaceC3048a2, i15))), c18518c.m48191K4(interfaceC3048a2, i15));
                interfaceC3048a2.mo12271u(835057388);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.f132698g) | interfaceC3048a2.mo12268t(this.f132701j);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new d(this.f132698g, this.f132701j);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM7643d, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048a2.mo12271u(835064291);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(this.f132701j) | interfaceC3048a2.mo12203Q(this.f132702k) | interfaceC3048a2.mo12286z(this.f132703l) | interfaceC3048a2.mo12203Q(this.f132698g);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    e eVar = new e(this.f132701j, this.f132702k, this.f132703l, this.f132698g);
                    interfaceC3048a2.mo12187I(eVar);
                    objMo12199O3 = eVar;
                }
                interfaceC3048a2.mo12262r();
                C27398j.m81592g(C3343t0.m14150a(modifierM8471d, (Function1) objMo12199O3), this.f132698g, this.f132704m, this.f132699h, this.f132700i, true, this.f132701j, null, interfaceC3048a, 196608, 128);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "getLinkButton");
            interfaceC3048a2.mo12271u(835088586);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = f.f132719d;
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C34860s.m104262h(constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O4), this.f132705n, this.f132706o, this.f132707p, this.f132708q, this.f132698g, interfaceC3048a2, 0);
            interfaceC3048a.mo12262r();
            if (this.f132696e.getHelpersHashCode() != helpersHashCode) {
                this.f132697f.invoke();
            }
        }
    }

    /* compiled from: GetLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.s$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f132709d;

        public c(C3662g c3662g) {
            this.f132709d = c3662g;
        }

        /* renamed from: a */
        public final void m104266a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f132709d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f132709d.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m104266a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: GetLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.s$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f132710d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f132711e;

        public d(C36723b4 c36723b4, Function0<Unit> function0) {
            this.f132710d = c36723b4;
            this.f132711e = function0;
        }

        /* renamed from: a */
        public final void m104267a() {
            this.f132710d.m109811y4(EnumC36992z0.f141966i);
            this.f132711e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m104267a();
            return Unit.f159932a;
        }
    }

    /* compiled from: GetLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.s$e */
    public static final class e implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f132712d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f132713e;

        /* renamed from: f */
        public final /* synthetic */ long f132714f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f132715g;

        /* compiled from: GetLink.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.creatorToolbox.GetLinkKt$AffiliateGetLink$1$3$1$1", m123675f = "GetLink.kt", m123676l = {85}, m123677m = "invokeSuspend")
        /* renamed from: ik1.s$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f132716d;

            /* renamed from: e */
            public final /* synthetic */ long f132717e;

            /* renamed from: f */
            public final /* synthetic */ C36723b4 f132718f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, C36723b4 c36723b4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f132717e = j14;
                this.f132718f = c36723b4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f132717e, this.f132718f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f132716d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    long jM123970h = C41123b.m123970h(this.f132717e, 1000L);
                    this.f132716d = 1;
                    if (C84143y0.m264760b(jM123970h, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f132718f.m109811y4(EnumC36992z0.f141966i);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public e(Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, long j14, C36723b4 c36723b4) {
            this.f132712d = function0;
            this.f132713e = interfaceC84103o0;
            this.f132714f = j14;
            this.f132715g = c36723b4;
        }

        /* renamed from: a */
        public final void m104268a(InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f132712d.invoke();
            C84086k.m264625d(this.f132713e, null, null, new a(this.f132714f, this.f132715g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m104268a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: GetLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.s$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f132719d = new f();

        /* renamed from: a */
        public final void m104269a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m104269a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ik1/s$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ik1.s$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84103o0 f132720a;

        public g(InterfaceC84103o0 interfaceC84103o0) {
            this.f132720a = interfaceC84103o0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C84107p0.m264717d(this.f132720a, null, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104259e(md0.AffiliatesClientContextInput r24, md0.ContextInput r25, md0.AffiliatesCreateLinkRequestInput r26, @org.jetbrains.annotations.NotNull final p378kc.AffiliatesStripeSuccessResponse r27, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ik1.C34860s.m104259e(md0.s7, md0.u40, md0.v9, kc.iq, jj1.b4, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final InterfaceC53418c0 m104260f(InterfaceC84103o0 interfaceC84103o0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new g(interfaceC84103o0);
    }

    /* renamed from: g */
    public static final Unit m104261g(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104259e(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, affiliatesStripeSuccessResponse, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m104262h(final Modifier modifier, final AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, final AffiliatesClientContextInput affiliatesClientContextInput, final ContextInput contextInput, final AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, final C36723b4 c36723b4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        UiPrimaryButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-813251117);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesStripeSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesClientContextInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateLinkRequestInput) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-813251117, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolbox.GetLinkButton (GetLink.kt:121)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            UiPrimaryButton uiPrimaryButton = affiliatesStripeSuccessResponse.getGetLinkButton().getAffiliatesButton().getButton().getUiPrimaryButton();
            String token = (uiPrimaryButton == null || (icon = uiPrimaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(397477710);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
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
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Overlay(EnumC82438h.f340255i), new AbstractC82436f.IconOnly(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C36792h1.m110213u(token, interfaceC3048aMo12172C, 0)), null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-1640231266);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c36723b4) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(affiliatesClientContextInput) | interfaceC3048aMo12172C.mo12203Q(contextInput) | interfaceC3048aMo12172C.mo12203Q(affiliatesCreateLinkRequestInput) | interfaceC3048aMo12172C.mo12203Q(affiliatesStripeSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: ik1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34860s.m104263i(c36723b4, c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, affiliatesStripeSuccessResponse, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048a2, 0, 12);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ik1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C34860s.m104264j(modifier, affiliatesStripeSuccessResponse, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m104263i(C36723b4 c36723b4, C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, InterfaceC74590v interfaceC74590v) {
        c36723b4.m109811y4(EnumC36992z0.f141966i);
        C36734c3.f141119a.m109923i(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, false, false);
        AffiliatesCreateLinkAction affiliatesCreateLinkAction = affiliatesStripeSuccessResponse.getGetLinkButton().getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCreateLinkAction();
        if (affiliatesCreateLinkAction != null) {
            C75879b.m237790d1(interfaceC74590v, affiliatesCreateLinkAction, TripsShareDialogViewModelImpl.REFID_TOOLBAR);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m104264j(Modifier modifier, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104262h(modifier, affiliatesStripeSuccessResponse, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
