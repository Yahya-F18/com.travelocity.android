package ds1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.C9133b;
import es1.C25596h;
import gs1.ConversationTopBarDto;
import kotlin.C33721b0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p659v1.InterfaceC77038w;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;

/* compiled from: AppShellMessagesScreen.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ak\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001au\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u001a\u0010\u0016\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lur1/d;", "clickProvider", "Lur1/e;", "communicationCenterAppContext", "Lsz2/a;", "pushNotificationPermissionHelper", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "Lkotlin/Function1;", "Lgs1/a;", "", "onConversationClick", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier;", "portraitDetailContent", PhoneLaunchActivity.TAG, "(Lur1/d;Lur1/e;Lsz2/a;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Li7/b0;", "navController", "k", "(Lur1/d;Lur1/e;Lsz2/a;Lma/w0;Lkotlin/jvm/functions/Function1;Li7/b0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "detailContent", "i", "(Lur1/d;Lur1/e;Lsz2/a;Lma/w0;Lkotlin/jvm/functions/Function4;Li7/b0;Landroidx/compose/runtime/a;II)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ds1.f */
/* loaded from: classes18.dex */
public final class C23070f {

    /* compiled from: AppShellMessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$a */
    public static final class a implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f80036d;

        public a(C3662g c3662g) {
            this.f80036d = c3662g;
        }

        /* renamed from: a */
        public final void m67589a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f80036d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15655v(companion.m15785a());
            constrainAs.m15652s(companion.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m67589a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AppShellMessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$b */
    public static final class b implements Function1<ConversationTopBarDto, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ConversationTopBarDto> f80037d;

        public b(InterfaceC53449i1<ConversationTopBarDto> interfaceC53449i1) {
            this.f80037d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m67590a(ConversationTopBarDto it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f80037d.setValue(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConversationTopBarDto conversationTopBarDto) {
            m67590a(conversationTopBarDto);
            return Unit.f159932a;
        }
    }

    /* compiled from: AppShellMessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$c */
    public static final class c implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f80038d;

        public c(C33721b0 c33721b0) {
            this.f80038d = c33721b0;
        }

        /* renamed from: a */
        public final void m67591a() {
            this.f80038d.m100281d0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m67591a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AppShellMessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3668j.VerticalAnchor f80039d;

        public d(AbstractC3668j.VerticalAnchor verticalAnchor) {
            this.f80039d = verticalAnchor;
        }

        /* renamed from: a */
        public final void m67592a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f80039d, 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m67592a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AppShellMessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f80040d;

        public e(C3662g c3662g) {
            this.f80040d = c3662g;
        }

        /* renamed from: a */
        public final void m67593a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f80040d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15655v(companion.m15785a());
            constrainAs.m15652s(companion.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m67593a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ds1.f$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f80041d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3673l0 c3673l0) {
            super(1);
            this.f80041d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f80041d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ds1.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f80042d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f80043e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f80044f;

        /* renamed from: g */
        public final /* synthetic */ C76257d f80045g;

        /* renamed from: h */
        public final /* synthetic */ CommunicationCenterAppContext f80046h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC71247a f80047i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0 f80048j;

        /* renamed from: k */
        public final /* synthetic */ C33721b0 f80049k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1 f80050l;

        /* renamed from: m */
        public final /* synthetic */ Function4 f80051m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, C33721b0 c33721b0, InterfaceC53449i1 interfaceC53449i1, Function4 function4) {
            super(2);
            this.f80043e = constraintLayoutScope;
            this.f80044f = function0;
            this.f80045g = c76257d;
            this.f80046h = communicationCenterAppContext;
            this.f80047i = interfaceC71247a;
            this.f80048j = abstractC46506w0;
            this.f80049k = c33721b0;
            this.f80050l = interfaceC53449i1;
            this.f80051m = function4;
            this.f80042d = i14;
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
            int helpersHashCode = this.f80043e.getHelpersHashCode();
            this.f80043e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f80043e;
            interfaceC3048a.mo12271u(-54669692);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            AbstractC3668j.VerticalAnchor verticalAnchorM15675d = constraintLayoutScope.m15675d(0.33f);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "AppShellMessagesList");
            interfaceC3048a.mo12271u(1660811802);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O);
            C76257d c76257d = this.f80045g;
            CommunicationCenterAppContext communicationCenterAppContext = this.f80046h;
            InterfaceC71247a interfaceC71247a = this.f80047i;
            AbstractC46506w0 abstractC46506w0 = this.f80048j;
            interfaceC3048a.mo12271u(1660832099);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new b(this.f80050l);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1660835235);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f80049k);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new c(this.f80049k);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C9133b.m35956B(modifierM15580o, c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function1, (Function0) objMo12199O3, interfaceC3048a, 196608, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7557A(C1882e.m6778d(companion, C18516a.f60310a.m47024L3(interfaceC3048a, C18516a.f60311b), null, 2, null), C18518c.f60317a.m48107A0(interfaceC3048a, C18518c.f60318b)), "AppShellVerticalDivider");
            interfaceC3048a.mo12271u(1660847824);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(verticalAnchorM15675d);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new d(verticalAnchorM15675d);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            BoxKt.m7200a(constraintLayoutScope.m15580o(modifierM15206a2, c3662gM15585c, (Function1) objMo12199O4), interfaceC3048a, 0);
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "AppShellConversationDetail");
            interfaceC3048a.mo12271u(1660862806);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new e(c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C25596h.m76114j(constraintLayoutScope.m15580o(modifierM15206a3, c3662gM15584b, (Function1) objMo12199O5), this.f80049k, (ConversationTopBarDto) this.f80050l.getValue(), this.f80051m, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (this.f80043e.getHelpersHashCode() != helpersHashCode) {
                this.f80044f.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a2  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67581f(@org.jetbrains.annotations.NotNull final ur1.C76257d r12, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r13, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r14, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r16, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.C23070f.m67581f(ur1.d, ur1.e, sz2.a, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m67582g(C33721b0 c33721b0) {
        c33721b0.m100281d0();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m67583h(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, Function1 function1, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67581f(c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function1, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0179  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67584i(@org.jetbrains.annotations.NotNull final ur1.C76257d r26, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r27, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r28, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.C33721b0 r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.C23070f.m67584i(ur1.d, ur1.e, sz2.a, ma.w0, kotlin.jvm.functions.Function4, i7.b0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m67585j(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, Function4 function4, C33721b0 c33721b0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67584i(c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function4, c33721b0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0103  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67586k(final ur1.C76257d r15, final ur1.CommunicationCenterAppContext r16, final sz2.InterfaceC71247a r17, final ma.AbstractC46506w0<md0.OptionalContextInput> r18, final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r19, kotlin.C33721b0 r20, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.C23070f.m67586k(ur1.d, ur1.e, sz2.a, ma.w0, kotlin.jvm.functions.Function1, i7.b0, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m67587l(C33721b0 c33721b0) {
        c33721b0.m100281d0();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m67588m(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, Function1 function1, C33721b0 c33721b0, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67586k(c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function1, c33721b0, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
