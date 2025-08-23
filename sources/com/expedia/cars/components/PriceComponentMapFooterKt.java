package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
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
import com.expedia.cars.C13193R;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarPriceInfo;
import tl.OfferPriceSummary;

/* compiled from: PriceComponentMapFooter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltl/c9;", "priceSummary", "", "isCaliforniaPriceEnabled", "", "PriceComponentMapFooter", "(Landroidx/compose/ui/Modifier;Ltl/c9;ZLandroidx/compose/runtime/a;II)V", "NonCaliforniaPriceComponentMapFooter", "(Landroidx/compose/ui/Modifier;Ltl/c9;Landroidx/compose/runtime/a;II)V", "CaliforniaPriceComponentMapFooter", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceComponentMapFooterKt {
    public static final void CaliforniaPriceComponentMapFooter(Modifier modifier, @NotNull final OfferPriceSummary priceSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1648322046);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummary) : interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1648322046, i16, -1, "com.expedia.cars.components.CaliforniaPriceComponentMapFooter (PriceComponentMapFooter.kt:105)");
            }
            OfferPriceSummary.Lead lead = priceSummary.getLead();
            CarPriceInfo carPriceInfo = lead != null ? lead.getCarPriceInfo() : null;
            CarPriceInfo carPriceInfo2 = priceSummary.getTotal().getCarPriceInfo();
            Modifier modifierM6657c = FocusableKt.m6657c(modifier3, true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(876626296);
            boolean z14 = (i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummary));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.fc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceComponentMapFooterKt.CaliforniaPriceComponentMapFooter$lambda$11$lambda$10(priceSummary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), CarsTestingTags.CALIFORNIA_PRICE_COMPONENT);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12807j = companion.m12807j();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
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
            String strM223057b = C71330i.m223057b(C13193R.string.cars_from_label, interfaceC3048aMo12172C, 0);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            int i18 = AbstractC52073a.b.f208126f;
            boolean z15 = false;
            C18465v0.m46468a(strM223057b, bVar, null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
            String formattedValue = carPriceInfo2.getFormattedValue();
            interfaceC3048aMo12172C.mo12271u(-516808418);
            if (formattedValue != null) {
                interfaceC3048aMo12172C.mo12271u(-516807312);
                if (formattedValue.length() > 0) {
                    C18465v0.m46468a(formattedValue, new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1759330515);
            if (carPriceInfo != null) {
                String formattedValue2 = carPriceInfo.getFormattedValue();
                interfaceC3048aMo12172C.mo12271u(-1759328780);
                if (formattedValue2 != null) {
                    C18465v0.m46468a(formattedValue2, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
                    C2049t1.m7612a(C2043r1.m7587v(companion3, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1759317447);
                String qualifier = carPriceInfo.getQualifier();
                interfaceC3048aMo12172C.mo12271u(-1759316256);
                if (qualifier.length() > 0) {
                    z15 = true;
                }
                if (z15) {
                    C18465v0.m46468a(qualifier, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit3 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12262r();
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.gc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceComponentMapFooterKt.CaliforniaPriceComponentMapFooter$lambda$18(modifier3, priceSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CaliforniaPriceComponentMapFooter$lambda$11$lambda$10(OfferPriceSummary offerPriceSummary, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = offerPriceSummary.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CaliforniaPriceComponentMapFooter$lambda$18(Modifier modifier, OfferPriceSummary offerPriceSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        CaliforniaPriceComponentMapFooter(modifier, offerPriceSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void NonCaliforniaPriceComponentMapFooter(Modifier modifier, @NotNull final OfferPriceSummary priceSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        OfferPriceSummary.Price price;
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1043188049);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummary) : interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1043188049, i16, -1, "com.expedia.cars.components.NonCaliforniaPriceComponentMapFooter (PriceComponentMapFooter.kt:47)");
            }
            OfferPriceSummary.Lead lead = priceSummary.getLead();
            CarPriceInfo carPriceInfo = lead != null ? lead.getCarPriceInfo() : null;
            CarPriceInfo carPriceInfo2 = priceSummary.getTotal().getCarPriceInfo();
            Modifier modifierM6657c = FocusableKt.m6657c(modifier3, true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1964702667);
            boolean z14 = (i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummary));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.dc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceComponentMapFooterKt.NonCaliforniaPriceComponentMapFooter$lambda$2$lambda$1(priceSummary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), CarsTestingTags.PRICE_COMPONENT);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12807j = companion.m12807j();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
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
            String strM223057b = C71330i.m223057b(C13193R.string.cars_from_label, interfaceC3048aMo12172C, 0);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            int i18 = AbstractC52073a.b.f208126f;
            boolean z15 = true;
            C18465v0.m46468a(strM223057b, bVar, null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
            String formattedValue = carPriceInfo != null ? carPriceInfo.getFormattedValue() : null;
            interfaceC3048aMo12172C.mo12271u(1163974001);
            if (formattedValue != null) {
                interfaceC3048aMo12172C.mo12271u(1163975107);
                if (formattedValue.length() > 0) {
                    C18465v0.m46468a(formattedValue, new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String qualifier = carPriceInfo != null ? carPriceInfo.getQualifier() : null;
            interfaceC3048aMo12172C.mo12271u(1163986335);
            if (qualifier != null) {
                interfaceC3048aMo12172C.mo12271u(1163987286);
                if (qualifier.length() <= 0) {
                    z15 = false;
                }
                if (z15) {
                    C18465v0.m46468a(qualifier, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            OfferPriceSummary.Reference reference = priceSummary.getReference();
            String formatted = (reference == null || (price = reference.getPrice()) == null) ? null : price.getFormatted();
            interfaceC3048aMo12172C.mo12271u(1929925628);
            if (formatted != null) {
                C18465v0.m46468a(formatted, new AbstractC52073a.b(null, null, 0, C33520k.INSTANCE.m99539b(), 7, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
                C2049t1.m7612a(C2043r1.m7587v(companion3, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(carPriceInfo2.getFormattedValue() + " " + carPriceInfo2.getQualifier(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            List<OfferPriceSummary.CarPriceAdditionalInfo> listM229707b = priceSummary.m229707b();
            OfferPriceSummary.CarPriceAdditionalInfo carPriceAdditionalInfo = listM229707b != null ? (OfferPriceSummary.CarPriceAdditionalInfo) CollectionsKt.firstOrNull(listM229707b) : null;
            interfaceC3048aMo12172C.mo12271u(1164014182);
            if (carPriceAdditionalInfo != null) {
                C18465v0.m46468a(carPriceAdditionalInfo.getCarPriceAdditionalInfo().getPriceAdditionalInfo(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 60);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ec
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceComponentMapFooterKt.NonCaliforniaPriceComponentMapFooter$lambda$9(modifier3, priceSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonCaliforniaPriceComponentMapFooter$lambda$2$lambda$1(OfferPriceSummary offerPriceSummary, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = offerPriceSummary.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonCaliforniaPriceComponentMapFooter$lambda$9(Modifier modifier, OfferPriceSummary offerPriceSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        NonCaliforniaPriceComponentMapFooter(modifier, offerPriceSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void PriceComponentMapFooter(Modifier modifier, @NotNull final OfferPriceSummary priceSummary, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1136489346);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummary) : interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1136489346, i16, -1, "com.expedia.cars.components.PriceComponentMapFooter (PriceComponentMapFooter.kt:29)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(80293066);
                CaliforniaPriceComponentMapFooter(modifier, priceSummary, interfaceC3048aMo12172C, (i16 & 14) | (OfferPriceSummary.f294413n << 3) | (i16 & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(80431047);
                NonCaliforniaPriceComponentMapFooter(modifier, priceSummary, interfaceC3048aMo12172C, (i16 & 14) | (OfferPriceSummary.f294413n << 3) | (i16 & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.cc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceComponentMapFooterKt.PriceComponentMapFooter$lambda$0(modifier2, priceSummary, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceComponentMapFooter$lambda$0(Modifier modifier, OfferPriceSummary offerPriceSummary, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        PriceComponentMapFooter(modifier, offerPriceSummary, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
