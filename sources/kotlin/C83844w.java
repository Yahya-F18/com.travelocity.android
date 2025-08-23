package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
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
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStylizedText;
import hq1.C32718a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CommunicationCenterMessagesQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qq1.C62919e0;
import re.CommunicationCenterBody;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import vb3.EnumC77613g;

/* compiled from: CommsCenterMessageCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a>\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lwb/j$b;", "messageCardData", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "", "onClick", "l", "(Lwb/j$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isMessageRead", "p", "(ZLwb/j$b;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "x", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "j", "(Landroidx/compose/ui/Modifier;Lwb/j$b;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Lwb/j$b;Landroidx/compose/runtime/a;I)V", "r", "(Lwb/j$b;ZLandroidx/compose/runtime/a;I)V", "t", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.w */
/* loaded from: classes18.dex */
public final class C83844w {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f345943d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f345943d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f345943d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.w$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f345944d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f345945e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f345946f;

        /* renamed from: g */
        public final /* synthetic */ boolean f345947g;

        /* renamed from: h */
        public final /* synthetic */ CommunicationCenterMessagesQuery.Card f345948h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, boolean z14, CommunicationCenterMessagesQuery.Card card) {
            super(2);
            this.f345945e = constraintLayoutScope;
            this.f345946f = function0;
            this.f345947g = z14;
            this.f345948h = card;
            this.f345944d = i14;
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
            int helpersHashCode = this.f345945e.getHelpersHashCode();
            this.f345945e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f345945e;
            interfaceC3048a.mo12271u(622422658);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(-1226846231);
            if (!this.f345947g) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-1226842194);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C83844w.m263991x(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1226833153);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = d.f345950d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C83844w.m263977j(constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O2), this.f345948h, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f345945e.getHelpersHashCode() != helpersHashCode) {
                this.f345946f.invoke();
            }
        }
    }

    /* compiled from: CommsCenterMessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f345949d;

        public c(C3662g c3662g) {
            this.f345949d = c3662g;
        }

        /* renamed from: a */
        public final void m263993a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f345949d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f345949d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m263993a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CommsCenterMessageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f345950d = new d();

        /* renamed from: a */
        public final void m263994a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m263994a(c3660f);
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m263977j(@NotNull final Modifier modifier, @NotNull final CommunicationCenterMessagesQuery.Card messageCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(messageCardData, "messageCardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(940014795);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(messageCardData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(940014795, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CardImage (CommsCenterMessageCard.kt:144)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(messageCardData.getImage().getImage().m120543g(), false, null, false, 14, null);
            EnumC62199a enumC62199aM96931e = C32718a.m96931e(messageCardData.getImage().getImage().m120540d(), null, 1, null);
            String strM120541e = messageCardData.getImage().getImage().m120541e();
            Modifier modifierM7565I = C2043r1.m7565I(C2043r1.m7561E(modifier, null, false, 3, null), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C1998d1.m7352o(modifierM7565I, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), strM120541e, new AbstractC62205g.SizeValue(c18518c.m48460s4(interfaceC3048aMo12172C, i16), c18518c.m48460s4(interfaceC3048aMo12172C, i16), null), enumC62199aM96931e, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1769472, 0, 8064);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263978k(modifier, messageCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m263978k(Modifier modifier, CommunicationCenterMessagesQuery.Card card, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263977j(modifier, card, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263979l(@org.jetbrains.annotations.NotNull final p699wb.CommunicationCenterMessagesQuery.Card r27, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83844w.m263979l(wb.j$b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m263980m(Function1 function1, CommunicationCenterMessagesQuery.Card card) {
        if (function1 != null) {
            function1.invoke(card.getCardId());
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m263981n(boolean z14, String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        if (!z14) {
            str = str2;
        }
        C77035t.m241664t0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m263982o(CommunicationCenterMessagesQuery.Card card, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m263979l(card, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m263983p(final boolean z14, @NotNull final CommunicationCenterMessagesQuery.Card messageCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messageCardData, "messageCardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(434615054);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(messageCardData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(434615054, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.DotAndImage (CommsCenterMessageCard.kt:90)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null), null, false, 3, null);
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
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM7561E, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 6, pairM15574j.m122968b(), z14, messageCardData)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263984q(z14, messageCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m263984q(boolean z14, CommunicationCenterMessagesQuery.Card card, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263983p(z14, card, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m263985r(@NotNull final CommunicationCenterMessagesQuery.Card messageCardData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(messageCardData, "messageCardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1312675670);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(messageCardData) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1312675670, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.MessageBody (CommsCenterMessageCard.kt:186)");
            }
            List<CommunicationCenterBody.Body> listM201075a = messageCardData.getCommunicationCenterBody().m201075a();
            if (listM201075a != null) {
                for (CommunicationCenterBody.Body body : listM201075a) {
                    interfaceC3048aMo12172C.mo12271u(-2065626550);
                    EgdsStylizedText egdsStylizedText = body.getEgdsStylizedText();
                    if (z14) {
                        egdsStylizedText = EgdsStylizedText.m87431b(egdsStylizedText, null, null, tn3.f201666i, null, 11, null);
                    }
                    C62919e0.m195855b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), egdsStylizedText, C33529t.INSTANCE.m99604b(), 2, 0, interfaceC3048aMo12172C, 3456, 16);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263986s(messageCardData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m263986s(CommunicationCenterMessagesQuery.Card card, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263985r(card, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m263987t(@NotNull final CommunicationCenterMessagesQuery.Card messageCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messageCardData, "messageCardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-717992854);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(messageCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-717992854, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.MessageTitle (CommsCenterMessageCard.kt:206)");
            }
            CommunicationCenterMessagesQuery.Title title = messageCardData.getTitle();
            EgdsStylizedText egdsStylizedText = title != null ? title.getEgdsStylizedText() : null;
            if (egdsStylizedText != null) {
                C62919e0.m195855b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), egdsStylizedText, C33529t.INSTANCE.m99604b(), 3, 0, interfaceC3048aMo12172C, 3456, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263988u(messageCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m263988u(CommunicationCenterMessagesQuery.Card card, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263987t(card, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m263989v(@NotNull final CommunicationCenterMessagesQuery.Card messageCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messageCardData, "messageCardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1611237023);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(messageCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1611237023, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.TimingDetails (CommsCenterMessageCard.kt:169)");
            }
            CommunicationCenterMessagesQuery.TimeStamp timeStamp = messageCardData.getTimeStamp();
            EgdsStylizedText egdsStylizedText = timeStamp != null ? timeStamp.getEgdsStylizedText() : null;
            if (egdsStylizedText != null) {
                C62919e0.m195855b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48111A4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263990w(messageCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m263990w(CommunicationCenterMessagesQuery.Card card, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263989v(card, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m263991x(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-16443932);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-16443932, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.UnreadDot (CommsCenterMessageCard.kt:125)");
            }
            C7810a.m32195a(new AbstractC77610d.Notification(new AbstractC77612f.c(EnumC77613g.f316531d), AbstractC77607a.b.f316455a), C1998d1.m7352o(modifier, C18518c.f60317a.m48163H0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), null, null, null, interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83844w.m263992y(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m263992y(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263991x(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
