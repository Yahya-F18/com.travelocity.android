package fh1;

import androidx.compose.foundation.layout.C1998d1;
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
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62927i0;
import qq1.C62931l;
import uk.ActivityCardTextContentFragment;
import yi1.ActivityCardText;

/* compiled from: ActivityCardTextContent.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lyi1/b;", "textContent", "", "b", "(Lyi1/b;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh1.g */
/* loaded from: classes18.dex */
public final class C27282g {

    /* compiled from: ActivityCardTextContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fh1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityCardTextContentFragment.Item> f100287d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f100288e;

        public a(List<ActivityCardTextContentFragment.Item> list, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            this.f100287d = list;
            this.f100288e = egdsExpandoPeekFragment;
        }

        /* renamed from: a */
        public final void m81114a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1082665261, i14, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextContent.<anonymous>.<anonymous>.<anonymous> (ActivityCardTextContent.kt:37)");
            }
            List<ActivityCardTextContentFragment.Item> list = this.f100287d;
            Integer items = this.f100288e.getItems();
            List listI1 = CollectionsKt.m123336i1(list, items != null ? items.intValue() : 4);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listI1, 10));
            Iterator it = listI1.iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C62927i0.m195871c(C3519q2.m15206a(Modifier.INSTANCE, "CollapsedText"), ((ActivityCardTextContentFragment.Item) it.next()).getEgdsTextWrapper(), null, null, null, 0, 0, null, null, interfaceC3048a2, 6, 508);
                arrayList.add(Unit.f159932a);
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81114a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityCardTextContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fh1.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ActivityCardTextContentFragment.Item> f100289d;

        public b(List<ActivityCardTextContentFragment.Item> list) {
            this.f100289d = list;
        }

        /* renamed from: a */
        public final void m81115a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-29628494, i14, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextContent.<anonymous>.<anonymous>.<anonymous> (ActivityCardTextContent.kt:45)");
            }
            List<ActivityCardTextContentFragment.Item> list = this.f100289d;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C62927i0.m195871c(C3519q2.m15206a(Modifier.INSTANCE, "ExpandedText"), ((ActivityCardTextContentFragment.Item) it.next()).getEgdsTextWrapper(), null, null, null, 0, 0, null, null, interfaceC3048a2, 6, 508);
                arrayList.add(Unit.f159932a);
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81115a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m81112b(@NotNull final ActivityCardText textContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Unit unit;
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989179312);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989179312, i15, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextContent (ActivityCardTextContent.kt:18)");
            }
            List<ActivityCardTextContentFragment.Item> listM268653c = textContent.m268653c();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "TextContent");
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
            EgdsHeading heading = textContent.getHeading();
            interfaceC3048aMo12172C.mo12271u(853578529);
            if (heading == null) {
                i16 = 0;
            } else {
                i16 = 0;
                C62931l.m195906b(C3519q2.m15206a(companion, "EGDSHeading"), heading, null, null, 0, interfaceC3048aMo12172C, 6, 28);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i16);
            ActivityCardTextContentFragment.Expando expando = textContent.getExpando();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando != null ? expando.getEgdsExpandoPeekFragment() : null;
            interfaceC3048aMo12172C.mo12271u(853588038);
            if (egdsExpandoPeekFragment == null) {
                unit = null;
            } else {
                C27290o.m81129e(egdsExpandoPeekFragment, C76975c.m241308e(-1082665261, true, new a(listM268653c, egdsExpandoPeekFragment), interfaceC3048aMo12172C, 54), C76975c.m241308e(-29628494, true, new b(listM268653c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(853586672);
            if (unit == null) {
                List<ActivityCardTextContentFragment.Item> list = listM268653c;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62927i0.m195871c(null, ((ActivityCardTextContentFragment.Item) it.next()).getEgdsTextWrapper(), null, null, null, 0, 0, null, null, interfaceC3048a2, 0, 509);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    arrayList.add(Unit.f159932a);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fh1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27282g.m81113c(textContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m81113c(ActivityCardText activityCardText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81112b(activityCardText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
