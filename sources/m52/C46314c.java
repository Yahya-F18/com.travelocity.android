package m52;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import e52.C24064h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p415lq.FlightsJourneyDetailsInformation;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsJourneyDetailsInformation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Llq/f9;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "selectedTabIndex", "Le52/h;", "actionHandler", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq/f9;Landroidx/compose/ui/Modifier;ILe52/h;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m52.c */
/* loaded from: classes19.dex */
public final class C46314c {

    /* compiled from: FlightsJourneyDetailsInformation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m52.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsJourneyDetailsInformation f185691d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f185692e;

        public a(FlightsJourneyDetailsInformation flightsJourneyDetailsInformation, C24064h c24064h) {
            this.f185691d = flightsJourneyDetailsInformation;
            this.f185692e = c24064h;
        }

        /* renamed from: a */
        public final void m145951a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1362480860, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsJourneyDetails.FlightsJourneyDetailsInformation.<anonymous> (FlightsJourneyDetailsInformation.kt:43)");
            }
            FlightsJourneyDetailsInformation flightsJourneyDetailsInformation = this.f185691d;
            C24064h c24064h = this.f185692e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1495835868);
            List<FlightsJourneyDetailsInformation.ExpandoContent> listM140671b = flightsJourneyDetailsInformation.m140671b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140671b, 10));
            Iterator<T> it = listM140671b.iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C46317f.m145954c(((FlightsJourneyDetailsInformation.ExpandoContent) it.next()).getFlightsJourneyDetailsSection(), c24064h, C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null), "FlightsJourneyDetailsSectionExpandoContent"), interfaceC3048a2, 0, 0);
                arrayList.add(Unit.f159932a);
                interfaceC3048a = interfaceC3048a2;
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m145951a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m145946c(@org.jetbrains.annotations.NotNull final p415lq.FlightsJourneyDetailsInformation r18, androidx.compose.p019ui.Modifier r19, int r20, e52.C24064h r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m52.C46314c.m145946c(lq.f9, androidx.compose.ui.Modifier, int, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m145947d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m145948e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public static final Unit m145949f(InterfaceC74590v interfaceC74590v, FlightsJourneyDetailsInformation flightsJourneyDetailsInformation, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (z14) {
            FlightsJourneyDetailsInformation.ExpandAnalytics expandAnalytics = flightsJourneyDetailsInformation.getExpando().getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        } else {
            FlightsJourneyDetailsInformation.CollapseAnalytics collapseAnalytics = flightsJourneyDetailsInformation.getExpando().getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        }
        m145948e(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m145950g(FlightsJourneyDetailsInformation flightsJourneyDetailsInformation, Modifier modifier, int i14, C24064h c24064h, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m145946c(flightsJourneyDetailsInformation, modifier, i14, c24064h, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
