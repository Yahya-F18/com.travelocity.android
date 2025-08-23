package qu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66040k;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import qu2.C63195q;
import r70.TripsUICancellationPolicyContent;
import r70.TripsUITimelineContent;
import r70.TripsUITimelineDates;
import r70.TripsUITimelineInfo;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;

/* compiled from: TripsCancellationPolicyDetailComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lr70/l;", "tripsUICancellationPolicyContent", "", "i", "(Landroidx/compose/ui/Modifier;Lr70/l;Landroidx/compose/runtime/a;I)V", "", "Lr70/l$c;", "timelineContent", "g", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "firstMessageSection", "lastMessageSection", "messageSection", "", "contentDescriptionValue", "e", "(ZZLr70/l$c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu2.q */
/* loaded from: classes2.dex */
public final class C63195q {

    /* compiled from: TripsCancellationPolicyDetailComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f252032d;

        /* renamed from: e */
        public final /* synthetic */ String f252033e;

        /* renamed from: f */
        public final /* synthetic */ TripsUICancellationPolicyContent.TimelineContent f252034f;

        public a(float f14, String str, TripsUICancellationPolicyContent.TimelineContent timelineContent) {
            this.f252032d = f14;
            this.f252033e = str;
            this.f252034f = timelineContent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m196561h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, 3.0f);
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m196562g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            String title;
            TripsUITimelineInfo tripsUITimelineInfo;
            TripsUITimelineInfo tripsUITimelineInfo2;
            TripsUITimelineDates tripsUITimelineDates;
            TripsUITimelineDates tripsUITimelineDates2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2016806785, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.MessageSectionCardContent.<anonymous> (TripsCancellationPolicyDetailComponent.kt:102)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            List<String> listM198480a = null;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            float f14 = this.f252032d;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, f14, 0.0f, f14, 5, null);
            interfaceC3048a.mo12271u(1515316904);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f252033e);
            final String str = this.f252033e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qu2.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63195q.a.m196561h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
            TripsUICancellationPolicyContent.TimelineContent timelineContent = this.f252034f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUITimelineContent.TimelineDates timelineDates = timelineContent.getTripsUITimelineContent().getTimelineDates();
            String tripTime = (timelineDates == null || (tripsUITimelineDates2 = timelineDates.getTripsUITimelineDates()) == null) ? null : tripsUITimelineDates2.getTripTime();
            interfaceC3048a.mo12271u(-1753104916);
            if (tripTime != null) {
                C18465v0.m46468a(tripTime, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            TripsUITimelineContent.TimelineDates timelineDates2 = timelineContent.getTripsUITimelineContent().getTimelineDates();
            String tripDate = (timelineDates2 == null || (tripsUITimelineDates = timelineDates2.getTripsUITimelineDates()) == null) ? null : tripsUITimelineDates.getTripDate();
            interfaceC3048a.mo12271u(-1753092372);
            if (tripDate == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                C18465v0.m46468a(tripDate, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a2, i15), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            TripsUITimelineContent.TimelineInfo timelineInfo = timelineContent.getTripsUITimelineContent().getTimelineInfo();
            if (timelineInfo == null || (tripsUITimelineInfo2 = timelineInfo.getTripsUITimelineInfo()) == null || (title = tripsUITimelineInfo2.getTitle()) == null) {
                title = "";
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            C18465v0.m46468a(title, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a2, i15), 7, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.d.f208128f << 3, 56);
            TripsUITimelineContent.TimelineInfo timelineInfo2 = timelineContent.getTripsUITimelineContent().getTimelineInfo();
            if (timelineInfo2 != null && (tripsUITimelineInfo = timelineInfo2.getTripsUITimelineInfo()) != null) {
                listM198480a = tripsUITimelineInfo.m198480a();
            }
            interfaceC3048a3.mo12271u(-1753060965);
            if (listM198480a != null) {
                for (String str2 : listM198480a) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    C18465v0.m46468a(str2, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 60);
                    interfaceC3048a3 = interfaceC3048a;
                }
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196562g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsCancellationPolicyDetailComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu2.q$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f252035d;

        /* renamed from: e */
        public final /* synthetic */ List<TripsUICancellationPolicyContent.TimelineContent> f252036e;

        /* renamed from: f */
        public final /* synthetic */ TripsUICancellationPolicyContent.TimelineContent f252037f;

        public b(int i14, List<TripsUICancellationPolicyContent.TimelineContent> list, TripsUICancellationPolicyContent.TimelineContent timelineContent) {
            this.f252035d = i14;
            this.f252036e = list;
            this.f252037f = timelineContent;
        }

        /* renamed from: a */
        public final void m196563a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(897282051, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TimelineContent.<anonymous>.<anonymous>.<anonymous> (TripsCancellationPolicyDetailComponent.kt:77)");
            }
            int i15 = this.f252035d;
            C63195q.m196552e(i15 == 0, i15 == C41063f.m123529p(this.f252036e), this.f252037f, "", interfaceC3048a, 3072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m196563a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m196552e(final boolean z14, final boolean z15, final TripsUICancellationPolicyContent.TimelineContent timelineContent, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48144E5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(773280829);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(timelineContent) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(773280829, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.MessageSectionCardContent (TripsCancellationPolicyDetailComponent.kt:98)");
            }
            if (z14 || z15) {
                interfaceC3048aMo12172C.mo12271u(1615664858);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1615665690);
                fM48144E5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-2016806785, true, new a(fM48144E5, str, timelineContent), interfaceC3048aMo12172C, 54), 2, null), null, interfaceC3048aMo12172C, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63195q.m196553f(z14, z15, timelineContent, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m196553f(boolean z14, boolean z15, TripsUICancellationPolicyContent.TimelineContent timelineContent, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196552e(z14, z15, timelineContent, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m196554g(final List<TripsUICancellationPolicyContent.TimelineContent> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        List<TripsUICancellationPolicyContent.TimelineContent> list2 = list;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1606694951);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1606694951, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TimelineContent (TripsCancellationPolicyDetailComponent.kt:64)");
            }
            Iterator it4 = list2.iterator();
            int i16 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                TripsUICancellationPolicyContent.TimelineContent timelineContent = (TripsUICancellationPolicyContent.TimelineContent) next;
                TripsUITimelineContent tripsUITimelineContent = timelineContent != null ? timelineContent.getTripsUITimelineContent() : null;
                interfaceC3048aMo12172C.mo12271u(-900124018);
                if (tripsUITimelineContent == null) {
                    it = it4;
                } else {
                    EnumC68178c enumC68178c = EnumC68178c.f272727d;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion, i16 == 0 ? "Cancellation Policy Timeline Messages" : "");
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(897282051, true, new b(i16, list2, timelineContent), interfaceC3048aMo12172C, 54);
                    int i18 = i16;
                    it = it4;
                    C18436j.m46020j(false, modifierM15206a, null, null, enumC68178c, false, false, false, null, null, interfaceC76973aM241308e, interfaceC3048aMo12172C, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
                    interfaceC3048aMo12172C.mo12271u(-867298235);
                    if (i18 != C41063f.m123529p(list)) {
                        C18452r.m46347a(companion, interfaceC3048aMo12172C, 6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                list2 = list;
                it4 = it;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63195q.m196555h(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m196555h(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196554g(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m196556i(@NotNull final Modifier modifier, @NotNull final TripsUICancellationPolicyContent tripsUICancellationPolicyContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tripsUICancellationPolicyContent, "tripsUICancellationPolicyContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(766639727);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUICancellationPolicyContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(766639727, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TripsCancellationPolicyDetailComponent (TripsCancellationPolicyDetailComponent.kt:34)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(modifier, 0.0f, 1, null), "TripsCancellationPolicyDetailComponent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-168135840);
            final String primary = tripsUICancellationPolicyContent.getPrimary();
            EgdsHeading egdsHeading = new EgdsHeading(primary, um0.f202304k);
            EnumC39133a enumC39133a = EnumC39133a.f151749g;
            interfaceC3048aMo12172C.mo12271u(2075792085);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(primary);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qu2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63195q.m196557j(primary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "TripsCancellationPolicyHeading"), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
            interfaceC3048aMo12172C.mo12262r();
            C63164a0.m196515i(tripsUICancellationPolicyContent.getStepIndicator().getTripsUIStepIndicator(), interfaceC3048aMo12172C, 0);
            m196554g(tripsUICancellationPolicyContent.m198469d(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63195q.m196558k(modifier, tripsUICancellationPolicyContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m196557j(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(str, str));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m196558k(Modifier modifier, TripsUICancellationPolicyContent tripsUICancellationPolicyContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196556i(modifier, tripsUICancellationPolicyContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
