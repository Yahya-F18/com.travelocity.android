package fs1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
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
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import qs1.BookingConfirmationCardModel;
import qs1.BookingConfirmationModel;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: BookingConfirmation.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u001aC\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001ae\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/b;", "model", "Lkotlin/Function0;", "", "onImageImpression", "Lkotlin/Function1;", "", "onViewReceiptClick", "h", "(Landroidx/compose/ui/Modifier;Lqs1/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "imageUrl", "title", "actionText", "iconResource", "linkContentDescription", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "m", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "o", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fs1.g */
/* loaded from: classes18.dex */
public final class C27957g {

    /* compiled from: BookingConfirmation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f103598d;

        /* renamed from: e */
        public final /* synthetic */ String f103599e;

        /* renamed from: f */
        public final /* synthetic */ String f103600f;

        /* renamed from: g */
        public final /* synthetic */ String f103601g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f103602h;

        public a(String str, String str2, String str3, String str4, Function0<Unit> function0) {
            this.f103598d = str;
            this.f103599e = str2;
            this.f103600f = str3;
            this.f103601g = str4;
            this.f103602h = function0;
        }

        /* renamed from: a */
        public final void m83298a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-480951957, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmationCard.<anonymous> (BookingConfirmation.kt:123)");
            }
            C27957g.m83295o(null, this.f103598d, this.f103599e, this.f103600f, this.f103601g, this.f103602h, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83298a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f103603d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f103603d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f103603d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fs1.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f103604d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f103605e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f103606f;

        /* renamed from: g */
        public final /* synthetic */ String f103607g;

        /* renamed from: h */
        public final /* synthetic */ String f103608h;

        /* renamed from: i */
        public final /* synthetic */ String f103609i;

        /* renamed from: j */
        public final /* synthetic */ String f103610j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f103611k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, String str2, String str3, String str4, Function0 function02) {
            super(2);
            this.f103605e = constraintLayoutScope;
            this.f103606f = function0;
            this.f103607g = str;
            this.f103608h = str2;
            this.f103609i = str3;
            this.f103610j = str4;
            this.f103611k = function02;
            this.f103604d = i14;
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
            int helpersHashCode = this.f103605e.getHelpersHashCode();
            this.f103605e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f103605e;
            interfaceC3048a.mo12271u(-642730453);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(533458425);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = d.f103612d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(533462813);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = e.f103613d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46503d(C62963h.m195970k(this.f103607g, null, C18515R.drawable.icon__receipt, interfaceC3048a, 0, 1), EnumC59867a.f237976g, C77028m.m241498f(modifierM15580o, false, (Function1) objMo12199O2, 1, null), null, C18516a.f60310a.m47198Rl(interfaceC3048a, C18516a.f60311b), interfaceC3048a, 48, 8);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48517z5 = c18518c.m48517z5(interfaceC3048a, i15);
            float fM48112A5 = c18518c.m48112A5(interfaceC3048a, i15);
            interfaceC3048a.mo12271u(533480202);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48112A5);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new f(c3662gM15583a, fM48112A5);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3), "BookingConfirmationText");
            C18465v0.m46468a(this.f103608h, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048a.mo12271u(533496396);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48517z5);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new g(c3662gM15584b, fM48517z5);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(new AbstractC72106j.c(this.f103609i, EnumC72105i.f289077h, false, false, 0.0f, 0, this.f103610j, 60, null), C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O4), "BookingConfirmationLink"), this.f103611k, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
            interfaceC3048a.mo12262r();
            if (this.f103605e.getHelpersHashCode() != helpersHashCode) {
                this.f103606f.invoke();
            }
        }
    }

    /* compiled from: BookingConfirmation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f103612d = new d();

        /* renamed from: a */
        public final void m83299a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83299a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingConfirmation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$e */
    public static final class e implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f103613d = new e();

        /* renamed from: a */
        public final void m83300a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            C77035t.m241666u0(semantics, "BookingConfirmationIcon");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m83300a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingConfirmation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f103614d;

        /* renamed from: e */
        public final /* synthetic */ float f103615e;

        public f(C3662g c3662g, float f14) {
            this.f103614d = c3662g;
            this.f103615e = f14;
        }

        /* renamed from: a */
        public final void m83301a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f103614d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f103614d.getEnd(), this.f103615e, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83301a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingConfirmation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.g$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f103616d;

        /* renamed from: e */
        public final /* synthetic */ float f103617e;

        public g(C3662g c3662g, float f14) {
            this.f103616d = c3662g;
            this.f103617e = f14;
        }

        /* renamed from: a */
        public final void m83302a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f103616d.getBottom(), this.f103617e, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f103616d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83302a(c3660f);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m83287g(androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, final java.lang.String r33, final java.lang.String r34, final java.lang.String r35, final java.lang.String r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fs1.C27957g.m83287g(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final void m83288h(Modifier modifier, @NotNull final BookingConfirmationModel model, @NotNull final Function0<Unit> onImageImpression, @NotNull final Function1<? super String, Unit> onViewReceiptClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onImageImpression, "onImageImpression");
        Intrinsics.checkNotNullParameter(onViewReceiptClick, "onViewReceiptClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-552312917);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(model) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onImageImpression) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onViewReceiptClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-552312917, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmation (BookingConfirmation.kt:48)");
            }
            modifier3 = modifier4;
            String imageUrl = model.getImageUrl();
            BookingConfirmationCardModel card = model.getCard();
            String title = card != null ? card.getTitle() : null;
            BookingConfirmationCardModel card2 = model.getCard();
            String actionText = card2 != null ? card2.getActionText() : null;
            BookingConfirmationCardModel card3 = model.getCard();
            String iconResource = card3 != null ? card3.getIconResource() : null;
            BookingConfirmationCardModel card4 = model.getCard();
            String strM196039c = card4 != null ? card4.m196039c() : null;
            interfaceC3048aMo12172C.mo12271u(-2063048222);
            boolean z14 = ((i16 & 7168) == 2048) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fs1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27957g.m83289i(onViewReceiptClick, model);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = actionText;
            m83287g(modifier3, imageUrl, title, str, iconResource, strM196039c, onImageImpression, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i16 << 12) & 3670016) | (i16 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27957g.m83290j(modifier5, model, onImageImpression, onViewReceiptClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m83289i(Function1 function1, BookingConfirmationModel bookingConfirmationModel) {
        function1.invoke(bookingConfirmationModel.getDeeplink());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m83290j(Modifier modifier, BookingConfirmationModel bookingConfirmationModel, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83288h(modifier, bookingConfirmationModel, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m83291k(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m83292l(Modifier modifier, String str, String str2, String str3, String str4, String str5, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83287g(modifier, str, str2, str3, str4, str5, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m83293m(Modifier modifier, final String str, final String str2, final String str3, final String str4, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str5;
        String str6;
        String str7;
        String str8;
        Function0<Unit> function02;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(199288677);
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
            str5 = str;
        } else {
            str5 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str5) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            str6 = str2;
        } else {
            str6 = str2;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str6) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            str7 = str3;
        } else {
            str7 = str3;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str7) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            str8 = str4;
        } else {
            str8 = str4;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str8) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i14 & 196608) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
            }
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(199288677, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmationCard (BookingConfirmation.kt:112)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier4, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-480951957, true, new a(str5, str6, str7, str8, function02), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(C1998d1.m7352o(C1998d1.m7350m(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 7, null), "BookingConfirmationCard"), function0, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | ((i16 >> 9) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27957g.m83294n(modifier3, str, str2, str3, str4, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m83294n(Modifier modifier, String str, String str2, String str3, String str4, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83293m(modifier, str, str2, str3, str4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m83295o(Modifier modifier, final String str, final String str2, final String str3, final String str4, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str5;
        String str6;
        String str7;
        String str8;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1793393868);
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
            str5 = str;
        } else {
            str5 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str5) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            str6 = str2;
        } else {
            str6 = str2;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str6) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            str7 = str3;
        } else {
            str7 = str3;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str7) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            str8 = str4;
        } else {
            str8 = str4;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str8) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1793393868, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmationCardContent (BookingConfirmation.kt:146)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(modifier4, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            Modifier modifier5 = modifier4;
            C3297c0.m13978a(C77028m.m241498f(modifierM7348k, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new c(constraintLayoutScope, 0, pairM15574j.m122968b(), str7, str5, str6, str8, function0)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27957g.m83296p(modifier3, str, str2, str3, str4, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m83296p(Modifier modifier, String str, String str2, String str3, String str4, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83295o(modifier, str, str2, str3, str4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
