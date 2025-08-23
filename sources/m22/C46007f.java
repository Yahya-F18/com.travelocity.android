package m22;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p714wr.EGDSStandardLinkFragment;
import q22.AbstractC61876n;
import q22.C61870h;
import q22.FlightsCategorizedListSection;
import qq1.C62915c0;
import qr1.C62959d;
import qr1.C62963h;

/* compiled from: FlightsCategorizedListSection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lq22/o;", "flightsCategorizedListSection", "Landroidx/compose/ui/Modifier;", "modifier", "", "k", "(Lq22/o;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lq22/n;", "flightCategorizedListItem", "e", "(Lq22/n;Landroidx/compose/runtime/a;I)V", "", "showWebView", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m22.f */
/* loaded from: classes19.dex */
public final class C46007f {

    /* compiled from: FlightsCategorizedListSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m22.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC61876n f184914d;

        /* renamed from: e */
        public final /* synthetic */ FlightsCategorizedListSection f184915e;

        /* renamed from: f */
        public final /* synthetic */ int f184916f;

        public a(AbstractC61876n abstractC61876n, FlightsCategorizedListSection flightsCategorizedListSection, int i14) {
            this.f184914d = abstractC61876n;
            this.f184915e = flightsCategorizedListSection;
            this.f184916f = i14;
        }

        /* renamed from: a */
        public final void m144904a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1420804812, i14, -1, "com.eg.shareduicomponents.flights.ancillary.common.FlightsCategorizedListSectionView.<anonymous>.<anonymous>.<anonymous> (FlightsCategorizedListSection.kt:52)");
            }
            AbstractC61876n abstractC61876n = this.f184914d;
            FlightsCategorizedListSection flightsCategorizedListSection = this.f184915e;
            int i15 = this.f184916f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-966609598);
            if (abstractC61876n != null) {
                C46007f.m144895e(abstractC61876n, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            AbstractC61876n abstractC61876n2 = (AbstractC61876n) CollectionsKt.m123365x0(flightsCategorizedListSection.m193054b(), i15);
            interfaceC3048a.mo12271u(-966596179);
            if (abstractC61876n2 != null) {
                C46007f.m144895e(abstractC61876n2, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144904a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m144895e(final AbstractC61876n abstractC61876n, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-164577874);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC61876n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-164577874, i15, -1, "com.eg.shareduicomponents.flights.ancillary.common.FlightCategorizedListItem (FlightsCategorizedListSection.kt:97)");
            }
            if (abstractC61876n.m193046c()) {
                interfaceC3048aMo12172C.mo12271u(550349073);
                Intrinsics.m123813h(abstractC61876n, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.ancillary.data.FlightCategorizedListItem.Text");
                C18465v0.m46469b(C46002a.m144889a(((AbstractC61876n.Text) abstractC61876n).getText(), C18516a.f60310a.m46908Gh(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, 0, null, 15, null), FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC61876n.m193045b()) {
                interfaceC3048aMo12172C.mo12271u(550760133);
                interfaceC3048aMo12172C.mo12271u(1264692591);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Intrinsics.m123813h(abstractC61876n, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.ancillary.data.FlightCategorizedListItem.Link");
                AbstractC61876n.Link link = (AbstractC61876n.Link) abstractC61876n;
                new EGDSStandardLinkFragment(link.getLinkFragment().getAction(), link.getLinkFragment().getStandardLinkIcon(), link.getLinkFragment().getIconPosition(), link.getLinkFragment().getSize(), link.getLinkFragment().getText(), "");
                EgdsStandardLink egdsStandardLinkM193031r = C61870h.m193031r(link.getLinkFragment());
                interfaceC3048aMo12172C.mo12271u(1264711011);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: m22.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C46007f.m144896f(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLinkM193031r, (Function0) objMo12199O2, null, 0.0f, null, interfaceC3048aMo12172C, 48, 28);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                boolean zM144899i = m144899i(interfaceC53449i1);
                String value = link.getLinkFragment().getAction().getActionFragment().getResource().getValue();
                interfaceC3048aMo12172C.mo12271u(1264716836);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: m22.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C46007f.m144897g(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20513v1.m59823i(zM144899i, value, (Function0) objMo12199O3, interfaceC3048aMo12172C, 384);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC61876n.m193044a()) {
                interfaceC3048aMo12172C.mo12271u(551632876);
                Intrinsics.m123813h(abstractC61876n, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.ancillary.data.FlightCategorizedListItem.FlightsAncillaryIcon");
                AbstractC61876n.FlightsAncillaryIcon flightsAncillaryIcon = (AbstractC61876n.FlightsAncillaryIcon) abstractC61876n;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C62963h.m195963d(C2043r1.m7587v(companion2, c18518c.m48223O4(interfaceC3048aMo12172C, i16)), C61870h.m193030q(flightsAncillaryIcon, flightsAncillaryIcon.getSize()), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(companion2, "FlightListItemIconText"), false, null, 3, null);
                String text = flightsAncillaryIcon.getText();
                if (text == null) {
                    text = "";
                }
                C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), modifierM6657c, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(552318069);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m22.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46007f.m144898h(abstractC61876n, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m144896f(InterfaceC53449i1 interfaceC53449i1) {
        m144900j(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m144897g(InterfaceC53449i1 interfaceC53449i1) {
        m144900j(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m144898h(AbstractC61876n abstractC61876n, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144895e(abstractC61876n, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m144899i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m144900j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144901k(@org.jetbrains.annotations.NotNull final q22.FlightsCategorizedListSection r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m22.C46007f.m144901k(q22.o, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m144902l(FlightsCategorizedListSection flightsCategorizedListSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144901k(flightsCategorizedListSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
