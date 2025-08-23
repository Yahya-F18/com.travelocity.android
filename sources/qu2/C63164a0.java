package qu2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.am4;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import r70.TripsUIStepIndicator;
import r70.TripsUITimelineStep;
import r70.TripsUITimelineStepTrack;
import sf3.C68656b;
import sf3.C68659e;
import sf3.C68661g;
import sf3.CircleParameters;
import sf3.LineParameters;
import sf3.StrokeParameters;

/* compiled from: TripsCancellationPolicyStepIndicator.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lr70/d0;", "stepIndicator", "", "i", "(Lr70/d0;Landroidx/compose/runtime/a;I)V", "Lr70/d0$a;", "stepper", "", "isLastIndex", "g", "(Lr70/d0$a;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lr70/o0;", "tripsUITimelineStep", "isLastNode", "e", "(Landroidx/compose/ui/Modifier;Lr70/o0;ZLandroidx/compose/runtime/a;I)V", "Lmd0/am4;", "state", "Lsf3/f;", "o", "(Lmd0/am4;Landroidx/compose/runtime/a;I)Lsf3/f;", "Lsf3/a;", "m", "(Lmd0/am4;Landroidx/compose/runtime/a;I)Lsf3/a;", "n", "(Landroidx/compose/runtime/a;I)Lsf3/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu2.a0 */
/* loaded from: classes2.dex */
public final class C63164a0 {

    /* compiled from: TripsCancellationPolicyStepIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu2.a0$a */
    public static final class a implements Function4<InterfaceC2021k, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIStepIndicator.TimelineStep f251942d;

        /* renamed from: e */
        public final /* synthetic */ boolean f251943e;

        public a(TripsUIStepIndicator.TimelineStep timelineStep, boolean z14) {
            this.f251942d = timelineStep;
            this.f251943e = z14;
        }

        /* renamed from: a */
        public final void m196522a(InterfaceC2021k EGDSTeamTimelineNode, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSTeamTimelineNode, "$this$EGDSTeamTimelineNode");
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(221655900, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TimelineNode.<anonymous> (TripsCancellationPolicyStepIndicator.kt:98)");
            }
            C63164a0.m196511e(modifier, this.f251942d.getTripsUITimelineStep(), this.f251943e, interfaceC3048a, (i14 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m196522a(interfaceC2021k, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsCancellationPolicyStepIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu2.a0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f251944a;

        static {
            int[] iArr = new int[am4.values().length];
            try {
                iArr[am4.f187944g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[am4.f187945h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[am4.f187946i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[am4.f187947j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f251944a = iArr;
        }
    }

    /* renamed from: e */
    public static final void m196511e(final Modifier modifier, final TripsUITimelineStep tripsUITimelineStep, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUITimelineStepTrack tripsUITimelineStepTrack;
        TripsUITimelineStepTrack.Text text;
        EgdsPlainText egdsPlainText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-344785507);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUITimelineStep) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-344785507, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.NodeText (TripsCancellationPolicyStepIndicator.kt:111)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            String text2 = tripsUITimelineStep.getText();
            interfaceC3048aMo12172C.mo12271u(696589074);
            if (text2 != null) {
                C18465v0.m46468a(text2, new AbstractC52073a.c(null, EnumC52075c.f208143n, 0, null, 13, null), Modifier.INSTANCE, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            TripsUITimelineStep.Track track = tripsUITimelineStep.getTrack();
            String text3 = (track == null || (tripsUITimelineStepTrack = track.getTripsUITimelineStepTrack()) == null || (text = tripsUITimelineStepTrack.getText()) == null || (egdsPlainText = text.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
            interfaceC3048aMo12172C.mo12271u(696600465);
            if (text3 != null) {
                C18465v0.m46468a(text3, new AbstractC52073a.c(null, EnumC52075c.f208142m, 0, null, 13, null), companion2, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(696607081);
            if (!z14) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63164a0.m196512f(modifier, tripsUITimelineStep, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m196512f(Modifier modifier, TripsUITimelineStep tripsUITimelineStep, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196511e(modifier, tripsUITimelineStep, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m196513g(final TripsUIStepIndicator.TimelineStep timelineStep, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1657920834);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(timelineStep) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1657920834, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TimelineNode (TripsCancellationPolicyStepIndicator.kt:81)");
            }
            am4 state = timelineStep.getTripsUITimelineStep().getState();
            am4 am4Var = (state == null || z14) ? null : state;
            interfaceC3048aMo12172C.mo12271u(769120001);
            CircleParameters circleParametersM196519m = am4Var == null ? null : m196519m(am4Var, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(769118189);
            if (circleParametersM196519m == null) {
                circleParametersM196519m = m196520n(interfaceC3048aMo12172C, 0);
            }
            CircleParameters circleParameters = circleParametersM196519m;
            interfaceC3048aMo12172C.mo12262r();
            if (state == null || z14) {
                state = null;
            }
            interfaceC3048aMo12172C.mo12271u(769125343);
            LineParameters lineParametersM196521o = state != null ? m196521o(state, interfaceC3048aMo12172C, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            C68659e.m214638c(Modifier.INSTANCE, 0.0f, circleParameters, lineParametersM196521o, C76975c.m241308e(221655900, true, new a(timelineStep, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CircleParameters.f275108d << 6) | 24582 | (LineParameters.f275123c << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63164a0.m196514h(timelineStep, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m196514h(TripsUIStepIndicator.TimelineStep timelineStep, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196513g(timelineStep, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m196515i(@NotNull final TripsUIStepIndicator stepIndicator, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        TripsUITimelineStep tripsUITimelineStep;
        TripsUITimelineStep.Track track;
        TripsUITimelineStepTrack tripsUITimelineStepTrack;
        Intrinsics.checkNotNullParameter(stepIndicator, "stepIndicator");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1813496413);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(stepIndicator) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1813496413, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TripsCancellationPolicyStepIndicator (TripsCancellationPolicyStepIndicator.kt:35)");
            }
            String accessibility = stepIndicator.getAccessibility();
            List<TripsUIStepIndicator.TimelineStep> listM198418b = stepIndicator.m198418b();
            if (listM198418b != null) {
                arrayList = new ArrayList();
                for (TripsUIStepIndicator.TimelineStep timelineStep : listM198418b) {
                    TripsUITimelineStepTrack.Text text = (timelineStep == null || (tripsUITimelineStep = timelineStep.getTripsUITimelineStep()) == null || (track = tripsUITimelineStep.getTrack()) == null || (tripsUITimelineStepTrack = track.getTripsUITimelineStepTrack()) == null) ? null : tripsUITimelineStepTrack.getText();
                    if (text != null) {
                        arrayList.add(text);
                    }
                }
            } else {
                arrayList = null;
            }
            final List listM123532s = C41063f.m123532s(accessibility, arrayList);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.e eVarM7435p = c2008g.m7435p(fM48461s5, companion.m12804g());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6777c(C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, c18518c.m48239Q4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 5, null), C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48143E4(interfaceC3048aMo12172C, i16))), "TripsCancellationPolicyStepIndicator");
            interfaceC3048aMo12172C.mo12271u(-1927483267);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM123532s);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qu2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63164a0.m196516j(listM123532s, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7563G = C2043r1.m7563G(C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, c18518c.m48239Q4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48309Z4(interfaceC3048aMo12172C, i16), 5, null), null, true, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<TripsUIStepIndicator.TimelineStep> listM198418b2 = stepIndicator.m198418b();
            interfaceC3048aMo12172C.mo12271u(-1875790057);
            if (listM198418b2 != null) {
                int i17 = 0;
                for (Object obj : listM198418b2) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        C41063f.m123537x();
                    }
                    TripsUIStepIndicator.TimelineStep timelineStep2 = (TripsUIStepIndicator.TimelineStep) obj;
                    boolean z14 = i17 == C41063f.m123529p(stepIndicator.m198418b());
                    interfaceC3048aMo12172C.mo12271u(-1875785700);
                    if (timelineStep2 != null) {
                        m196513g(timelineStep2, z14, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i17 = i18;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C63164a0.m196517k(stepIndicator, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m196516j(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, CollectionsKt.m123302E0(list, null, null, null, 0, null, null, 63, null));
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m196517k(TripsUIStepIndicator tripsUIStepIndicator, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196515i(tripsUIStepIndicator, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final CircleParameters m196519m(am4 am4Var, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        CircleParameters circleParametersM214635a;
        interfaceC3048a.mo12271u(1731579033);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1731579033, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.circleParametersForState (TripsCancellationPolicyStepIndicator.kt:152)");
        }
        int i15 = b.f251944a[am4Var.ordinal()];
        if (i15 == 1) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(1113951850);
            circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, C18516a.f60310a.m47489co(interfaceC3048a2, C18516a.f60311b), null, interfaceC3048a2, C68656b.f275113b << 9, 5);
            interfaceC3048a2.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1113957491);
            interfaceC3048a2 = interfaceC3048a;
            circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, Color.INSTANCE.m13137g(), new StrokeParameters(C18516a.f60310a.m47489co(interfaceC3048a, C18516a.f60311b), C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b), null), interfaceC3048a2, (StrokeParameters.f275128c << 6) | 48 | (C68656b.f275113b << 9), 1);
            interfaceC3048a2.mo12262r();
        } else {
            if (i15 != 3 && i15 != 4) {
                interfaceC3048a.mo12271u(1113949882);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1113967360);
            circleParametersM214635a = m196520n(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return circleParametersM214635a;
    }

    /* renamed from: n */
    public static final CircleParameters m196520n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1153308807);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1153308807, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.getDefaultCircleParametersForState (TripsCancellationPolicyStepIndicator.kt:168)");
        }
        CircleParameters circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, Color.INSTANCE.m13137g(), new StrokeParameters(C18516a.f60310a.m47462bo(interfaceC3048a, C18516a.f60311b), C18518c.f60317a.m48326b6(interfaceC3048a, C18518c.f60318b), null), interfaceC3048a, (StrokeParameters.f275128c << 6) | 48 | (C68656b.f275113b << 9), 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return circleParametersM214635a;
    }

    /* renamed from: o */
    public static final LineParameters m196521o(am4 am4Var, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        LineParameters lineParametersM214645a;
        interfaceC3048a.mo12271u(-1556233247);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1556233247, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.lineParametersForState (TripsCancellationPolicyStepIndicator.kt:138)");
        }
        int i15 = b.f251944a[am4Var.ordinal()];
        if (i15 == 1) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(1839336564);
            C68661g c68661g = C68661g.f275126a;
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            lineParametersM214645a = c68661g.m214645a(0.0f, c18516a.m47489co(interfaceC3048a2, i16), Color.m13116j(c18516a.m47489co(interfaceC3048a2, i16)), 0.0f, 0.0f, interfaceC3048a2, C68661g.f275127b << 15, 25);
            interfaceC3048a2.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1839344242);
            C68661g c68661g2 = C68661g.f275126a;
            C18516a c18516a2 = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            interfaceC3048a2 = interfaceC3048a;
            lineParametersM214645a = c68661g2.m214645a(0.0f, c18516a2.m47462bo(interfaceC3048a, i17), Color.m13116j(c18516a2.m47462bo(interfaceC3048a, i17)), 0.0f, 0.0f, interfaceC3048a2, C68661g.f275127b << 15, 25);
            interfaceC3048a2.mo12262r();
        } else {
            if (i15 != 3 && i15 != 4) {
                interfaceC3048a.mo12271u(1839334555);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1185335293);
            interfaceC3048a.mo12262r();
            lineParametersM214645a = null;
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return lineParametersM214645a;
    }
}
