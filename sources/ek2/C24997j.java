package ek2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import gd3.EGDSIconSpotlightAttributes;
import iz2.InterfaceC35840b;
import java.util.List;
import ke.Mark;
import kotlin.AbstractC21841u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md0.vh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import p714wr.EGDSStandardMessagingCardFragment;
import pc3.EnumC59868b;
import qj2.C62505g;
import qr1.C62963h;
import qr1.C62974s;
import ra2.C63916d;
import rr1.AbstractC65899b;
import rr1.IconVO;
import rr1.IllustrationVO;
import rr1.MarkVO;

/* compiled from: PackageSearchStandardMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006\"²\u0006\f\u0010!\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldh1/u$g;", "packageSearchStandardMessagingCard", "Lkotlin/Function1;", "Liz2/b;", "", "Lcom/eg/shareduicomponents/packages/internal/LinkActionClick;", "onLinkActionClick", "s", "(Landroidx/compose/ui/Modifier;Ldh1/u$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Llq/fi;", "graphicsFragment", "w", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "n", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "Lrr1/b;", "graphicVO", "l", "(Lrr1/b;Landroidx/compose/runtime/a;I)V", "Lwr/x0;", "messagingCardData", "j", "(Lwr/x0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "title", "", "isMainTitle", "p", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "standardMessagingCardData", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ek2.j */
/* loaded from: classes2.dex */
public final class C24997j {

    /* compiled from: PackageSearchStandardMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ek2.j$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UIGraphicFragment f89923d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC21841u.PackageSearchStandardMessagingCard f89924e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC35840b, Unit> f89925f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(UIGraphicFragment uIGraphicFragment, AbstractC21841u.PackageSearchStandardMessagingCard packageSearchStandardMessagingCard, Function1<? super InterfaceC35840b, Unit> function1) {
            this.f89923d = uIGraphicFragment;
            this.f89924e = packageSearchStandardMessagingCard;
            this.f89925f = function1;
        }

        /* renamed from: a */
        public final void m74314a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(513381232, i14, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.PackageSearchStandardMessagingCard.<anonymous>.<anonymous> (PackageSearchStandardMessagingCard.kt:72)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            UIGraphicFragment uIGraphicFragment = this.f89923d;
            AbstractC21841u.PackageSearchStandardMessagingCard packageSearchStandardMessagingCard = this.f89924e;
            Function1<InterfaceC35840b, Unit> function1 = this.f89925f;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7555a = C2042r0.m7555a(companion, EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7555a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C24997j.m74310w(uIGraphicFragment, interfaceC3048a, 0);
            C24997j.m74297j(packageSearchStandardMessagingCard.getMessagingCardData(), function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m74314a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m74297j(final EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-533257834);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSStandardMessagingCardFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-533257834, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.MessagingDetailsColumn (PackageSearchStandardMessagingCard.kt:167)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C42759h c42759hM134760k = C42759h.m134760k(c18518c.m48461s5(interfaceC3048aMo12172C, i16));
            c42759hM134760k.m134769v();
            if (eGDSStandardMessagingCardFragment.getGraphic() == null) {
                c42759hM134760k = null;
            }
            interfaceC3048aMo12172C.mo12271u(968310204);
            float fM48163H0 = c42759hM134760k == null ? c18518c.m48163H0(interfaceC3048aMo12172C, i16) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            float fM48163H02 = c18518c.m48163H0(interfaceC3048aMo12172C, i16);
            float fM48163H03 = c18518c.m48163H0(interfaceC3048aMo12172C, i16);
            C42759h c42759hM134760k2 = C42759h.m134760k(c18518c.m48461s5(interfaceC3048aMo12172C, i16));
            c42759hM134760k2.m134769v();
            List<EGDSStandardMessagingCardFragment.Link> listM255450e = eGDSStandardMessagingCardFragment.m255450e();
            C42759h c42759h = listM255450e != null ? listM255450e.isEmpty() ^ true : false ? c42759hM134760k2 : null;
            interfaceC3048aMo12172C.mo12271u(968317545);
            float fM48163H04 = c42759h == null ? c18518c.m48163H0(interfaceC3048aMo12172C, i16) : c42759h.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7351n = C1998d1.m7351n(companion, fM48163H0, fM48163H03, fM48163H02, fM48163H04);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            m74303p(eGDSStandardMessagingCardFragment.getHeading(), true, interfaceC3048aMo12172C, 48);
            m74303p(eGDSStandardMessagingCardFragment.getMessage(), false, interfaceC3048aMo12172C, 48);
            C62505g.m194666l(eGDSStandardMessagingCardFragment.m255450e(), function1, interfaceC3048aMo12172C, i15 & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ek2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24997j.m74298k(eGDSStandardMessagingCardFragment, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m74298k(EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74297j(eGDSStandardMessagingCardFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m74299l(AbstractC65899b abstractC65899b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC65899b abstractC65899b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(154509928);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC65899b2 = abstractC65899b;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(154509928, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.MessagingGraphic (PackageSearchStandardMessagingCard.kt:156)");
            }
            if (abstractC65899b == null) {
                abstractC65899b2 = abstractC65899b;
            } else {
                abstractC65899b2 = abstractC65899b;
                C63916d.m198792b(abstractC65899b2, C3519q2.m15206a(Modifier.INSTANCE, "PackageSearchStandardMessagingCardGraphic"), null, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 48, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ek2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24997j.m74300m(abstractC65899b2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m74300m(AbstractC65899b abstractC65899b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74299l(abstractC65899b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m74301n(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(249239292);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(249239292, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.MessagingSpotLightGraphic (PackageSearchStandardMessagingCard.kt:142)");
            }
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-1840036999);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18472z.m46564b(new EGDSIconSpotlightAttributes(numM195972m.intValue(), false, null, EnumC59868b.f237987i, 6, null), C3519q2.m15206a(Modifier.INSTANCE, "PackageSearchStandardMessagingCardGraphic"), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ek2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24997j.m74302o(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m74302o(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74301n(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m74303p(final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(290962848);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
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
                C3049b.m12472S(290962848, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.MessagingTitle (PackageSearchStandardMessagingCard.kt:194)");
            }
            if (str == null || str.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ek2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24997j.m74304q(str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18465v0.m46468a(str, new AbstractC52073a.c(z14 ? EnumC52076d.f208150g : EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, "PackageSearchStandardMessagingCard" + (z14 ? "Title" : "Subtitle")), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ek2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24997j.m74305r(str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m74304q(String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74303p(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m74305r(String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74303p(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74306s(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final kotlin.AbstractC21841u.PackageSearchStandardMessagingCard r22, kotlin.jvm.functions.Function1<? super iz2.InterfaceC35840b, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ek2.C24997j.m74306s(androidx.compose.ui.Modifier, dh1.u$g, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m74307t(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final AbstractC21841u.PackageSearchStandardMessagingCard m74308u(InterfaceC53449i1<AbstractC21841u.PackageSearchStandardMessagingCard> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v */
    public static final Unit m74309v(Modifier modifier, AbstractC21841u.PackageSearchStandardMessagingCard packageSearchStandardMessagingCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74306s(modifier, packageSearchStandardMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m74310w(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        AbstractC65899b illustrationVO;
        Mark mark;
        uh1 uh1VarM195997h;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(308962402);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(308962402, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.standardMessagingCard.StandardMessagingCardGraphicColumn (PackageSearchStandardMessagingCard.kt:90)");
            }
            if (uIGraphicFragment == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ek2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24997j.m74312y(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7569d = C2043r1.m7569d(C1998d1.m7351n(companion, c18518c.m48163H0(interfaceC3048aMo12172C, i16), c18518c.m48163H0(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48163H0(interfaceC3048aMo12172C, i16)), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            Icon icon2 = onIcon != null ? onIcon.getIcon() : null;
            UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
            Mark mark2 = onMark != null ? onMark.getMark() : null;
            UIGraphicFragment.OnIllustration onIllustration = uIGraphicFragment.getOnIllustration();
            vh1 spotLight = icon2 != null ? icon2.getSpotLight() : null;
            interfaceC3048aMo12172C.mo12271u(-668392582);
            if (spotLight == null) {
                spotLight = null;
            } else {
                m74301n(icon2, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-668391785);
            if (spotLight == null) {
                interfaceC3048aMo12172C.mo12271u(-668386596);
                String token = icon2 != null ? icon2.getToken() : null;
                interfaceC3048aMo12172C.mo12271u(-668386633);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    int i17 = C18515R.color.card__icon__fill_color;
                    uh1 size = icon2.getSize();
                    int iM195967h = size != null ? C62963h.m195967h(size) : C18515R.dimen.icon__m__sizing;
                    UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                    illustrationVO = new IconVO(iIntValue, (onIcon2 == null || (icon = onIcon2.getIcon()) == null) ? null : icon.getDescription(), null, Integer.valueOf(i17), Integer.valueOf(iM195967h), null, 36, null);
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                    illustrationVO = null;
                }
                interfaceC3048aMo12172C.mo12271u(-668386258);
                if (unit == null) {
                    String token2 = mark2 != null ? mark2.getToken() : null;
                    Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, "icon__", interfaceC3048aMo12172C, 48, 0);
                    if (numM195972m2 != null) {
                        int iIntValue2 = numM195972m2.intValue();
                        int i18 = C18515R.color.card__icon__fill_color;
                        String markSize = mark2.getMarkSize();
                        int iM195967h2 = (markSize == null || (uh1VarM195997h = C62974s.m195997h(markSize)) == null) ? C18515R.dimen.icon__m__sizing : C62963h.m195967h(uh1VarM195997h);
                        UIGraphicFragment.OnMark onMark2 = uIGraphicFragment.getOnMark();
                        illustrationVO = new MarkVO(iIntValue2, (onMark2 == null || (mark = onMark2.getMark()) == null) ? null : mark.getDescription(), Integer.valueOf(i18), Integer.valueOf(iM195967h2));
                        unit = Unit.f159932a;
                    } else {
                        unit = null;
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null && onIllustration != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(onIllustration.getId());
                    int iIntValue3 = intOrNull != null ? intOrNull.intValue() : 0;
                    UIGraphicFragment.OnIllustration onIllustration2 = uIGraphicFragment.getOnIllustration();
                    illustrationVO = new IllustrationVO(iIntValue3, onIllustration2 != null ? onIllustration2.getDescription() : null, onIllustration.getLink());
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                m74299l(illustrationVO, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ek2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24997j.m74311x(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m74311x(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74310w(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m74312y(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74310w(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
