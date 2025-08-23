package zi1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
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
import fh1.C27285j;
import fh1.C27290o;
import ge.EgdsExpandoPeekFragment;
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
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p707wk.ActivityItineraryCardStandardContentFragment;
import xi1.C83019a;
import yi1.MenuLocation;
import yi1.StandardContent;
import yi1.StopLocation;

/* compiled from: ActivityItineraryStandardCardContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyi1/p;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyi1/p;Landroidx/compose/runtime/a;I)V", "", "lines", "e", "(Lyi1/p;ILandroidx/compose/runtime/a;II)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zi1.k */
/* loaded from: classes18.dex */
public final class C87463k {

    /* compiled from: ActivityItineraryStandardCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zi1.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ StandardContent f362129d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f362130e;

        public a(StandardContent standardContent, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            this.f362129d = standardContent;
            this.f362130e = egdsExpandoPeekFragment;
        }

        /* renamed from: a */
        public final void m274772a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(289585520, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryStandardCardContent.<anonymous>.<anonymous>.<anonymous> (ActivityItineraryStandardCardContent.kt:22)");
            }
            StandardContent standardContent = this.f362129d;
            Integer lines = this.f362130e.getLines();
            C87463k.m274770e(standardContent, lines != null ? lines.intValue() : 4, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274772a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityItineraryStandardCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zi1.k$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ StandardContent f362131d;

        public b(StandardContent standardContent) {
            this.f362131d = standardContent;
        }

        /* renamed from: a */
        public final void m274773a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-621294223, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryStandardCardContent.<anonymous>.<anonymous>.<anonymous> (ActivityItineraryStandardCardContent.kt:25)");
            }
            C87463k.m274770e(this.f362131d, 0, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274773a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m274768c(@NotNull final StandardContent data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1877516197);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1877516197, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryStandardCardContent (ActivityItineraryStandardCardContent.kt:16)");
            }
            ActivityItineraryCardStandardContentFragment.Expando expando = data.getExpando();
            interfaceC3048aMo12172C.mo12271u(-1366257935);
            Unit unit = null;
            if (expando != null) {
                EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando.getEgdsExpandoPeekFragment();
                interfaceC3048aMo12172C.mo12271u(-1366256639);
                if (egdsExpandoPeekFragment != null) {
                    C27290o.m81129e(egdsExpandoPeekFragment, C76975c.m241308e(289585520, true, new a(data, egdsExpandoPeekFragment), interfaceC3048aMo12172C, 54), C76975c.m241308e(-621294223, true, new b(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                m274770e(data, 0, interfaceC3048aMo12172C, i15 & 14, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87463k.m274769d(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m274769d(StandardContent standardContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274768c(standardContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m274770e(@NotNull final StandardContent data, final int i14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-643474841);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        int i18 = i16 & 2;
        if (i18 != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                i14 = Integer.MAX_VALUE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-643474841, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ItineraryCardStandardContent (ActivityItineraryStandardCardContent.kt:36)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ItineraryStandardContent");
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
            interfaceC3048aMo12172C.mo12271u(1069369456);
            Iterator<T> it = data.m268683c().iterator();
            while (it.hasNext()) {
                C87466n.m274776c((StopLocation) it.next(), i14, interfaceC3048aMo12172C, i17 & 112, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<MenuLocation> listM268682b = data.m268682b();
            interfaceC3048aMo12172C.mo12271u(1069374944);
            if (listM268682b != null) {
                Iterator<T> it4 = listM268682b.iterator();
                while (it4.hasNext()) {
                    C27285j.m81118c(C83019a.m262094a(((MenuLocation) it4.next()).getActivityCardTextListContentFragment()), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87463k.m274771f(data, i14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m274771f(StandardContent standardContent, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274770e(standardContent, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
