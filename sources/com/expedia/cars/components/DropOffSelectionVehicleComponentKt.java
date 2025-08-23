package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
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
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.mockData.MockDropOffData;
import com.expedia.cars.data.details.Image;
import com.expedia.cars.data.details.LocationInfo;
import com.expedia.cars.data.details.Vehicle;
import com.expedia.cars.data.dropoff.CarDropOffOfferCard;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71323b;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: DropOffSelectionVehicleComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/CarDropOffOfferCard;", "carDropOffOfferCard", "", "title", "", "DropOffSelectionVehicleComponent", "(Lcom/expedia/cars/data/dropoff/CarDropOffOfferCard;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/Vehicle;", "vehicle", "getContentDescription", "(Lcom/expedia/cars/data/details/Vehicle;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "PreviewDropOffSelectionVehicleComponent", "(Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffSelectionVehicleComponentKt {
    public static final void DropOffSelectionVehicleComponent(@NotNull final CarDropOffOfferCard carDropOffOfferCard, @NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(carDropOffOfferCard, "carDropOffOfferCard");
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(759958551);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carDropOffOfferCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(759958551, i15, -1, "com.expedia.cars.components.DropOffSelectionVehicleComponent (DropOffSelectionVehicleComponent.kt:33)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 0.6f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(23543394);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.e7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionVehicleComponentKt.m42341x3ff8bb97((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7538e, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            Image image = carDropOffOfferCard.getVendor().getImage();
            String url = image != null ? image.getUrl() : null;
            String str = url == null ? "" : url;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C42759h c42759hM134760k = C42759h.m134760k(c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            Image image2 = carDropOffOfferCard.getVendor().getImage();
            String description = image2 != null ? image2.getDescription() : null;
            if (description == null) {
                description = "";
            }
            DynamicSupplierRecommendationImageKt.m279955DynamicSupplierRecommendationImageSBeoGcE(null, str, c42759hM134760k, null, description, interfaceC3048aMo12172C, 0, 9);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12271u(1177762349);
            Vehicle vehicle = carDropOffOfferCard.getVehicle();
            String category = vehicle.getCategory();
            interfaceC3048a3.mo12271u(1177763272);
            if (category != null) {
                C18465v0.m46468a(vehicle.getCategory(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048a3, i16), 1, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a3 = interfaceC3048a3;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            String description2 = vehicle.getDescription();
            interfaceC3048a3.mo12271u(1177776405);
            if (description2 != null) {
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                C18465v0.m46468a(vehicle.getDescription(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a3 = interfaceC3048a4;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12262r();
            LocationInfo pickUpLocation = carDropOffOfferCard.getTripLocations().getPickUpLocation();
            interfaceC3048a3.mo12271u(1177786241);
            if (pickUpLocation != null) {
                InterfaceC3048a interfaceC3048a5 = interfaceC3048a3;
                C18465v0.m46468a(pickUpLocation.getText(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a3, i16), 0.0f, c18518c.m48517z5(interfaceC3048a3, i16), 5, null), 0, 0, null, interfaceC3048a5, AbstractC52073a.c.f208127f << 3, 56);
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a5, i16), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a5, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a5, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a5.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a5, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a5.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a5.mo12250n();
                if (interfaceC3048a5.getInserting()) {
                    interfaceC3048a5.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a5.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a5);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                List<String> locationSubInfo = pickUpLocation.getLocationSubInfo();
                interfaceC3048a5.mo12271u(-1177462291);
                if (locationSubInfo == null) {
                    interfaceC3048a3 = interfaceC3048a5;
                } else {
                    interfaceC3048a5.mo12271u(-1177460364);
                    Iterator<T> it = locationSubInfo.iterator();
                    while (it.hasNext()) {
                        C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a5, AbstractC52073a.c.f208127f << 3, 60);
                    }
                    interfaceC3048a3 = interfaceC3048a5;
                    interfaceC3048a3.mo12262r();
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048a3.mo12244l();
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            InterfaceC3070c.b bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(InterfaceC2035o1.m7538e(c2038p1, companion4, 0.4f, false, 2, null), C71323b.m223039a(C10001R.color.white, interfaceC3048a3, 0), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a4 = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12807j, interfaceC3048a3, 48);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a3, modifierM6778d);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a5 = companion5.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a4, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion5.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion5.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            final String contentDescription = getContentDescription(carDropOffOfferCard.getVehicle(), interfaceC3048a3, 0);
            Image image3 = carDropOffOfferCard.getVehicle().getImage();
            interfaceC3048a3.mo12271u(1177825736);
            if (image3 != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion4, CarsTestingTags.IMAGE);
                interfaceC3048a3.mo12271u(-442839831);
                boolean zMo12268t = interfaceC3048a3.mo12268t(contentDescription);
                Object objMo12199O2 = interfaceC3048a3.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.f7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DropOffSelectionVehicleComponentKt.m42342xed3c3efe(contentDescription, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O2);
                }
                interfaceC3048a3.mo12262r();
                InterfaceC3048a interfaceC3048a6 = interfaceC3048a3;
                DynamicSupplierRecommendationImageKt.m279955DynamicSupplierRecommendationImageSBeoGcE(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), image3.getUrl(), C42759h.m134760k(C18518c.f60317a.m48492w4(interfaceC3048a3, C18518c.f60318b)), null, image3.getDescription() + " " + carDropOffOfferCard.getVehicle().getDescription(), interfaceC3048a6, 0, 8);
                interfaceC3048a3 = interfaceC3048a6;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12271u(-362682663);
            Object objMo12199O3 = interfaceC3048a3.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.g7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionVehicleComponentKt.DropOffSelectionVehicleComponent$lambda$17$lambda$16$lambda$15((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O3);
            }
            interfaceC3048a3.mo12262r();
            InterfaceC3048a interfaceC3048a7 = interfaceC3048a3;
            C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7350m(FocusableKt.m6657c(C77028m.m241498f(companion4, false, (Function1) objMo12199O3, 1, null), true, null, 2, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a3, C18518c.f60318b), 1, null), 0, 0, null, interfaceC3048a7, ((i15 >> 3) & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            interfaceC3048a2 = interfaceC3048a7;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.h7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropOffSelectionVehicleComponentKt.DropOffSelectionVehicleComponent$lambda$18(carDropOffOfferCard, title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DropOffSelectionVehicleComponent$lambda$17$lambda$14$lambda$1$lambda$0 */
    public static final Unit m42341x3ff8bb97(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DropOffSelectionVehicleComponent$lambda$17$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 */
    public static final Unit m42342xed3c3efe(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropOffSelectionVehicleComponent$lambda$17$lambda$16$lambda$15(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropOffSelectionVehicleComponent$lambda$18(CarDropOffOfferCard carDropOffOfferCard, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DropOffSelectionVehicleComponent(carDropOffOfferCard, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PreviewDropOffSelectionVehicleComponent(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(658938030);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(658938030, i14, -1, "com.expedia.cars.components.PreviewDropOffSelectionVehicleComponent (DropOffSelectionVehicleComponent.kt:137)");
            }
            DropOffSelectionVehicleComponent(MockDropOffData.INSTANCE.getDropOffData().getCarDropOffOfferCard().get(0), "This is a test", interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.d7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropOffSelectionVehicleComponentKt.PreviewDropOffSelectionVehicleComponent$lambda$19(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDropOffSelectionVehicleComponent$lambda$19(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PreviewDropOffSelectionVehicleComponent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final String getContentDescription(@NotNull Vehicle vehicle, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String description;
        String description2;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        interfaceC3048a.mo12271u(947534527);
        if (C3049b.m12463J()) {
            C3049b.m12472S(947534527, i14, -1, "com.expedia.cars.components.getContentDescription (DropOffSelectionVehicleComponent.kt:120)");
        }
        String category = vehicle.getCategory();
        if (category == null || StringsKt.m130339n0(category) || (description2 = vehicle.getDescription()) == null || StringsKt.m130339n0(description2)) {
            Image image = vehicle.getImage();
            description = image != null ? image.getDescription() : null;
            if (description == null) {
                description = "";
            }
        } else {
            description = C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_drop_off_vehicle_image, new Object[]{vehicle.getCategory(), vehicle.getDescription()}, interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return description;
    }
}
