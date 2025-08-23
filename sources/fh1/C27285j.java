package fh1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsHeading;
import ge.EgdsTextList;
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
import oq1.C58221i;
import org.jetbrains.annotations.NotNull;
import p607t1.C71326e;
import p658v0.C76975c;
import qq1.C62931l;
import qr1.C62963h;
import s72.C68031g;
import uk.ActivityCardTextListContentFragment;
import yi1.CardTextContent;
import yi1.CardTextListContent;

/* compiled from: ActivityCardTextListContent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/ha;", "textList", "", "size", "", "e", "(Landroidx/compose/ui/Modifier;Lge/ha;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "Lyi1/f;", "listContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyi1/f;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh1.j */
/* loaded from: classes18.dex */
public final class C27285j {

    /* compiled from: ActivityCardTextListContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fh1.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CardTextListContent f100297d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f100298e;

        public a(CardTextListContent cardTextListContent, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            this.f100297d = cardTextListContent;
            this.f100298e = egdsExpandoPeekFragment;
        }

        /* renamed from: a */
        public final void m81123a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(963803429, i14, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityCardTextListContent.kt:69)");
            }
            if (this.f100297d.getListContent() != null) {
                C27285j.m81120e(C3519q2.m15206a(Modifier.INSTANCE, "CollapsedList"), this.f100297d.getListContent(), this.f100298e.getLines(), interfaceC3048a, 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81123a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityCardTextListContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fh1.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CardTextListContent f100299d;

        public b(CardTextListContent cardTextListContent) {
            this.f100299d = cardTextListContent;
        }

        /* renamed from: a */
        public final void m81124a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1531369690, i14, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextListContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityCardTextListContent.kt:78)");
            }
            if (this.f100299d.getListContent() != null) {
                C27285j.m81120e(C3519q2.m15206a(Modifier.INSTANCE, "ExpandedList"), this.f100299d.getListContent(), null, interfaceC3048a, 6, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81124a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m81118c(@NotNull final CardTextContent listContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        int i17;
        C18518c c18518c;
        InterfaceC3048a interfaceC3048a4;
        Unit unit;
        EgdsTextList listContent2;
        Intrinsics.checkNotNullParameter(listContent, "listContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1067671666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(listContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1067671666, i15, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardTextListContent (ActivityCardTextListContent.kt:37)");
            }
            CardTextListContent cardTextListContent = listContent.getCardTextListContent();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c2.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "CardListContent");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ActivityCardTextListContentFragment.Icon listIcon = cardTextListContent.getListIcon();
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1244280976);
            if (listIcon == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 0;
            } else {
                Integer numM195972m = C62963h.m195972m(listIcon.getIcon().getToken(), null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12271u(-1244278510);
                if (numM195972m != null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i16 = 0;
                    C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(listIcon.getIcon().getSize()), null, null, null, interfaceC3048a2, 0, 28);
                    C2049t1.m7612a(C1998d1.m7348k(companion, c18518c2.m48112A5(interfaceC3048a2, i18)), interfaceC3048a2, 0);
                } else {
                    i16 = 0;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
                interfaceC3048a2.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, i16);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i16);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion);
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
            EgdsHeading heading = cardTextListContent.getHeading();
            interfaceC3048a2.mo12271u(428181321);
            if (heading == null) {
                interfaceC3048a3 = interfaceC3048a2;
            } else {
                C62931l.m195906b(C3519q2.m15206a(companion, "EGDSHeading"), heading, null, null, 0, interfaceC3048a2, 6, 28);
                interfaceC3048a3 = interfaceC3048a2;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c2.m48120B5(interfaceC3048a3, i18), 0.0f, 0.0f, 13, null), interfaceC3048a3, i16);
            ActivityCardTextListContentFragment.Expando expando = cardTextListContent.getExpando();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando != null ? expando.getEgdsExpandoPeekFragment() : null;
            interfaceC3048a3.mo12271u(428192509);
            if (egdsExpandoPeekFragment == null) {
                c18518c = c18518c2;
                i17 = i18;
                interfaceC3048a4 = interfaceC3048a3;
                unit = null;
            } else {
                i17 = i18;
                c18518c = c18518c2;
                C27290o.m81129e(egdsExpandoPeekFragment, C76975c.m241308e(963803429, true, new a(cardTextListContent, egdsExpandoPeekFragment), interfaceC3048a3, 54), C76975c.m241308e(-1531369690, true, new b(cardTextListContent), interfaceC3048a3, 54), interfaceC3048a3, 432, 0);
                interfaceC3048a4 = interfaceC3048a3;
                unit = Unit.f159932a;
            }
            interfaceC3048a4.mo12262r();
            interfaceC3048a4.mo12271u(428191356);
            if (unit != null || (listContent2 = cardTextListContent.getListContent()) == null) {
                interfaceC3048aMo12172C = interfaceC3048a4;
            } else {
                interfaceC3048aMo12172C = interfaceC3048a4;
                C58221i.m182128b(listContent2, null, null, interfaceC3048aMo12172C, 0, 6);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fh1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27285j.m81119d(listContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m81119d(CardTextContent cardTextContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81118c(cardTextContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m81120e(Modifier modifier, final EgdsTextList egdsTextList, Integer num, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        final Integer num2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-887754312);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsTextList) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            num2 = num;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Integer num3 = i18 != 0 ? null : num;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-887754312, i16, -1, "com.eg.shareduicomponents.activities.lx.common.GetListContent (ActivityCardTextListContent.kt:26)");
            }
            Modifier modifier4 = modifier3;
            C58221i.m182128b(egdsTextList, modifier4, num3, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 << 3) & 112) | (i16 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
            num2 = num3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fh1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27285j.m81121f(modifier2, egdsTextList, num2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m81121f(Modifier modifier, EgdsTextList egdsTextList, Integer num, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81120e(modifier, egdsTextList, num, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
