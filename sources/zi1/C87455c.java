package zi1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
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
import com.expediagroup.egds.tokens.C18518c;
import fh1.C27282g;
import fh1.C27285j;
import fh1.C27290o;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsTextIconsList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oq1.C58219g;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p707wk.ActivityItineraryCardHopOnHopOffContentFragment;
import uk.ActivityCardTextContentFragment;
import uk.ActivityCardTextListContentFragment;
import xi1.C83019a;
import yi1.HopOffContent;
import yi1.StopLocation;

/* compiled from: ActivityItineraryCardHopOnHopOffContent.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lyi1/h;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyi1/h;Landroidx/compose/runtime/a;I)V", "e", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zi1.c */
/* loaded from: classes18.dex */
public final class C87455c {

    /* compiled from: ActivityItineraryCardHopOnHopOffContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zi1.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HopOffContent f362115d;

        public a(HopOffContent hopOffContent) {
            this.f362115d = hopOffContent;
        }

        /* renamed from: a */
        public final void m274755a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-371891155, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryCardHopOnHopOffContent.<anonymous>.<anonymous> (ActivityItineraryCardHopOnHopOffContent.kt:26)");
            }
            C87455c.m274753e(this.f362115d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m274755a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m274751c(@NotNull final HopOffContent data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(793588462);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(793588462, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryCardHopOnHopOffContent (ActivityItineraryCardHopOnHopOffContent.kt:22)");
            }
            ActivityItineraryCardHopOnHopOffContentFragment.Expando expando = data.getExpando();
            Unit unit = null;
            EgdsExpandoListItemFragment egdsExpandoListItemFragment = expando != null ? expando.getEgdsExpandoListItemFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-523701848);
            if (egdsExpandoListItemFragment != null) {
                C27290o.m81134j(egdsExpandoListItemFragment, C76975c.m241308e(-371891155, true, new a(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                m274753e(data, interfaceC3048aMo12172C, i15 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87455c.m274752d(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m274752d(HopOffContent hopOffContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m274751c(hopOffContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m274753e(@NotNull final HopOffContent data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-951695490);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-951695490, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.HopOnHopOffContent (ActivityItineraryCardHopOnHopOffContent.kt:34)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "HopOnHopOff");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ActivityItineraryCardHopOnHopOffContentFragment.Features features = data.getFeatures();
            EgdsTextIconsList egdsTextIconsList = features != null ? features.getEgdsTextIconsList() : null;
            interfaceC3048aMo12172C.mo12271u(-1465761314);
            if (egdsTextIconsList != null) {
                C58219g.m182123b(egdsTextIconsList, null, interfaceC3048aMo12172C, 0, 2);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityItineraryCardHopOnHopOffContentFragment.Schedule schedule = data.getSchedule();
            ActivityCardTextContentFragment activityCardTextContentFragment = schedule != null ? schedule.getActivityCardTextContentFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1465755561);
            if (activityCardTextContentFragment != null) {
                C27282g.m81112b(C83019a.m262096c(activityCardTextContentFragment), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<StopLocation> listM268670e = data.m268670e();
            interfaceC3048aMo12172C.mo12271u(-1465751097);
            if (listM268670e != null) {
                Iterator<T> it = listM268670e.iterator();
                while (it.hasNext()) {
                    C87466n.m274776c((StopLocation) it.next(), 0, interfaceC3048aMo12172C, 0, 2);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityItineraryCardHopOnHopOffContentFragment.PointsOfInterest pointsOfInterest = data.getPointsOfInterest();
            ActivityCardTextListContentFragment activityCardTextListContentFragment = pointsOfInterest != null ? pointsOfInterest.getActivityCardTextListContentFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1465742700);
            if (activityCardTextListContentFragment != null) {
                C27285j.m81118c(C83019a.m262094a(activityCardTextListContentFragment), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87455c.m274754f(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m274754f(HopOffContent hopOffContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m274753e(hopOffContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
