package z32;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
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
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mp.FlightsBagEGDSStandardMessagingCardFragment;
import p607t1.C71326e;
import qr1.C62963h;
import re.IconFragment;
import s72.C68031g;
import s72.C68032h;

/* compiled from: BagAvailabilityInfoCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lmp/u0;", "infoCardData", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmp/u0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z32.c */
/* loaded from: classes19.dex */
public final class C86718c {

    /* compiled from: BagAvailabilityInfoCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z32.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsBagEGDSStandardMessagingCardFragment f357859d;

        public a(FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment) {
            this.f357859d = flightsBagEGDSStandardMessagingCardFragment;
        }

        /* renamed from: a */
        public final void m272209a(InterfaceC3048a interfaceC3048a, int i14) {
            IconFragment iconFragment;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1566183819, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagAvailabilityInfoCard.<anonymous> (BagAvailabilityInfoCard.kt:44)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment = this.f357859d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            FlightsBagEGDSStandardMessagingCardFragment.Graphic graphic = flightsBagEGDSStandardMessagingCardFragment.getGraphic();
            String token = (graphic == null || (iconFragment = graphic.getIconFragment()) == null) ? null : iconFragment.getToken();
            interfaceC3048a.mo12271u(-361705501);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-361703579);
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0), C68031g.m213507b(flightsBagEGDSStandardMessagingCardFragment.getGraphic().getIconFragment().getSize()), C3519q2.m15206a(companion, "Bag Availability Icon"), null, C68032h.m213511b(flightsBagEGDSStandardMessagingCardFragment.getGraphic().getIconFragment().getTheme()), interfaceC3048a, 384, 8);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(flightsBagEGDSStandardMessagingCardFragment.getMessage(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "Message Card Text"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272209a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272206c(final mp.FlightsBagEGDSStandardMessagingCardFragment r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86718c.m272206c(mp.u0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m272207d(FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272206c(flightsBagEGDSStandardMessagingCardFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m272208e(FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272206c(flightsBagEGDSStandardMessagingCardFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
