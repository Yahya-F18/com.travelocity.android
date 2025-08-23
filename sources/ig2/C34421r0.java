package ig2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import sy.HighlightedAttribute;
import sy.HighlightedAttributesSection;
import tz2.InterfaceC74590v;

/* compiled from: HighlightedAttributesSection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u000e\u0010\u0011\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "roomId", "Lsy/l3;", "highlightedAttributesSection", "", "maxItemsPerRow", "Landroidx/compose/ui/Modifier;", "modifier", "", "fillRowToMaxItemsInRow", "", "k", "(Ljava/lang/String;Lsy/l3;ILandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lsy/i3;", "attributeData", "i", "(Lsy/i3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.r0 */
/* loaded from: classes19.dex */
public final class C34421r0 {

    /* compiled from: HighlightedAttributesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.r0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f130863d;

        /* renamed from: e */
        public final /* synthetic */ List<HighlightedAttributesSection.Attribute> f130864e;

        /* renamed from: f */
        public final /* synthetic */ boolean f130865f;

        /* compiled from: HighlightedAttributesSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ig2.r0$a$a, reason: collision with other inner class name */
        public static final class C89800a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<HighlightedAttributesSection.Attribute> f130866d;

            /* renamed from: e */
            public final /* synthetic */ boolean f130867e;

            /* renamed from: f */
            public final /* synthetic */ int f130868f;

            public C89800a(List<HighlightedAttributesSection.Attribute> list, boolean z14, int i14) {
                this.f130866d = list;
                this.f130867e = z14;
                this.f130868f = i14;
            }

            /* renamed from: a */
            public final void m102345a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(56712693, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.HighlightedAttributesSection.<anonymous>.<anonymous>.<anonymous> (HighlightedAttributesSection.kt:108)");
                }
                interfaceC3048a.mo12271u(-1889623120);
                Iterator<T> it = this.f130866d.iterator();
                while (it.hasNext()) {
                    InterfaceC2022k0 interfaceC2022k0 = FlowRow;
                    C34421r0.m102330i(((HighlightedAttributesSection.Attribute) it.next()).getHighlightedAttribute(), C3519q2.m15206a(InterfaceC2035o1.m7538e(interfaceC2022k0, Modifier.INSTANCE, 1.0f, false, 2, null), "HighlightedAttributesSectionItemContainer"), interfaceC3048a, 0, 0);
                    FlowRow = interfaceC2022k0;
                }
                InterfaceC2022k0 interfaceC2022k02 = FlowRow;
                interfaceC3048a.mo12262r();
                if (this.f130867e) {
                    int size = this.f130868f - (this.f130866d.size() % this.f130868f);
                    for (int i15 = 0; i15 < size; i15++) {
                        Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2022k02, Modifier.INSTANCE, 1.0f, false, 2, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7538e);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        interfaceC3048a.mo12244l();
                    }
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
                m102345a(interfaceC2022k0, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(int i14, List<HighlightedAttributesSection.Attribute> list, boolean z14) {
            this.f130863d = i14;
            this.f130864e = list;
            this.f130865f = z14;
        }

        /* renamed from: a */
        public final void m102344a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-835672112, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.HighlightedAttributesSection.<anonymous>.<anonymous> (HighlightedAttributesSection.kt:102)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15));
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48144E5(interfaceC3048a, i15));
            C2008g.f fVarM7434o2 = c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i15));
            int i16 = this.f130863d;
            C1997d0.m7318a(modifierM7349l, fVarM7434o, fVarM7434o2, i16, 0, null, C76975c.m241308e(56712693, true, new C89800a(this.f130864e, this.f130865f, i16), interfaceC3048a, 54), interfaceC3048a, 1572864, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m102344a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102330i(@org.jetbrains.annotations.NotNull final sy.HighlightedAttribute r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34421r0.m102330i(sy.i3, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m102331j(HighlightedAttribute highlightedAttribute, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102330i(highlightedAttribute, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102332k(@org.jetbrains.annotations.NotNull final java.lang.String r32, final sy.HighlightedAttributesSection r33, final int r34, androidx.compose.p019ui.Modifier r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34421r0.m102332k(java.lang.String, sy.l3, int, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m102333l(String str, HighlightedAttributesSection highlightedAttributesSection, int i14, Modifier modifier, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102332k(str, highlightedAttributesSection, i14, modifier, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m102334m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m102340s(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m102342u(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m102335n(InterfaceC74590v interfaceC74590v, HighlightedAttributesSection highlightedAttributesSection) {
        HighlightedAttributesSection.ImpressionAnalytics impressionAnalytics = highlightedAttributesSection.getImpressionAnalytics();
        C68042r.m213549l(interfaceC74590v, impressionAnalytics != null ? impressionAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Modifier m102336o(float f14, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2043r1.m7572g(conditional, f14);
    }

    /* renamed from: p */
    public static final Unit m102337p(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241666u0(semantics, "HighlightedAttributesSectionContainer");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final CharSequence m102338q(HighlightedAttributesSection.Attribute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHighlightedAttribute().getText();
    }

    /* renamed from: r */
    public static final int m102339r(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: s */
    public static final void m102340s(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: t */
    public static final int m102341t(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: u */
    public static final void m102342u(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public static final Unit m102343v(String str, HighlightedAttributesSection highlightedAttributesSection, int i14, Modifier modifier, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102332k(str, highlightedAttributesSection, i14, modifier, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
