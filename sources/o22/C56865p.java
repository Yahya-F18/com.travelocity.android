package o22;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lo22/a;", "ancillaryDetailsFooterData", "Landroidx/compose/ui/Modifier;", "modifier", "", "selectedLeg", "", "b", "(Lo22/a;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o22.p */
/* loaded from: classes19.dex */
public final class C56865p {

    /* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o22.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f225288d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC56850a f225289e;

        /* renamed from: f */
        public final /* synthetic */ Integer f225290f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f225291g;

        /* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: o22.p$a$a, reason: collision with other inner class name */
        public static final class C90021a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C90021a f225292d = new C90021a();

            /* renamed from: a */
            public final void m177323a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m177323a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: o22.p$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final b f225293d = new b();

            /* renamed from: a */
            public final void m177324a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m177324a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: o22.p$a$c */
        public static final class c implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ JourneyFooterButton f225294d;

            public c(JourneyFooterButton journeyFooterButton) {
                this.f225294d = journeyFooterButton;
            }

            /* renamed from: a */
            public final void m177325a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibilityMessage = this.f225294d.getAccessibilityMessage();
                if (accessibilityMessage == null) {
                    accessibilityMessage = "";
                }
                C77035t.m241632d0(semantics, accessibilityMessage);
                C77035t.m241591A(semantics, this.f225294d.getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m177325a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: AncillaryDetailsFooterSelectionLoading.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o22.p$a$d */
        public static final class d implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ JourneyFooterButton f225295d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f225296e;

            public d(JourneyFooterButton journeyFooterButton, InterfaceC74590v interfaceC74590v) {
                this.f225295d = journeyFooterButton;
                this.f225296e = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m177326a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f225295d.getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f225296e;
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m177326a();
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: o22.p$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f225297d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f225297d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f225297d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o22.p$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f225298d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f225299e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f225300f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC56850a f225301g;

            /* renamed from: h */
            public final /* synthetic */ Integer f225302h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f225303i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC56850a abstractC56850a, Integer num, InterfaceC74590v interfaceC74590v) {
                super(2);
                this.f225299e = constraintLayoutScope;
                this.f225300f = function0;
                this.f225301g = abstractC56850a;
                this.f225302h = num;
                this.f225303i = interfaceC74590v;
                this.f225298d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.runtime.InterfaceC3048a r27, int r28) {
                /*
                    Method dump skipped, instructions count: 382
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: o22.C56865p.a.f.invoke(androidx.compose.runtime.a, int):void");
            }
        }

        public a(Modifier modifier, AbstractC56850a abstractC56850a, Integer num, InterfaceC74590v interfaceC74590v) {
            this.f225288d = modifier;
            this.f225289e = abstractC56850a;
            this.f225290f = num;
            this.f225291g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m177322a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-468991280, i14, -1, "com.eg.shareduicomponents.flights.ancillary.common.journeyfooter.AncillaryDetailsFooterSelectionLoading.<anonymous> (AncillaryDetailsFooterSelectionLoading.kt:35)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(this.f225288d, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null);
            AbstractC56850a abstractC56850a = this.f225289e;
            Integer num = this.f225290f;
            InterfaceC74590v interfaceC74590v = this.f225291g;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), abstractC56850a, num, interfaceC74590v)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m177322a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177320b(final o22.AbstractC56850a r22, androidx.compose.p019ui.Modifier r23, final java.lang.Integer r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o22.C56865p.m177320b(o22.a, androidx.compose.ui.Modifier, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m177321c(AbstractC56850a abstractC56850a, Modifier modifier, Integer num, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177320b(abstractC56850a, modifier, num, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
