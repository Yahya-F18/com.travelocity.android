package y42;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.C43117k1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p275h1.AbstractC31158c;
import p415lq.FlightsPlacard;
import p603sq.FlightsOneClickFareUpgradeLoadedQuery;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import p607t1.C71326e;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qr1.C62963h;
import uz2.AbstractC76863d;

/* compiled from: SplitTicketsMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u0010²\u0006\u0014\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Llq/pc;", "content", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(Llq/pc;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ll62/k1;", "viewModel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ll62/k1;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lsq/b$b;", "loadingDataState", "Lsq/a$b;", "loadedState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y42.c */
/* loaded from: classes19.dex */
public final class C84832c {

    /* compiled from: SplitTicketsMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y42.c$a */
    public static final class a implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f349367d;

        /* renamed from: e */
        public final /* synthetic */ FlightsPlacard f349368e;

        public a(Modifier modifier, FlightsPlacard flightsPlacard) {
            this.f349367d = modifier;
            this.f349368e = flightsPlacard;
        }

        /* renamed from: a */
        public final void m266980a(String heading, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            FlightsPlacard.Icon icon;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(heading, "heading");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a2.mo12268t(heading) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1236291109, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.SplitTicketsMessagingCard.<anonymous> (SplitTicketsMessagingCard.kt:49)");
            }
            Modifier modifier = this.f349367d;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a2, i16), 7, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            FlightsPlacard flightsPlacard = this.f349368e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard = flightsPlacard.getOnFlightsIconPlacard();
            String id4 = (onFlightsIconPlacard == null || (icon = onFlightsIconPlacard.getIcon()) == null) ? null : icon.getId();
            interfaceC3048a2.mo12271u(227905787);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048a2, 48, 0) : null;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(227907962);
            if (numM195972m != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048a2, 0);
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                EnumC59869c enumC59869c = EnumC59869c.f237993d;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18470y.m46501b(abstractC31158cM223049c, enumC59867a, C3519q2.m15206a(companion2, "FlightsIconPlacard"), null, enumC59869c, interfaceC3048a, 25008, 8);
                interfaceC3048a2 = interfaceC3048a;
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48112A5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m266980a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e3  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m266974c(final androidx.compose.p019ui.Modifier r11, final l62.C43117k1 r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.C84832c.m266974c(androidx.compose.ui.Modifier, l62.k1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data> m266975d(InterfaceC53426d3<? extends AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data> m266976e(InterfaceC53426d3<? extends AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final Unit m266977f(Modifier modifier, C43117k1 c43117k1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m266974c(modifier, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m266978g(@org.jetbrains.annotations.NotNull final p415lq.FlightsPlacard r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.C84832c.m266978g(lq.pc, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m266979h(FlightsPlacard flightsPlacard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m266978g(flightsPlacard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
