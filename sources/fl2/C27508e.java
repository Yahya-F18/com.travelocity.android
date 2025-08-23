package fl2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.tn3;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopoverGridSection;
import s72.C68037m;
import s72.C68038n;

/* compiled from: AdditionalInformationPopoverGridSection.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lrx/r6;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lrx/r6;Landroidx/compose/runtime/a;II)V", "Lrx/r6$c;", "item", "e", "(Landroidx/compose/ui/Modifier;Lrx/r6$c;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl2.e */
/* loaded from: classes2.dex */
public final class C27508e {
    /* renamed from: c */
    public static final void m81839c(Modifier modifier, @NotNull final AdditionalInformationPopoverGridSection data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Iterator it;
        int i17;
        AdditionalInformationPopoverGridSection.Name name;
        AdditionalInformationPopoverGridSection.PrimaryMessage primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading onPriceLineHeading;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(115151182);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(115151182, i16, -1, "com.eg.shareduicomponents.pricedetails.popover.AdditionalInformationPopoverGridSection (AdditionalInformationPopoverGridSection.kt:22)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifier3, c18518c.m48120B5(interfaceC3048aMo12172C, i19));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i19)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            interfaceC3048aMo12172C.mo12271u(528414578);
            List<AdditionalInformationPopoverGridSection.SubSection> listM208836a = data.m208836a();
            int i24 = 10;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208836a, 10));
            Iterator it4 = listM208836a.iterator();
            while (it4.hasNext()) {
                AdditionalInformationPopoverGridSection.SubSection subSection = (AdditionalInformationPopoverGridSection.SubSection) it4.next();
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion2 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                AdditionalInformationPopoverGridSection.Header header = subSection.getHeader();
                String primary = (header == null || (name = header.getName()) == null || (primaryMessage = name.getPrimaryMessage()) == null || (onPriceLineHeading = primaryMessage.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading.getPrimary();
                interfaceC3048aMo12172C.mo12271u(1282264010);
                if (primary == null) {
                    it = it4;
                    i17 = i24;
                } else {
                    it = it4;
                    i17 = i24;
                    C18465v0.m46468a(primary, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1282271528);
                List<AdditionalInformationPopoverGridSection.Item> listM208881b = subSection.m208881b();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM208881b, i17));
                Iterator<T> it5 = listM208881b.iterator();
                while (it5.hasNext()) {
                    m81841e(null, (AdditionalInformationPopoverGridSection.Item) it5.next(), interfaceC3048aMo12172C, 0, 1);
                    arrayList2.add(Unit.f159932a);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                arrayList.add(Unit.f159932a);
                i24 = i17;
                it4 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27508e.m81840d(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m81840d(Modifier modifier, AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81839c(modifier, additionalInformationPopoverGridSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m81841e(Modifier modifier, final AdditionalInformationPopoverGridSection.Item item, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Unit unit;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage2;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText2;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage3;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText3;
        ArrayList arrayList;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1024512199);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1024512199, i16, -1, "com.eg.shareduicomponents.pricedetails.popover.GridItems (AdditionalInformationPopoverGridSection.kt:48)");
            }
            String str = null;
            Modifier modifierM7573h = C2043r1.m7573h(modifier3, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, Modifier.INSTANCE, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AdditionalInformationPopoverGridSection.OnPriceLineText1 onPriceLineText4 = item.getName().getPrimaryMessage().getOnPriceLineText();
            String primary = onPriceLineText4 != null ? onPriceLineText4.getPrimary() : null;
            interfaceC3048aMo12172C.mo12271u(316436433);
            if (primary != null) {
                AdditionalInformationPopoverGridSection.OnPriceLineText1 onPriceLineText5 = item.getName().getPrimaryMessage().getOnPriceLineText();
                EnumC52075c enumC52075cM213518a = C68037m.m213518a(onPriceLineText5 != null ? onPriceLineText5.getTheme() : null);
                AdditionalInformationPopoverGridSection.OnPriceLineText1 onPriceLineText6 = item.getName().getPrimaryMessage().getOnPriceLineText();
                C18465v0.m46468a(primary, new AbstractC52073a.c(C68038n.m213519a(onPriceLineText6 != null ? onPriceLineText6.getWeight() : null), enumC52075cM213518a, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(316449893);
            List<AdditionalInformationPopoverGridSection.SecondaryMessage> listM208843b = item.getName().m208843b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM208843b, 10));
            for (AdditionalInformationPopoverGridSection.SecondaryMessage secondaryMessage : listM208843b) {
                AdditionalInformationPopoverGridSection.OnPriceLineText2 onPriceLineText7 = secondaryMessage.getOnPriceLineText();
                String primary2 = onPriceLineText7 != null ? onPriceLineText7.getPrimary() : str;
                interfaceC3048aMo12172C.mo12271u(316451460);
                if (primary2 == null) {
                    Object obj2 = str;
                    arrayList = arrayList2;
                    obj = obj2;
                } else {
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    AdditionalInformationPopoverGridSection.OnPriceLineText2 onPriceLineText8 = secondaryMessage.getOnPriceLineText();
                    EnumC52075c enumC52075cM213518a2 = C68037m.m213518a(onPriceLineText8 != null ? onPriceLineText8.getTheme() : str);
                    AdditionalInformationPopoverGridSection.OnPriceLineText2 onPriceLineText9 = secondaryMessage.getOnPriceLineText();
                    tn3 weight = onPriceLineText9 != null ? onPriceLineText9.getWeight() : str;
                    arrayList = arrayList2;
                    C18465v0.m46468a(primary2, new AbstractC52073a.b(C68038n.m213519a(weight), enumC52075cM213518a2, 0, null, 12, null), modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    obj = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(obj);
                arrayList2 = arrayList;
                str = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3070c.b bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue = item.getEnrichedValue();
            String primary3 = (enrichedValue == null || (primaryMessage3 = enrichedValue.getPrimaryMessage()) == null || (onPriceLineText3 = primaryMessage3.getOnPriceLineText()) == null) ? null : onPriceLineText3.getPrimary();
            interfaceC3048aMo12172C.mo12271u(316470951);
            if (primary3 != null) {
                AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue2 = item.getEnrichedValue();
                EnumC52075c enumC52075cM213518a3 = C68037m.m213518a((enrichedValue2 == null || (primaryMessage2 = enrichedValue2.getPrimaryMessage()) == null || (onPriceLineText2 = primaryMessage2.getOnPriceLineText()) == null) ? null : onPriceLineText2.getTheme());
                AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue3 = item.getEnrichedValue();
                C18465v0.m46468a(primary3, new AbstractC52073a.c(C68038n.m213519a((enrichedValue3 == null || (primaryMessage = enrichedValue3.getPrimaryMessage()) == null || (onPriceLineText = primaryMessage.getOnPriceLineText()) == null) ? null : onPriceLineText.getWeight()), enumC52075cM213518a3, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue4 = item.getEnrichedValue();
            List<AdditionalInformationPopoverGridSection.SecondaryMessage1> listM208838b = enrichedValue4 != null ? enrichedValue4.m208838b() : null;
            interfaceC3048aMo12172C.mo12271u(316485445);
            if (listM208838b != null) {
                List<AdditionalInformationPopoverGridSection.SecondaryMessage1> list = listM208838b;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                for (AdditionalInformationPopoverGridSection.SecondaryMessage1 secondaryMessage1 : list) {
                    AdditionalInformationPopoverGridSection.OnPriceLineText4 onPriceLineText10 = secondaryMessage1.getOnPriceLineText();
                    String primary4 = onPriceLineText10 != null ? onPriceLineText10.getPrimary() : null;
                    interfaceC3048aMo12172C.mo12271u(316487012);
                    if (primary4 == null) {
                        unit = null;
                    } else {
                        Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                        AdditionalInformationPopoverGridSection.OnPriceLineText4 onPriceLineText11 = secondaryMessage1.getOnPriceLineText();
                        EnumC52075c enumC52075cM213518a4 = C68037m.m213518a(onPriceLineText11 != null ? onPriceLineText11.getTheme() : null);
                        AdditionalInformationPopoverGridSection.OnPriceLineText4 onPriceLineText12 = secondaryMessage1.getOnPriceLineText();
                        C18465v0.m46468a(primary4, new AbstractC52073a.b(C68038n.m213519a(onPriceLineText12 != null ? onPriceLineText12.getWeight() : null), enumC52075cM213518a4, 0, null, 12, null), modifierM7352o2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList3.add(unit);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C27508e.m81842f(modifier3, item, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m81842f(Modifier modifier, AdditionalInformationPopoverGridSection.Item item, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81841e(modifier, item, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
