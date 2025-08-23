package com.expedia.cars.components;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.text.selection.C2638y;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.CarDetailsMapFooterKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMapLocationCard;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Image;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.utils.CarMapTestTags;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.MapsOnPDPTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tl.CarAnalytics;

/* compiled from: CarDetailsMapFooter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\n\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\f\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\f\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0019\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "itemCard", "Lkotlin/Function1;", "Ltl/j;", "", "analyticsAction", "", "getDirectionAction", "Lkotlin/Function0;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "CarDetailsMapFooter", "(Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "CarLocationAddressFooter", "Lcom/expedia/cars/data/details/Image;", "vendorImage", "CarItemCardImage", "(Lcom/expedia/cars/data/details/Image;Landroidx/compose/runtime/a;I)V", PlaceTypes.ADDRESS, "", "subInfo", "CarItemCardAddress", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/CarActionableItem;", "getDirectionButton", "onClick", "CarItemCardDirectionLink", "(Lcom/expedia/cars/data/details/CarActionableItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailsMapFooterKt {

    /* compiled from: CarDetailsMapFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.CarDetailsMapFooterKt$CarItemCardAddress$1 */
    public static final class C132061 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $address;
        final /* synthetic */ List<String> $subInfo;

        public C132061(String str, List<String> list) {
            this.$address = str;
            this.$subInfo = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2015559442, i14, -1, "com.expedia.cars.components.CarItemCardAddress.<anonymous> (CarDetailsMapFooter.kt:140)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048a2.mo12271u(-567544773);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailsMapFooterKt.C132061.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
            String str = this.$address;
            List<String> list = this.$subInfo;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM241497e);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String str2 = null;
            if (str != null && str.length() > 0) {
                str2 = str;
            }
            interfaceC3048a2.mo12271u(-1558244420);
            if (str2 != null) {
                C18465v0.m46468a(str2, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208142m, 0, null, 12, null), C3519q2.m15206a(companion, CarMapTestTags.CAR_MAP_ADDRESS), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1558230034);
            if (list != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                interfaceC3048a2.mo12271u(-1558227413);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a(it.next(), cVar, null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarDetailsMapFooter(final CarDetailsMapLocationCard carDetailsMapLocationCard, @NotNull final Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull final Function1<? super String, Unit> getDirectionAction, @NotNull final Function0<Unit> closeAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(395842751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMapLocationCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(analyticsAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getDirectionAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(395842751, i15, -1, "com.expedia.cars.components.CarDetailsMapFooter (CarDetailsMapFooter.kt:50)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2813t.m11183a(C1998d1.m7348k(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), 0L, 0L, null, c18518c.m48128C5(interfaceC3048aMo12172C, i16), C76975c.m241308e(-681969156, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarDetailsMapFooterKt.CarDetailsMapFooter.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-681969156, i17, -1, "com.expedia.cars.components.CarDetailsMapFooter.<anonymous> (CarDetailsMapFooter.kt:55)");
                    }
                    CarDetailsMapFooterKt.CarLocationAddressFooter(carDetailsMapLocationCard, analyticsAction, getDirectionAction, closeAction, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailsMapFooterKt.CarDetailsMapFooter$lambda$0(carDetailsMapLocationCard, analyticsAction, getDirectionAction, closeAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailsMapFooter$lambda$0(CarDetailsMapLocationCard carDetailsMapLocationCard, Function1 function1, Function1 function12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarDetailsMapFooter(carDetailsMapLocationCard, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void CarItemCardAddress(final String str, final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1275158865);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1275158865, i15, -1, "com.expedia.cars.components.CarItemCardAddress (CarDetailsMapFooter.kt:138)");
            }
            C2638y.m10363b(null, C76975c.m241308e(2015559442, true, new C132061(str, list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailsMapFooterKt.CarItemCardAddress$lambda$13(str, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarItemCardAddress$lambda$13(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarItemCardAddress(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void CarItemCardDirectionLink(final CarActionableItem carActionableItem, final Function1<? super CarAnalytics, Unit> function1, final Function1<? super String, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-815513006);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carActionableItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-815513006, i15, -1, "com.expedia.cars.components.CarItemCardDirectionLink (CarDetailsMapFooter.kt:174)");
            }
            final String str = (carActionableItem == null || (text = carActionableItem.getText()) == null || text.length() <= 0) ? null : text;
            if (str != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(str, EnumC72105i.f289076g, false, false, 0.0f, 0, null, EnumC72099c.f289051e, 124, null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), MapsOnPDPTags.MAPS_ON_PDP_LINK_VIEW_TAG);
                interfaceC3048aMo12172C.mo12271u(-872635228);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carActionableItem) | interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailsMapFooterKt.CarItemCardDirectionLink$lambda$19$lambda$16$lambda$15(carActionableItem, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(-872646513);
                boolean zMo12203Q2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(carActionableItem) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarDetailsMapFooterKt.CarItemCardDirectionLink$lambda$19$lambda$18$lambda$17(function1, carActionableItem, function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM6657c, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailsMapFooterKt.CarItemCardDirectionLink$lambda$20(carActionableItem, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarItemCardDirectionLink$lambda$19$lambda$16$lambda$15(CarActionableItem carActionableItem, String str, InterfaceC77038w semantics) {
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        Action action = carActionableItem.getAction();
        if (action != null && (accessibility = action.getAccessibility()) != null) {
            str = accessibility;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarItemCardDirectionLink$lambda$19$lambda$18$lambda$17(Function1 function1, CarActionableItem carActionableItem, Function1 function12) {
        String value;
        Action action = carActionableItem.getAction();
        function1.invoke(action != null ? action.getAnalytics() : null);
        Url url = carActionableItem.getUrl();
        if (url == null || (value = url.getValue()) == null) {
            value = "";
        }
        function12.invoke(value);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarItemCardDirectionLink$lambda$20(CarActionableItem carActionableItem, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarItemCardDirectionLink(carActionableItem, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void CarItemCardImage(final Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1112575034);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1112575034, i15, -1, "com.expedia.cars.components.CarItemCardImage (CarDetailsMapFooter.kt:124)");
            }
            Image image2 = null;
            if (image != null && image.getUrl().length() > 0) {
                image2 = image;
            }
            if (image2 != null) {
                DynamicSupplierRecommendationImageKt.m279955DynamicSupplierRecommendationImageSBeoGcE(C3519q2.m15206a(Modifier.INSTANCE, CarsTestingTags.IMAGE), image2.getUrl(), C42759h.m134760k(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), null, image2.getDescription(), interfaceC3048aMo12172C, 6, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailsMapFooterKt.CarItemCardImage$lambda$12(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarItemCardImage$lambda$12(Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarItemCardImage(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void CarLocationAddressFooter(final CarDetailsMapLocationCard carDetailsMapLocationCard, @NotNull final Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull final Function1<? super String, Unit> getDirectionAction, @NotNull final Function0<Unit> closeAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CarActionableItem closeButton;
        Icon icon;
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-414852826);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMapLocationCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(analyticsAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getDirectionAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeAction) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-414852826, i16, -1, "com.expedia.cars.components.CarLocationAddressFooter (CarDetailsMapFooter.kt:70)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM7561E, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), MapsOnPDPTags.MAPS_ON_PDP_MAP_CARD_CONTAINER);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            CarItemCardImage(carDetailsMapLocationCard != null ? carDetailsMapLocationCard.getVendorImage() : null, interfaceC3048aMo12172C, 0);
            CarItemCardAddress(carDetailsMapLocationCard != null ? carDetailsMapLocationCard.getAddressText() : null, carDetailsMapLocationCard != null ? carDetailsMapLocationCard.getLocationSubInfo() : null, interfaceC3048aMo12172C, 0);
            int i18 = i16 & 112;
            CarItemCardDirectionLink(carDetailsMapLocationCard != null ? carDetailsMapLocationCard.getGetDirectionButton() : null, analyticsAction, getDirectionAction, interfaceC3048aMo12172C, i16 & 1008);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7348k = C1998d1.m7348k(c2024l.mo7508d(C1882e.m6778d(companion, Color.INSTANCE.m13137g(), null, 2, null), companion2.m12811n()), c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            int localResId = ResourceExtensionsKt.toLocalResId((carDetailsMapLocationCard == null || (closeButton = carDetailsMapLocationCard.getCloseButton()) == null || (icon = closeButton.getIcon()) == null) ? null : icon.getToken(), null, C18515R.drawable.icon__close, interfaceC3048aMo12172C, 0, 1);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            long jM47441b3 = C18516a.f60310a.m47441b3(interfaceC3048aMo12172C, C18516a.f60311b);
            interfaceC3048aMo12172C.mo12271u(934472815);
            boolean zMo12203Q = (i18 == 32) | interfaceC3048aMo12172C.mo12203Q(carDetailsMapLocationCard) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarDetailsMapFooterKt.CarLocationAddressFooter$lambda$8$lambda$7$lambda$4$lambda$3(analyticsAction, carDetailsMapLocationCard, closeAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), MapsOnPDPTags.MAPS_ON_PDP_MAP_CARD_CLOSE);
            interfaceC3048aMo12172C.mo12271u(934481842);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(carDetailsMapLocationCard);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailsMapFooterKt.CarLocationAddressFooter$lambda$8$lambda$7$lambda$6$lambda$5(carDetailsMapLocationCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(localResId, enumC59867a, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O2, 1, null), null, jM47441b3, interfaceC3048aMo12172C, 48, 8);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailsMapFooterKt.CarLocationAddressFooter$lambda$9(carDetailsMapLocationCard, analyticsAction, getDirectionAction, closeAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarLocationAddressFooter$lambda$8$lambda$7$lambda$4$lambda$3(Function1 function1, CarDetailsMapLocationCard carDetailsMapLocationCard, Function0 function0) {
        CarActionableItem closeButton;
        Action action;
        function1.invoke((carDetailsMapLocationCard == null || (closeButton = carDetailsMapLocationCard.getCloseButton()) == null || (action = closeButton.getAction()) == null) ? null : action.getAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarLocationAddressFooter$lambda$8$lambda$7$lambda$6$lambda$5(CarDetailsMapLocationCard carDetailsMapLocationCard, InterfaceC77038w semantics) {
        String text;
        CarActionableItem closeButton;
        CarActionableItem closeButton2;
        Action action;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (carDetailsMapLocationCard == null || (closeButton2 = carDetailsMapLocationCard.getCloseButton()) == null || (action = closeButton2.getAction()) == null || (text = action.getAccessibility()) == null) {
            text = (carDetailsMapLocationCard == null || (closeButton = carDetailsMapLocationCard.getCloseButton()) == null) ? "" : closeButton.getText();
        }
        C77035t.m241632d0(semantics, text);
        C77035t.m241600E0(semantics, 4.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarLocationAddressFooter$lambda$9(CarDetailsMapLocationCard carDetailsMapLocationCard, Function1 function1, Function1 function12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarLocationAddressFooter(carDetailsMapLocationCard, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
