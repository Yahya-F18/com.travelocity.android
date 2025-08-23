package com.expedia.cars.components;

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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarMapTestTags;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.Image;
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
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarActionableItem;
import tl.CarMapItemCard;
import tl.CarPriceDetail;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CarDropOffLocationFooter.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ltl/u1$d;", "onCarMapDropOffLocationCard", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "CarDropOffLocationFooter", "(Ltl/u1$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDropOffLocationFooterKt {
    public static final void CarDropOffLocationFooter(@NotNull final CarMapItemCard.OnCarMapDropOffLocationCard onCarMapDropOffLocationCard, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2044s c2044s;
        C2038p1 c2038p1;
        C18518c c18518c;
        int i16;
        int i17;
        int i18;
        C2044s c2044s2;
        int i19;
        C2044s c2044s3;
        List<String> listM230297a;
        Intrinsics.checkNotNullParameter(onCarMapDropOffLocationCard, "onCarMapDropOffLocationCard");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2085010037);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(onCarMapDropOffLocationCard) : interfaceC3048aMo12172C.mo12203Q(onCarMapDropOffLocationCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        int i24 = i15;
        if ((i24 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2085010037, i24, -1, "com.expedia.cars.components.CarDropOffLocationFooter (CarDropOffLocationFooter.kt:29)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7561E, c18518c2.m48144E5(interfaceC3048aMo12172C, i25));
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C2038p1 c2038p12 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C2044s c2044s4 = C2044s.f10280a;
            Image image = onCarMapDropOffLocationCard.getVendorImage().getImage();
            if (!(image.m120543g().length() > 0)) {
                image = null;
            }
            interfaceC3048aMo12172C.mo12271u(1131957818);
            if (image == null) {
                c18518c = c18518c2;
                i16 = i25;
                c2044s = c2044s4;
                c2038p1 = c2038p12;
                i17 = 3;
            } else {
                Image image2 = image;
                c2044s = c2044s4;
                c2038p1 = c2038p12;
                c18518c = c18518c2;
                i16 = i25;
                i17 = 3;
                DynamicSupplierRecommendationImageKt.m279955DynamicSupplierRecommendationImageSBeoGcE(C3519q2.m15206a(companion, CarsTestingTags.IMAGE), image2.m120543g(), C42759h.m134760k(c18518c2.m48128C5(interfaceC3048aMo12172C, i25)), null, image2.m120541e(), interfaceC3048aMo12172C, 6, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String address = onCarMapDropOffLocationCard.getAddress();
            if (!(address.length() > 0)) {
                address = null;
            }
            interfaceC3048aMo12172C.mo12271u(1131971204);
            if (address == null) {
                i18 = i24;
                c2044s2 = c2044s;
                i19 = i17;
            } else {
                i18 = i24;
                c2044s2 = c2044s;
                i19 = i17;
                C18465v0.m46468a(address, new AbstractC52073a.d(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(C2043r1.m7557A(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48199L4(interfaceC3048aMo12172C, i16)), CarMapTestTags.CAR_MAP_ADDRESS), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String superlative = onCarMapDropOffLocationCard.getSuperlative();
            if (!(superlative.length() > 0)) {
                superlative = null;
            }
            interfaceC3048aMo12172C.mo12271u(1131989934);
            if (superlative != null) {
                C18465v0.m46468a(superlative, new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), CarMapTestTags.CAR_MAP_DISTANCE), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2008g.m mVarM7420a = c2008g.m7420a();
            Modifier modifierMo7513c = c2038p1.mo7513c(C2043r1.m7561E(companion, null, false, i19, null), companion2.m12809l());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7420a, companion2.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            CarPriceDetail carPriceDetail = onCarMapDropOffLocationCard.getCarPriceDetail().getCarPriceDetail();
            if (!(carPriceDetail.getPriceTitle().length() > 0)) {
                carPriceDetail = null;
            }
            interfaceC3048aMo12172C.mo12271u(1132014224);
            if (carPriceDetail == null) {
                c2044s3 = c2044s2;
            } else {
                C2044s c2044s5 = c2044s2;
                c2044s3 = c2044s5;
                C18465v0.m46468a(carPriceDetail.getPriceTitle(), new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), c2044s5.mo7548c(companion, companion2.m12807j()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            CarPriceDetail carPriceDetail2 = onCarMapDropOffLocationCard.getCarPriceDetail().getCarPriceDetail();
            List<String> listM230297a2 = carPriceDetail2.m230297a();
            if (listM230297a2 == null || listM230297a2.isEmpty()) {
                carPriceDetail2 = null;
            }
            String str = (carPriceDetail2 == null || (listM230297a = carPriceDetail2.m230297a()) == null) ? null : (String) CollectionsKt.m123361v0(listM230297a);
            interfaceC3048aMo12172C.mo12271u(1132030022);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C1998d1.m7352o(c2044s3.mo7548c(companion, companion2.m12807j()), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1132041267);
            final CarActionableItem carActionableItem = onCarMapDropOffLocationCard.getSelectButton().getCarActionableItem();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, carActionableItem.getText(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), CarMapTestTags.CAR_MAP_BUTTON);
            interfaceC3048aMo12172C.mo12271u(-1159183962);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carActionableItem);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDropOffLocationFooterKt.m42157x3cf4de2c(carActionableItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1159176700);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(carActionableItem) | ((i18 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarDropOffLocationFooterKt.m42158xfba2f672(carActionableItem, action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048a2, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048a2;
            Unit unit6 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDropOffLocationFooterKt.CarDropOffLocationFooter$lambda$19(onCarMapDropOffLocationCard, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CarDropOffLocationFooter$lambda$18$lambda$17$lambda$16$lambda$12$lambda$11 */
    public static final Unit m42157x3cf4de2c(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = carActionableItem.getAction().getCarAction().getAccessibility();
        if (accessibility == null) {
            accessibility = carActionableItem.getText();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CarDropOffLocationFooter$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 */
    public static final Unit m42158xfba2f672(CarActionableItem carActionableItem, Function1 function1) {
        function1.invoke(new CarSearchResultsEvent.HandleAction(carActionableItem.getAction().getCarAction(), carActionableItem.getUrl()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffLocationFooter$lambda$19(CarMapItemCard.OnCarMapDropOffLocationCard onCarMapDropOffLocationCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarDropOffLocationFooter(onCarMapDropOffLocationCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
